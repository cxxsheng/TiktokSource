package X;

import java.util.List;
import org.commonmark.node.Node;

/* renamed from: X.1Ers, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2298891Ers {
    public final C2297461EpZ LIZ;
    public List<C2297501Epd> LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public final InterfaceC2297551Epi LJ;

    public C2298891Ers(C2297461EpZ c2297461EpZ, InterfaceC2297551Epi interfaceC2297551Epi) {
        this.LIZ = c2297461EpZ;
        this.LJ = interfaceC2297551Epi;
    }

    public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
        boolean z;
        boolean z2;
        int length = interfaceC2299621Et3.length();
        interfaceC2299621Et3.LJIILJJIL(node);
        if (this.LIZIZ != null) {
            C2299081EsB c2299081EsBBuilder = interfaceC2299621Et3.builder();
            int length2 = c2299081EsBBuilder.length();
            int i = 0;
            if (length2 > 0 && '\n' != c2299081EsBBuilder.charAt(length2 - 1)) {
                z = true;
                interfaceC2299621Et3.LJIILIIL();
            } else {
                z = false;
            }
            c2299081EsBBuilder.LIZ((char) 160);
            C2297461EpZ c2297461EpZ = this.LIZ;
            List<C2297501Epd> list = this.LIZIZ;
            boolean z3 = this.LIZJ;
            if (this.LIZLLL % 2 == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            C2297391EpS c2297391EpS = new C2297391EpS(c2297461EpZ, list, z3, z2, this.LJ);
            if (!this.LIZJ) {
                i = this.LIZLLL + 1;
            }
            this.LIZLLL = i;
            if (z) {
                length++;
            }
            interfaceC2299621Et3.LJI(length, c2297391EpS);
            this.LIZIZ = null;
        }
    }
}
