package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06gF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public abstract class AbstractC1711206gF {
    public InterfaceC1711406gH LIZ;
    public final C1711306gG LIZIZ = new InterfaceC1711506gI() { // from class: X.06gG
        @Override // X.InterfaceC1711506gI
        public final void onChange() {
            this.a.LJIILJJIL();
        }
    };

    public void LJIILJJIL() {
    }

    public final InterfaceC1711406gH LIZ() {
        InterfaceC1711406gH interfaceC1711406gH = this.LIZ;
        if (interfaceC1711406gH != null) {
            return interfaceC1711406gH;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiStateService");
        return null;
    }

    public final boolean LIZIZ() {
        return LIZ().LIZIZ(16, this);
    }

    public final boolean LIZJ() {
        return LIZ().LIZIZ(4, this);
    }

    public final boolean LIZLLL() {
        return !LIZ().LIZIZ(4, this);
    }

    public final boolean LJ() {
        return LIZ().LIZIZ(8, this);
    }

    public final boolean LJFF() {
        if (LJ() && LIZJ()) {
            return true;
        }
        return false;
    }

    public final boolean LJI() {
        return LIZ().LIZIZ(1, this);
    }

    public final boolean LJII() {
        return LIZ().LIZIZ(2, this);
    }

    public final boolean LJIIIIZZ() {
        return !LIZ().LIZIZ(2, this);
    }

    public final boolean LJIIIZ() {
        return !LIZ().LIZIZ(8, this);
    }

    public final boolean LJIIJ() {
        if (LJIIIZ() && LIZJ()) {
            return true;
        }
        return false;
    }

    public final boolean LJIIJJI() {
        if (LJIIIZ() && LIZLLL()) {
            return true;
        }
        return false;
    }

    public final boolean LJIIL() {
        return !LIZ().LIZIZ(1, this);
    }

    public final boolean LJIILIIL(int i) {
        return LIZ().LIZIZ(i, this);
    }
}
