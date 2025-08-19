package X;

import java.util.regex.Pattern;
import org.commonmark.node.Node;
import org.commonmark.node.Text;

/* renamed from: X.1Fy2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2328191Fy2 {
    public InterfaceC2327901FxZ LIZ;
    public Node LIZIZ;
    public String LIZJ;
    public int LIZLLL;

    public abstract Node LIZIZ();

    public abstract char LIZLLL();

    public final char LIZJ() {
        InterfaceC2327901FxZ interfaceC2327901FxZ = this.LIZ;
        ((C2328221Fy5) interfaceC2327901FxZ).LJIIIIZZ = this.LIZLLL;
        return ((C2328221Fy5) interfaceC2327901FxZ).LJ();
    }

    public final void LJ() {
        InterfaceC2327901FxZ interfaceC2327901FxZ = this.LIZ;
        ((C2328221Fy5) interfaceC2327901FxZ).LJIIIIZZ = this.LIZLLL;
        ((C2328221Fy5) interfaceC2327901FxZ).LIZLLL(C2328221Fy5.LJIIL);
        this.LIZLLL = ((C2328221Fy5) this.LIZ).LJIIIIZZ;
    }

    public final Text LJFF(String str) {
        this.LIZ.getClass();
        return new Text(str);
    }

    public final String LIZ(Pattern pattern) {
        InterfaceC2327901FxZ interfaceC2327901FxZ = this.LIZ;
        ((C2328221Fy5) interfaceC2327901FxZ).LJIIIIZZ = this.LIZLLL;
        String strLIZLLL = ((C2328221Fy5) interfaceC2327901FxZ).LIZLLL(pattern);
        this.LIZLLL = ((C2328221Fy5) this.LIZ).LJIIIIZZ;
        return strLIZLLL;
    }
}
