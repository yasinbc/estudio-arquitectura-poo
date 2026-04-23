
import java.util.Scanner;

/**
 * Write a description of class estudio here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class estudio
{
    
    public class Arquitectos{
        
        private int x;
        
        public Arquitectos(){
            x = 0;
        }
    }
    // instance variables - replace the example below with your own
    private int x;

    /**
     * Constructor for objects of class estudio
     */
    public estudio()
    {
        // initialise instance variables
        x = 0;
    }

    /**
     * An example of a method - replace this comment with your own
     * 
     * @param  y   a sample parameter for a method
     * @return     the sum of x and y 
     */
    public int sampleMethod(int y)
    {
        // put your code here
        return x + y;
    }
    
    /**
     * Punto de entrada principal para ejecutar el estudio de arquitectos
     */
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   SISTEMA DE GESTIÓN - ESTUDIO DE ARQUITECTOS");
        System.out.println("========================================\n");
        
        // Crear instancia del estudio
        estudio miEstudio = new estudio();
        
        // Crear el administrador
        Administrador admin = new Administrador();
        
        // Crear otros roles del estudio
        Arquitecto arquitecto = new Arquitecto();
        Aparejador aparejador = new Aparejador();
        Contable contable = new Contable();
        
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;
        
        while (continuar) {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Gestión de Usuarios (Administrador)");
            System.out.println("2. Ver número de usuarios registrados");
            System.out.println("3. Mostrar todos los usuarios");
            System.out.println("4. Salir");
            System.out.print("\nSeleccione una opción: ");
            
            String opcion = scanner.nextLine();
            
            switch (opcion) {
                case "1":
                    gestionUsuariosConsola(admin, scanner);
                    break;
                case "2":
                    System.out.println("\nNúmero total de usuarios: " + admin.numeroUsuarios());
                    break;
                case "3":
                    System.out.println("\n--- Lista de Usuarios ---");
                    int total = admin.numeroUsuarios();
                    if (total == 0) {
                        System.out.println("No hay usuarios registrados.");
                    } else {
                        for (int i = 0; i < total; i++) {
                            admin.mostrarUsuarios(i);
                        }
                    }
                    break;
                case "4":
                    continuar = false;
                    System.out.println("\n¡Gracias por usar el sistema del estudio de arquitectos!");
                    break;
                default:
                    System.out.println("\nOpción no válida. Intente nuevamente.");
            }
        }
        
        scanner.close();
    }
    
    /**
     * Gestión de usuarios en modo consola (sin JOptionPane)
     */
    private static void gestionUsuariosConsola(Administrador admin, Scanner scanner) {
        System.out.println("\n--- GESTIÓN DE USUARIOS ---");
        System.out.println("1. Altas");
        System.out.println("2. Bajas");
        System.out.println("3. Modificaciones");
        System.out.print("\nSeleccione una opción: ");
        
        String opcionGestion = scanner.nextLine();
        
        switch (opcionGestion) {
            case "1":
                System.out.print("Introduzca nombre de usuario a registrar: ");
                String nuevoUsuario = scanner.nextLine();
                admin.guardarUsuarios(nuevoUsuario);
                System.out.println(nuevoUsuario + " dado de alta en el sistema");
                break;
            case "2":
                System.out.print("Introduzca usuario a dar de baja: ");
                String usuarioBaja = scanner.nextLine();
                admin.borrarUsuarios(usuarioBaja);
                System.out.println(usuarioBaja + " dado de baja en el sistema");
                break;
            case "3":
                System.out.print("Introduzca usuario a modificar: ");
                String usuarioModif = scanner.nextLine();
                admin.modificarUsuario(usuarioModif);
                System.out.println(usuarioModif + " quiere modificar parámetros en el sistema");
                break;
            default:
                System.out.println("Opción no válida.");
        }
    }
}
