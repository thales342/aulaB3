
package com.example.composenavigationapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.composenavigationapp.ui.theme.ComposeNavigationAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ComposeNavigationAppTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "screen_a") {
        composable("screen_a") {
            ScreenA(navController = navController)
        }
        composable("screen_b") {
            ScreenB(navController = navController)
        }
        composable("screen_c") {
            ScreenC(navController = navController)
        }
    }
}
@Composable
fun ScreenA(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            painter = painterResource(id = R.drawable.academia),
            contentDescription = null,
            modifier = Modifier.size(200.dp)
        )

        Text(
            "Escolha o treino",
            fontSize = 24.sp,
            color = MaterialTheme.colorScheme.onBackground
        )

        Button(
            onClick = { navController.navigate("screen_b") },
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Superiores")
        }

        Button(
            onClick = { navController.navigate("screen_c") },
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.secondary
            )
        ) {
            Text("Inferiores")
        }
    }
}



@Composable
fun ScreenB(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Treino de Superiores 💪",
            fontSize = 22.sp,
            color = MaterialTheme.colorScheme.onBackground
        )

        Text("- Supino reto", color = MaterialTheme.colorScheme.onBackground)
        Text("- Supino inclinado", color = MaterialTheme.colorScheme.onBackground)
        Text("- Rosca direta", color = MaterialTheme.colorScheme.onBackground)
        Text("- Rosca scott", color = MaterialTheme.colorScheme.onBackground)
        Text("- Tríceps pulley", color = MaterialTheme.colorScheme.onBackground)
        Text("- Tríceps francês", color = MaterialTheme.colorScheme.onBackground)
        Text("- Elevação lateral", color = MaterialTheme.colorScheme.onBackground)

        Button(
            onClick = { navController.popBackStack() },
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Voltar")
        }
    }
}


@Composable
fun ScreenC(navController: NavController){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            "Treino de Inferiores:",
            fontSize = 25.sp,
            color = MaterialTheme.colorScheme.onBackground
        )

        Text("- Agachamento smith", color = MaterialTheme.colorScheme.onBackground)
        Text("- Leg Press", color = MaterialTheme.colorScheme.onBackground)
        Text("- Búlgaro", color = MaterialTheme.colorScheme.onBackground)
        Text("- Panturrilha", color = MaterialTheme.colorScheme.onBackground)
        Text("- Cadeira flexora", color = MaterialTheme.colorScheme.onBackground)
        Text("- Mesa flexora", color = MaterialTheme.colorScheme.onBackground)
        Text("- Abdutora", color = MaterialTheme.colorScheme.onBackground)

        Button(
            onClick = { navController.popBackStack() },
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Voltar")
        }
    }
}


// Pré-visualizações (opcional)
@Preview(showBackground = true)
@Composable
fun ScreenAPreview() {
    ComposeNavigationAppTheme {
        ScreenA(rememberNavController())
    }
}

@Preview(showBackground = true)
@Composable
fun ScreenBPreview() {
    ComposeNavigationAppTheme {
        ScreenB(rememberNavController())
    }
}
