import java.awt.event.*;
import java.io.*;
import java.awt.*;
import javax.swing.*;

public class NotePad implements ActionListener {
    JFrame frame; // INFO: Frame
    JMenuBar mbar; // INFO: Menu Bar
    JMenu mfile, medit, mformat, mview, mhelp; // INFO: Menus
    JMenuItem mnew, mnew_window, mopen, msave, msave_as, mpage_setup, mprint, mexit; // INFO: File Menu items
    JMenuItem mundo, mcut, mcopy, mpaste, mdelete, mfind, mfind_next, mfind_previous, mreplace, mgoto, mselect_all,
            mtime_and_date; // INFO: Edit Menu items
    JTextArea tpad; // INFO: TextArea for input

    public NotePad() {
        super();
        // INFO: Creating Menu items
        frame = new JFrame("NotePad");
        mbar = new JMenuBar();
        mfile = new JMenu("File");
        medit = new JMenu("Edit");
        mformat = new JMenu("Format");
        mview = new JMenu("View");
        mhelp = new JMenu("Help");

        // INFO: Creating File menuitems
        mnew = new JMenuItem("New");
        mnew.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, KeyEvent.CTRL_DOWN_MASK | KeyEvent.SHIFT_DOWN_MASK));
        mnew.addActionListener(this);
        mnew_window = new JMenuItem("New Window");
        mnew_window.setAccelerator(
                KeyStroke.getKeyStroke(KeyEvent.VK_N, KeyEvent.CTRL_DOWN_MASK | KeyEvent.SHIFT_DOWN_MASK));
        mopen = new JMenuItem("Open");
        mopen.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, KeyEvent.CTRL_DOWN_MASK));
        mopen.addActionListener(this);
        msave = new JMenuItem("Save");
        msave.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, KeyEvent.CTRL_DOWN_MASK));
        msave_as = new JMenuItem("Save As");
        msave_as.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, KeyEvent.CTRL_DOWN_MASK));
        msave_as.addActionListener(this);
        mpage_setup = new JMenuItem("Page Setup");
        mprint = new JMenuItem("Print");
        mprint.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_P, KeyEvent.CTRL_DOWN_MASK));
        mexit = new JMenuItem("Exit");
        mexit.addActionListener(this);

        // INFO: Creating Edit menu Items
        mundo = new JMenuItem("Undo");
        mundo.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Z, KeyEvent.CTRL_DOWN_MASK));
        mcut = new JMenuItem("Cut");
        mcut.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_X, KeyEvent.CTRL_DOWN_MASK));
        mcut.addActionListener(this);
        mcopy = new JMenuItem("Copy");
        mcopy.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_C, KeyEvent.CTRL_DOWN_MASK));
        mcopy.addActionListener(this);
        mpaste = new JMenuItem("Paste");
        mpaste.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_V, KeyEvent.CTRL_DOWN_MASK));
        mpaste.addActionListener(this);
        mdelete = new JMenuItem("Delete");
        mdelete.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_DELETE, 0));
        mdelete.addActionListener(this);
        mfind = new JMenuItem("Find");
        mfind.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F, KeyEvent.CTRL_DOWN_MASK));
        mfind_next = new JMenuItem("Find Next");
        mfind_next.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F3, 0));
        mfind_previous = new JMenuItem("Find Previous");
        mfind_previous.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F3, KeyEvent.SHIFT_DOWN_MASK));
        mreplace = new JMenuItem("Replace");
        mreplace.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_H, KeyEvent.CTRL_DOWN_MASK));
        mgoto = new JMenuItem("Go To");
        mgoto.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_G, KeyEvent.CTRL_DOWN_MASK));
        mselect_all = new JMenuItem("Select All");
        mselect_all.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_A, KeyEvent.CTRL_DOWN_MASK));
        mtime_and_date = new JMenuItem("Time/Date");
        mtime_and_date.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_F5, 0));

        // INFO: creating a TextArea

        tpad = new JTextArea();
        tpad.setBounds(5, 5, 670, 620);

        // INFO: Adding file menu items
        mfile.add(mnew);
        mfile.add(mnew_window);
        mfile.add(mopen);
        mfile.add(msave);
        mfile.add(msave_as);
        mfile.addSeparator();
        mfile.add(mpage_setup);
        mfile.add(mprint);
        mfile.addSeparator();
        mfile.add(mexit);

        // INFO: Adding edit menu items
        medit.add(mundo);
        medit.addSeparator();
        medit.add(mcut);
        medit.add(mcopy);
        medit.add(mpaste);
        medit.add(mdelete);
        medit.addSeparator();
        medit.add(mfind);
        medit.add(mfind_next);
        medit.add(mfind_previous);
        medit.add(mreplace);
        medit.add(mgoto);
        medit.addSeparator();
        medit.add(mselect_all);
        medit.add(mtime_and_date);

        // INFO: Adding Menu Items
        mbar.add(mfile);
        mbar.add(medit);
        mbar.add(mformat);
        mbar.add(mview);
        mbar.add(mhelp);

        // INFO: Load the icon image and initialize frame

        frame.setJMenuBar(mbar);
        frame.add(tpad);
        frame.setLayout(null);
        frame.setSize(700, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // ImageIcon icon = new ImageIcon("Universal Binary.png"); // Replace with the
        // path to your icon image
        ImageIcon icon = new ImageIcon(NotePad.class.getResource("Universal Binary.png"));
        Image image = icon.getImage();
        frame.setIconImage(image);
        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == mcut) {
            tpad.cut();
        } else if (e.getSource() == mcopy) {
            tpad.copy();
        } else if (e.getSource() == mpaste) {
            tpad.paste();

        } else if (e.getSource() == msave_as) {
            saveAs();

        } else if (e.getSource() == mopen) {
            // openFile();

        } else if (e.getSource() == mexit) {
            frame.dispose();

        } else if (e.getSource() == mnew) {
            // String []args;
            NotePad.main(new String[0]);

        }
    }

    public void saveAs() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Text File");
        int option = fileChooser.showSaveDialog(frame);

        if (option == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                tpad.write(writer); // save JTextArea contents to file
            } catch (Exception ex) {
                // ex.printStackTrace();
                System.out.println(ex.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        new NotePad();
    }
}
