package com.suradi.sesi02_assignment

import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun TampilanA() {
    Column(modifier = Modifier.fillMaxSize()) {

        HeaderProfile()

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            ProfileInfoSection()

            Spacer(modifier = Modifier.height(16.dp))

            StatsSection(posts = 12, followers = 340, following = 180)

            Spacer(modifier = Modifier.height(16.dp))

            ActionButtonRow()

            Spacer(modifier = Modifier.height(12.dp))

            StatusSection()

            Spacer(modifier = Modifier.height(12.dp))

            NotificationSection()

            Spacer(modifier = Modifier.height(12.dp))

            SaveButton()
        }
    }
}

@Composable
fun HeaderProfile() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .background(Color(0xFF6A00FF))
            .padding(horizontal = 12.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Text(
            text = "Profile",
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun ProfileInfoSection() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
//        Foto profil bulat (placeholder)
        Box(
            modifier = Modifier
                .size(64.dp)
                .background(Color.LightGray, shape = CircleShape)
        )

        Spacer(modifier = Modifier.width(12.dp))

//        Nama + Bio
        Column() {
            Text(
                text = "Suradi",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
            )
            Text(
                text = "Android Developer • UI/UX Enthusiast",
                fontSize = 12.sp,
                color = Color(0xFF777777)
            )
        }
    }
    }

@Composable
fun StatsSection(posts: Int, followers: Int, following: Int) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = Color(0xFFF2EEFF), // ungu tipis
                shape = RoundedCornerShape(10.dp)
            )
            .padding(vertical = 12.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {

            StatItem("Posts", posts.toString())
            StatItem("Followers", followers.toString())
            StatItem("Following", following.toString())
        }
    }
}


@Composable
fun StatItem(label: String, value: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = label,
            fontSize = 12.sp,
            color = Color(0xFF7A4DFF)
        )

        Text(
            text = value,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF7A4DFF)
        )
    }
}

@Composable
fun ActionButtonRow() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

//        Tombol Follow (Filled)
        Button(
            onClick = { },
            modifier = Modifier
                .weight(1f)
                .height(40.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF6A00FF),
                contentColor = Color.White
            ),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text("Follow", fontWeight = FontWeight.Bold)
        }

//        Tombol Message (Outlined)
        OutlinedButton(
            onClick = { },
            modifier = Modifier
                .weight(1f)
                .height(40.dp),
            border = BorderStroke(1.dp, Color(0xFF6A00FF)),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = Color(0xFF6A00FF)
            ),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text("Message", fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun StatusSection() {
    var statusText by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Status:",
            fontWeight = FontWeight.Bold,
            color = Color(0xFF222222),
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = statusText,
            onValueChange = { statusText = it },
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 52.dp),
            placeholder = { Text("Tulis status...")},
            singleLine = true,
            shape = RoundedCornerShape(10.dp)
        )
    }
}

@Composable
fun NotificationSection() {
    var notifOn by remember { mutableStateOf(true) }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Notifikasi",
            fontWeight = FontWeight.Bold,
            color = Color(0xFF222222),
            fontSize = 16.sp
        )

        Switch(
            checked = notifOn,
            onCheckedChange = { notifOn = it },
            modifier = Modifier.scale(0.9f),
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color(0xFF6A00FF),
                checkedTrackColor = Color(0xFFCDBBFF),
            )
        )
    }
}

@Composable
fun SaveButton() {
    Button(
        onClick = { },
        modifier = Modifier
            .fillMaxWidth()
            .height(44.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF6A00FF),
            contentColor = Color.White
        ),
        shape = RoundedCornerShape(10.dp),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 6.dp,
            pressedElevation = 2.dp
        )

    ) {
        Text("Simpan", fontWeight = FontWeight.Bold)
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun TampilanAPreview() {
    TampilanA()


}