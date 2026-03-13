package com.example.vozi001.ui.composables

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
// Importaciones actualizadas: se elimina VoziBlue, se añade VoziOrange y VoziBlack
import com.example.vozi001.ui.theme.VoziOrange
import com.example.vozi001.ui.theme.VoziWhite
import com.example.vozi001.ui.theme.VoziBlack

@Composable
fun RegistrationSuccessScreen(
    onContinueClicked: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Filled.CheckCircle,
            contentDescription = "Registro exitoso",
            modifier = Modifier.size(80.dp),
            tint = Color(0xFF4CAF50) // Verde estándar para éxito
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "¡Registro Exitoso!",
            style = MaterialTheme.typography.headlineLarge,
            color = VoziOrange, // Cambio de Azul a Naranja
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Tu cuenta ha sido creada exitosamente.\nAhora puedes iniciar sesión con tus credenciales.",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            color = VoziBlack // Uso de negro definido en el tema
        )

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = onContinueClicked,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = VoziOrange, // Cambio de Azul a Naranja
                contentColor = VoziWhite
            )
        ) {
            Text("Continuar al Login", style = MaterialTheme.typography.bodyLarge)
        }
    }
}