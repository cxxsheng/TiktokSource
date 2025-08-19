package X;

import android.os.Handler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sync.v4.compensate.RotationV4;
import com.bytedance.sync.v4.protocal.BsyncProtocol;

/* renamed from: X.14b2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20336514b2 implements InterfaceC20312114Tc {
    public final InterfaceC20312414Tf a;
    public final C14T7<Handler> b;
    public final InterfaceC20315814Un c;
    public final boolean d;
    public RotationV4 e;
    public InterfaceC20329814Zx f;
    public final boolean g;

    @Override // X.InterfaceC20327414Yz
    public final int LIZ() {
        if (((C20311914Ta) this.a).g) {
            return 3;
        }
        return 4;
    }

    @Override // X.InterfaceC20312114Tc
    public final void destroy() {
        C20332614aP.LIZ("[CompensatorV4] HttpsCompensator destroy");
        RotationV4 rotationV4 = this.e;
        if (rotationV4 != null) {
            rotationV4.LIZ();
        }
    }

    @Override // X.InterfaceC20312114Tc
    public final void LJFF() {
        RotationV4 rotationV4 = this.e;
        if (rotationV4 == null || rotationV4.LIZJ() == 1) {
            RotationV4 rotationV42 = this.e;
            if (rotationV42 != null) {
                rotationV42.LIZ();
            }
            C20336814b5 c20336814b5 = new C20336814b5();
            c20336814b5.LIZ = this.f.poll();
            c20336814b5.LIZIZ = this.f.LJIIIZ();
            C20336314b0 c20336314b0 = new C20336314b0(this.a, this.c, this.b, c20336814b5);
            this.e = c20336314b0;
            c20336314b0.LJ();
        }
    }

    @Override // X.InterfaceC20312114Tc
    public final void LIZJ(BsyncProtocol bsyncProtocol) {
        RotationV4 rotationV4 = this.e;
        if (rotationV4 != null && this.g) {
            rotationV4.LJFF(bsyncProtocol);
        }
    }

    @Override // X.InterfaceC20312114Tc
    public final void LJ(InterfaceC20329814Zx interfaceC20329814Zx, boolean z) {
        int iSync;
        int iLJIIJJI;
        this.f = interfaceC20329814Zx;
        C20336814b5 c20336814b5 = new C20336814b5();
        if (z) {
            iSync = interfaceC20329814Zx.poll();
        } else {
            iSync = interfaceC20329814Zx.sync();
        }
        c20336814b5.LIZ = iSync;
        if (z) {
            iLJIIJJI = interfaceC20329814Zx.LJIIIZ();
        } else {
            iLJIIJJI = interfaceC20329814Zx.LJIIJJI();
        }
        c20336814b5.LIZIZ = iLJIIJJI;
        this.e.LJ = c20336814b5;
    }

    @Override // X.InterfaceC20312114Tc
    public final void LIZLLL(InterfaceC20329814Zx interfaceC20329814Zx, boolean z) {
        int iSync;
        int iLJIIJJI;
        RotationV4 c20336414b1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[CompensatorV4] HttpsCompensator start readyToPoll = ");
        sb.append(z);
        C20332614aP.LIZ(StringBuilderCache.release(sb));
        this.f = interfaceC20329814Zx;
        C20336814b5 c20336814b5 = new C20336814b5();
        if (z) {
            iSync = interfaceC20329814Zx.poll();
        } else {
            iSync = interfaceC20329814Zx.sync();
        }
        c20336814b5.LIZ = iSync;
        if (z) {
            iLJIIJJI = interfaceC20329814Zx.LJIIIZ();
        } else {
            iLJIIJJI = interfaceC20329814Zx.LJIIJJI();
        }
        c20336814b5.LIZIZ = iLJIIJJI;
        if (z) {
            c20336414b1 = new C20336314b0(this.a, this.c, this.b, c20336814b5);
        } else {
            c20336414b1 = new C20336414b1(this.a, this.c, this.b, c20336814b5);
        }
        this.e = c20336414b1;
        if (!this.d) {
            c20336414b1.LIZIZ();
        }
        c20336414b1.LJ();
    }

    public C20336514b2(InterfaceC20312414Tf interfaceC20312414Tf, C14T7<Handler> c14t7, InterfaceC20315814Un interfaceC20315814Un, boolean z, boolean z2) {
        this.a = interfaceC20312414Tf;
        this.b = c14t7;
        this.c = interfaceC20315814Un;
        this.d = z;
        this.g = z2;
    }
}
