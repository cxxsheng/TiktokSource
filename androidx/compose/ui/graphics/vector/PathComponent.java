package androidx.compose.ui.graphics.vector;

import X.AbstractC19916112pQ;
import X.C0F22;
import X.C0F8Z;
import X.C0FB6;
import X.C0FJY;
import X.C19916012pP;
import X.C19916312pS;
import X.C388380F4n;
import X.C390400FCh;
import X.InterfaceC369020ESb;
import X.InterfaceC388360F4l;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class PathComponent extends C0FB6 {
    public C0F22 LIZIZ;
    public float LJFF;
    public C0F22 LJI;
    public float LJIIJ;
    public float LJIIL;
    public boolean LJIILL;
    public C390400FCh LJIILLIIL;
    public final C0FJY LJIIZILJ;
    public C0FJY LJIJ;
    public final Lazy LJIJI;
    public float LIZJ = 1.0f;
    public List<? extends AbstractC19916112pQ> LIZLLL = C19916312pS.LIZ;
    public float LJ = 1.0f;
    public int LJII = 0;
    public int LJIIIIZZ = 0;
    public float LJIIIZ = 4.0f;
    public float LJIIJJI = 1.0f;
    public boolean LJIILIIL = true;
    public boolean LJIILJJIL = true;

    public final String toString() {
        return this.LJIIZILJ.toString();
    }

    public PathComponent() {
        C0FJY c0fjyLIZ = C0F8Z.LIZ();
        this.LJIIZILJ = c0fjyLIZ;
        this.LJIJ = c0fjyLIZ;
        this.LJIJI = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS304S0000000_8.get$arr$(20));
    }

    public final void LJ() {
        boolean z;
        if (this.LJIIJ == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.LJIIJJI == 1.0f) {
            this.LJIJ = this.LJIIZILJ;
            return;
        }
        if (Intrinsics.areEqual(this.LJIJ, this.LJIIZILJ)) {
            this.LJIJ = C0F8Z.LIZ();
        } else {
            int iLIZ = this.LJIJ.LIZ();
            this.LJIJ.rewind();
            this.LJIJ.LJI(iLIZ);
        }
        ((InterfaceC369020ESb) this.LJIJI.getValue()).LIZIZ(this.LJIIZILJ);
        float length = ((InterfaceC369020ESb) this.LJIJI.getValue()).getLength();
        float f = this.LJIIJ;
        float f2 = this.LJIIL;
        float f3 = ((f + f2) % 1.0f) * length;
        float f4 = ((this.LJIIJJI + f2) % 1.0f) * length;
        if (f3 > f4) {
            ((InterfaceC369020ESb) this.LJIJI.getValue()).LIZ(f3, length, this.LJIJ);
            ((InterfaceC369020ESb) this.LJIJI.getValue()).LIZ(0.0f, f4, this.LJIJ);
        } else {
            ((InterfaceC369020ESb) this.LJIJI.getValue()).LIZ(f3, f4, this.LJIJ);
        }
    }

    @Override // X.C0FB6
    public final void LIZ(InterfaceC388360F4l interfaceC388360F4l) {
        if (this.LJIILIIL) {
            C19916012pP.LIZIZ(this.LIZLLL, this.LJIIZILJ);
            LJ();
        } else if (this.LJIILL) {
            LJ();
        }
        this.LJIILIIL = false;
        this.LJIILL = false;
        C0F22 c0f22 = this.LIZIZ;
        if (c0f22 != null) {
            C388380F4n.LIZLLL(interfaceC388360F4l, this.LJIJ, c0f22, this.LIZJ, null, 56);
        }
        C0F22 c0f222 = this.LJI;
        if (c0f222 != null) {
            C390400FCh c390400FCh = this.LJIILLIIL;
            if (this.LJIILJJIL || c390400FCh == null) {
                c390400FCh = new C390400FCh(this.LJFF, this.LJIIIZ, this.LJII, this.LJIIIIZZ, 16);
                this.LJIILLIIL = c390400FCh;
                this.LJIILJJIL = false;
            }
            C388380F4n.LIZLLL(interfaceC388360F4l, this.LJIJ, c0f222, this.LJ, c390400FCh, 48);
        }
    }
}
