import java.applet.*;
import java.awt.*;
import java.awt.event.*;
public class MouseEventApplet extends Applet implements MouseListener, MouseMotionListener {
 String msg = "";
 int mouseX = 0, mouseY = 0;
 public void init() {
 addMouseListener(this);
 addMouseMotionListener(this);
 setBackground(Color.white);
 }
 public void mouseClicked(MouseEvent me) {
 msg = "Mouse Clicked at " + me.getX() + "," + me.getY();
 repaint();
 }
 public void mouseEntered(MouseEvent me) { msg = "Mouse Entered"; repaint(); }
 public void mouseExited(MouseEvent me) { msg = "Mouse Exited"; repaint(); }
 public void mousePressed(MouseEvent me) { msg = "Mouse Pressed"; repaint(); }
 public void mouseReleased(MouseEvent me) { msg = "Mouse Released"; repaint(); }
 public void mouseDragged(MouseEvent me) { mouseX = me.getX(); mouseY = me.getY(); msg = "Dragging: " + m public void mouseMoved(MouseEvent me) { mouseX = me.getX(); mouseY = me.getY(); }
 public void paint(Graphics g) {
 g.drawString(msg, 20, 50);
 }
}