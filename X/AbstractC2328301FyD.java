package X;

import com.bytedance.memoryx.StringBuilderCache;
import org.commonmark.node.Emphasis;
import org.commonmark.node.Node;
import org.commonmark.node.StrongEmphasis;
import org.commonmark.node.Text;

/* renamed from: X.1FyD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2328301FyD implements InterfaceC2328361FyJ {
    public final char LIZ;

    @Override // X.InterfaceC2328361FyJ
    public final int LIZLLL() {
        return 1;
    }

    @Override // X.InterfaceC2328361FyJ
    public final char LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2328361FyJ
    public final char LJ() {
        return this.LIZ;
    }

    public AbstractC2328301FyD(char c) {
        this.LIZ = c;
    }

    @Override // X.InterfaceC2328361FyJ
    public final int LIZ(C2328291FyC c2328291FyC, C2328291FyC c2328291FyC2) {
        if (c2328291FyC.LIZLLL || c2328291FyC2.LIZJ) {
            int i = c2328291FyC2.LJII;
            if (i % 3 != 0 && (c2328291FyC.LJII + i) % 3 == 0) {
                return 0;
            }
        }
        if (c2328291FyC.LJI >= 2 && c2328291FyC2.LJI >= 2) {
            return 2;
        }
        return 1;
    }

    @Override // X.InterfaceC2328361FyJ
    public final void LIZIZ(Text text, Text text2, int i) {
        Node strongEmphasis;
        String strValueOf = String.valueOf(this.LIZ);
        if (i == 1) {
            strongEmphasis = new Emphasis(strValueOf);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strValueOf);
            sb.append(strValueOf);
            strongEmphasis = new StrongEmphasis(StringBuilderCache.release(sb));
        }
        Node node = text.LIZIZ;
        while (node != null && node != text2) {
            Node node2 = node.LIZIZ;
            strongEmphasis.appendChild(node);
            node = node2;
        }
        text.LIZJ(strongEmphasis);
    }
}
