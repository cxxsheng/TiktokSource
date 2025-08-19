package X;

import org.commonmark.node.Node;
import org.commonmark.node.Text;

/* renamed from: X.1Fxz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2328161Fxz extends AbstractC2328191Fy2 {
    @Override // X.AbstractC2328191Fy2
    public final char LIZLLL() {
        return '!';
    }

    @Override // X.AbstractC2328191Fy2
    public Node LIZIZ() {
        int i = this.LIZLLL + 1;
        this.LIZLLL = i;
        if (LIZJ() == '[') {
            this.LIZLLL++;
            Text textLJFF = LJFF("![");
            InterfaceC2327901FxZ interfaceC2327901FxZ = this.LIZ;
            C2328331FyG c2328331FyG = new C2328331FyG(textLJFF, i, ((C2328221Fy5) interfaceC2327901FxZ).LJIIJ, ((C2328221Fy5) interfaceC2327901FxZ).LJIIIZ, true);
            C2328221Fy5 c2328221Fy5 = (C2328221Fy5) interfaceC2327901FxZ;
            C2328331FyG c2328331FyG2 = c2328221Fy5.LJIIJ;
            if (c2328331FyG2 != null) {
                c2328331FyG2.LJI = true;
            }
            c2328221Fy5.LJIIJ = c2328331FyG;
            return textLJFF;
        }
        return null;
    }
}
