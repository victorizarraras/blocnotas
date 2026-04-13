import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.*;

public class blocNotas extends JFrame {

    private JTextArea Nota;
    private JPanel panel1;

    //const
    public blocNotas() {
        setContentPane(panel1);
        setTitle("Bloc de NOTAS");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000,1000);
        setLocationRelativeTo(null);

        JMenuBar menuBar = new JMenuBar();

        JMenu menuArchivo = new JMenu("Archivo");
        JMenu menuVer = new JMenu("Ver");
        JMenu menuAyuda = new JMenu("Ayuda");

        JMenuItem itemAbrir = new JMenuItem("Abrir");
        JMenuItem itemGuardar = new JMenuItem("Guardar");
        JMenuItem itemSalir = new JMenuItem("Salir");

        menuArchivo.add(itemAbrir);
        menuArchivo.add(itemSalir);
        menuArchivo.add(itemGuardar);

        //opciones barra lateral pt2
        menuBar.add(menuArchivo);
        menuBar.add(menuVer);
        menuBar.add(menuAyuda);

        setJMenuBar(menuBar); // si extends JFrame
        setVisible(true);

        //botones
        itemAbrir.addActionListener(e -> Abrir());
        itemGuardar.addActionListener(e -> Guardar());

    }

    private void Abrir() {
        JFileChooser selector = new JFileChooser();
        FileNameExtensionFilter filtro = new FileNameExtensionFilter("Archivos de texto", "txt");
        selector.setFileFilter(filtro);

       if (selector.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {

           //obtener ARCHIVO
            File archivo = selector.getSelectedFile();

            //intentar ABRIR y LEER
            //try with resources
           try (
                   FileReader fr = new FileReader(archivo);
                   BufferedReader br = new BufferedReader(fr)
           ) {
               StringBuilder contenido = new StringBuilder();
               String linea;

               while ((linea = br.readLine()) != null) {
                   contenido.append(linea).append("\n");
               }

               //mostrar en PANTALLA
               Nota.setText(contenido.toString());

       } catch (Exception e) {
               JOptionPane.showMessageDialog(this, "Error al abrir archivo");
           }
       }
    }

    private void Guardar() {
        JFileChooser selector = new JFileChooser();
        FileNameExtensionFilter filtro = new FileNameExtensionFilter("Archivos de texto", "txt");
        selector.setFileFilter(filtro);

        if (selector.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            //obtener ARCHIVO
            File archivo = selector.getSelectedFile();
            try (
                    FileWriter fw = new FileWriter(archivo);
                    BufferedWriter bw = new BufferedWriter(fw)
            ) {
                    bw.write(Nota.getText());

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al guardar archivo");
            }
        }
    }

    public static void main(String[] args) {
        new blocNotas();
    }
}



