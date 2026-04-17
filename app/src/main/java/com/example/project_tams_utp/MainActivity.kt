package com.example.project_tams_utp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.example.project_tams_utp.model.Playlist
import com.example.project_tams_utp.ui.theme.Black
import com.example.project_tams_utp.ui.theme.CardPurple
import com.example.project_tams_utp.ui.theme.DarkGrey
import com.example.project_tams_utp.ui.theme.LightGrey
import com.example.project_tams_utp.ui.theme.Project_TAMS_UTPTheme
import com.example.project_tams_utp.ui.theme.SpotifyGreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Project_TAMS_UTPTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    var currentScreen by remember { mutableStateOf("splash") }
    var selectedPlaylist by remember { mutableStateOf<Playlist?>(null) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Black
    ) {
        when (currentScreen) {
            "splash" -> SplashScreen(onTimeout = { currentScreen = "home" })
            "home" -> HomeScreen(
                onPlaylistClick = { playlist ->
                    selectedPlaylist = playlist
                    currentScreen = "detail"
                },
                onFocusClick = { currentScreen = "focus" }
            )
            "detail" -> DetailScreen(
                playlist = selectedPlaylist!!,
                onBack = { currentScreen = "home" }
            )
            "focus" -> FocusScreen(
                onBack = { currentScreen = "home" }
            )
        }
    }
}

@Composable
fun SplashScreen(onTimeout: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .clickable { onTimeout() },
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(200.dp)
                .background(Color(0xFF1A1A1A)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "AWA",
                color = Color.White,
                fontSize = 48.sp,
                fontWeight = FontWeight.ExtraBold
            )
            
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .offset(x = 10.dp, y = 10.dp)
                    .size(40.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(Color(0xFF5AB2FF)),
                contentAlignment = Alignment.Center
            ) {
                Text("1", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 24.sp)
            }
        }
    }
}

@Composable
fun HomeScreen(onPlaylistClick: (Playlist) -> Unit, onFocusClick: () -> Unit) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 48.dp),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                Text(
                    text = "For You",
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Black,
                    modifier = Modifier.padding(end = 16.dp)
                )
                Text(
                    text = "Focus",
                    color = LightGrey.copy(alpha = 0.6f),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { onFocusClick() }
                )
                Spacer(modifier = Modifier.weight(1f))
                Icon(Icons.Default.Search, contentDescription = null, tint = Color.White, modifier = Modifier.size(28.dp))
            }
            Spacer(modifier = Modifier.height(24.dp))
        }

        item {
            Text(
                "Recently played",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                val recentItems = listOf(
                    R.drawable.album_art_2 to "Ichiban no Takara",
                    R.drawable.album_art_4 to "outcry",
                    R.drawable.album_art_9 to "Song for Singer",
                    R.drawable.album_art_10 to "Re:make"
                )
                items(recentItems) { item ->
                    Column(modifier = Modifier.width(110.dp)) {
                        Image(
                            painter = painterResource(id = item.first),
                            contentDescription = null,
                            modifier = Modifier
                                .size(110.dp)
                                .clip(RoundedCornerShape(8.dp)),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(item.second, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold, maxLines = 1)
                        Text("AWA", color = LightGrey, fontSize = 10.sp)
                    }
                }
            }
            Spacer(modifier = Modifier.height(32.dp))
        }

        item {
            CollageBanner()
            Spacer(modifier = Modifier.height(32.dp))
        }

        item {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(horizontal = 16.dp)) {
                Image(
                    painter = painterResource(id = R.drawable.album_art_4),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp).clip(CircleShape)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text("outcry", color = Color.White, fontSize = 10.sp)
                    Text("Playlist", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        item {
            PlaylistCard(
                title = "Momento Mori collection",
                subtitle = "Playlist by AWA",
                mainImage = R.drawable.album_art_9,
                sideImage1 = R.drawable.album_art_2,
                sideImage2 = R.drawable.album_art_4,
                accentColor = Color(0xFF1E3A5F),
                onPlaylistClick = { onPlaylistClick(Playlist(1, "Momento Mori", "By AWA", R.drawable.album_art_9)) }
            )
            Spacer(modifier = Modifier.height(24.dp))
        }

        item {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(horizontal = 16.dp)) {
                Image(
                    painter = painterResource(id = R.drawable.album_art_9),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp).clip(CircleShape)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text("Song for Singer", color = Color.White, fontSize = 10.sp)
                    Text("Playlist", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        item {
            PlaylistCard(
                title = "Heart warming songs",
                subtitle = "Playlist by AWA",
                mainImage = R.drawable.album_art_10,
                sideImage1 = R.drawable.img_1,
                sideImage2 = R.drawable.album_art_2,
                accentColor = Color(0xFF4A3728),
                onPlaylistClick = { onPlaylistClick(Playlist(2, "Heart warming", "By AWA", R.drawable.album_art_10)) }
            )
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun CollageBanner() {
    Box(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth()
            .height(260.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(CardPurple)
    ) {
        Box(modifier = Modifier.fillMaxWidth().height(140.dp)) {
            val drawables = listOf(R.drawable.album_art_2, R.drawable.album_art_4, R.drawable.album_art_9, R.drawable.album_art_10, R.drawable.img_1, R.drawable.img_2)
            drawables.forEachIndexed { index, resId ->
                Image(
                    painter = painterResource(id = resId),
                    contentDescription = null,
                    modifier = Modifier
                        .size(70.dp)
                        .offset(x = (index * 50 - 20).dp, y = (if (index % 2 == 0) 10 else 30).dp)
                        .graphicsLayer { rotationZ = if (index % 2 == 0) -15f else 15f }
                        .clip(RoundedCornerShape(4.dp)),
                    contentScale = ContentScale.Crop
                )
            }
        }

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "Music made just FOR YOU",
                color = Color.White,
                fontWeight = FontWeight.Black,
                fontSize = 18.sp
            )
            Text(
                "The more you enrich your profile, the closer the music\nrecommendations will match your taste",
                color = Color.White.copy(alpha = 0.8f),
                fontSize = 11.sp,
                lineHeight = 14.sp,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                modifier = Modifier.padding(vertical = 12.dp)
            )
            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E2E2E)),
                shape = RoundedCornerShape(20.dp),
                contentPadding = PaddingValues(horizontal = 24.dp, vertical = 0.dp),
                modifier = Modifier.height(32.dp)
            ) {
                Text("Set up your profile", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
        }
        
        Badge(Modifier.align(Alignment.BottomStart).offset(x = 16.dp, y = (-16).dp), "1")
        Badge(Modifier.align(Alignment.BottomEnd).offset(x = (-16).dp, y = (-16).dp), "2")
    }
}

@Composable
fun PlaylistCard(
    title: String,
    subtitle: String,
    mainImage: Int,
    sideImage1: Int,
    sideImage2: Int,
    accentColor: Color,
    onPlaylistClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(accentColor.copy(alpha = 0.8f))
            .clickable { onPlaylistClick() }
            .padding(16.dp)
    ) {
        Column {
            Row(modifier = Modifier.fillMaxWidth().height(160.dp)) {
                Image(
                    painter = painterResource(id = mainImage),
                    contentDescription = null,
                    modifier = Modifier.weight(2f).fillMaxHeight().clip(RoundedCornerShape(4.dp)),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.width(4.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Image(
                        painter = painterResource(id = sideImage1),
                        contentDescription = null,
                        modifier = Modifier.weight(1f).fillMaxWidth().clip(RoundedCornerShape(4.dp)),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Image(
                        painter = painterResource(id = sideImage2),
                        contentDescription = null,
                        modifier = Modifier.weight(1f).fillMaxWidth().clip(RoundedCornerShape(4.dp)),
                        contentScale = ContentScale.Crop
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(title, color = Color.White, fontWeight = FontWeight.Black, fontSize = 16.sp)
                    Text(subtitle, color = LightGrey, fontSize = 10.sp)
                }
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.PlayArrow, contentDescription = null, tint = Color.White)
                }
            }
        }
        
        Badge(Modifier.align(Alignment.BottomEnd).offset(x = (-60).dp, y = (-5).dp), if (title.contains("Momento")) "3" else "4")
    }
}

@Composable
fun Badge(modifier: Modifier, text: String) {
    Box(
        modifier = modifier
            .size(32.dp)
            .clip(RoundedCornerShape(4.dp))
            .background(Color(0xFF5AB2FF)),
        contentAlignment = Alignment.Center
    ) {
        Text(text, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
    }
}

@Composable
fun DetailScreen(playlist: Playlist, onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().background(Black)) {
        Box(modifier = Modifier.fillMaxWidth().height(300.dp)) {
            Image(
                painter = painterResource(id = playlist.imageRes),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            IconButton(
                onClick = onBack,
                modifier = Modifier.padding(top = 40.dp, start = 16.dp)
            ) {
                Icon(Icons.Default.ArrowBack, contentDescription = null, tint = Color.White)
            }
        }

        Column(modifier = Modifier.padding(16.dp)) {
            Text(playlist.name, color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
            Text(playlist.description, color = LightGrey)

            Spacer(modifier = Modifier.height(16.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(containerColor = SpotifyGreen)
                ) {
                    Text("Shuffle Play", color = Color.Black)
                }
                Spacer(modifier = Modifier.weight(1f))
                Icon(Icons.Default.FavoriteBorder, contentDescription = null, tint = Color.White)
                Spacer(modifier = Modifier.width(16.dp))
                Icon(Icons.Default.MoreVert, contentDescription = null, tint = Color.White)
            }

            Spacer(modifier = Modifier.height(24.dp))

            LazyColumn {
                items(10) { index ->
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.album_art_10),
                            contentDescription = null,
                            modifier = Modifier.size(50.dp).clip(RoundedCornerShape(4.dp)),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text("Song title ${index + 1}", color = Color.White)
                            Text("Artist Name", color = LightGrey, fontSize = 12.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun FocusScreen(onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().background(Black).padding(top = 48.dp)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            Text(
                text = "For You",
                color = LightGrey,
                fontSize = 18.sp,
                modifier = Modifier.clickable { onBack() }
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = "Focus",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Image(
            painter = painterResource(id = R.drawable.focus_page),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .padding(horizontal = 16.dp)
                .clip(RoundedCornerShape(12.dp)),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            val focusItems = listOf(
                R.drawable.album_art_10 to "Deep Focus",
                R.drawable.img_1 to "Zen Garden",
                R.drawable.img_2 to "Rainy Night"
            )
            items(focusItems) { item ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .clip(RoundedCornerShape(12.dp))
                ) {
                    Image(
                        painter = painterResource(id = item.first),
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.Black.copy(alpha = 0.4f))
                    )
                    Text(
                        item.second,
                        modifier = Modifier.align(Alignment.Center),
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                }
            }
        }
    }
}
