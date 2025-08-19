package X;

import org.commonmark.node.Node;
import org.commonmark.node.Text;

/* renamed from: X.1FyF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2328321FyF {
    public static void LIZIZ(Node node, Node node2) {
        Text text = null;
        Text text2 = null;
        int length = 0;
        while (node != null) {
            if (node instanceof Text) {
                text2 = (Text) node;
                if (text == null) {
                    text = text2;
                }
                length += text2.LIZLLL.length();
            } else {
                LIZ(text, text2, length);
                text = null;
                text2 = null;
                length = 0;
            }
            if (node == node2) {
                break;
            } else {
                node = node.LIZIZ;
            }
        }
        LIZ(text, text2, length);
    }

    public static void LIZ(Text text, Text text2, int i) {
        if (text != null && text2 != null && text != text2) {
            StringBuilder sb = new StringBuilder(i);
            sb.append(text.LIZLLL);
            Node node = text.LIZIZ;
            Node node2 = text2.LIZIZ;
            while (node != node2) {
                sb.append(((Text) node).LIZLLL);
                Node node3 = node.LIZIZ;
                node.LJFF();
                node = node3;
            }
            text.setLiteral(sb.toString());
        }
    }
}
