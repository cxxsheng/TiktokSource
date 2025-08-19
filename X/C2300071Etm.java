package X;

import java.util.ArrayList;
import org.commonmark.ext.gfm.strikethrough.Strikethrough;
import org.commonmark.node.Node;
import org.commonmark.node.Text;

/* renamed from: X.1Etm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2300071Etm implements InterfaceC2328761Fyx, InterfaceC2328791Fz0 {
    @Override // X.InterfaceC2328761Fyx
    public final void LIZ(C2300031Eti c2300031Eti) {
        ((ArrayList) c2300031Eti.LIZIZ).add(new InterfaceC2328361FyJ() { // from class: X.1FyH
            @Override // X.InterfaceC2328361FyJ
            public final char LIZJ() {
                return '~';
            }

            @Override // X.InterfaceC2328361FyJ
            public final int LIZLLL() {
                return 2;
            }

            @Override // X.InterfaceC2328361FyJ
            public final char LJ() {
                return '~';
            }

            @Override // X.InterfaceC2328361FyJ
            public final int LIZ(C2328291FyC c2328291FyC, C2328291FyC c2328291FyC2) {
                if (c2328291FyC.LJI >= 2 && c2328291FyC2.LJI >= 2) {
                    return 2;
                }
                return 0;
            }

            @Override // X.InterfaceC2328361FyJ
            public final void LIZIZ(Text text, Text text2, int i) {
                Strikethrough strikethrough = new Strikethrough();
                Node node = text.LIZIZ;
                while (node != null && node != text2) {
                    Node node2 = node.LIZIZ;
                    strikethrough.appendChild(node);
                    node = node2;
                }
                text.LIZJ(strikethrough);
            }
        });
    }
}
