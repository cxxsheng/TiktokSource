package X;

import java.lang.ref.WeakReference;

/* renamed from: X.0V1r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C795320V1r extends AbstractC795330V1s {
    public final WeakReference<InterfaceC795310V1q> c;

    public C795320V1r(InterfaceC795310V1q interfaceC795310V1q) {
        this.c = new WeakReference<>(interfaceC795310V1q);
    }

    @Override // X.AbstractC795330V1s
    public final void LIZ(C795340V1t c795340V1t) {
        if (this.c.get() != null) {
            this.c.get().W1(c795340V1t.error, c795340V1t.errorMsg, c795340V1t.LIZIZ, c795340V1t.LIZLLL, c795340V1t);
        }
    }

    @Override // X.AbstractC795330V1s
    public final void LIZJ(C795340V1t c795340V1t) {
        if (this.c.get() != null) {
            InterfaceC795310V1q interfaceC795310V1q = this.c.get();
            C810030VjK c810030VjK = c795340V1t.LIZ;
            interfaceC795310V1q.LLLLLLZ(c810030VjK, c810030VjK.LJIILJJIL);
        }
    }

    @Override // X.AbstractC795330V1s
    public final void LIZIZ(C795340V1t c795340V1t, String str) {
        if (this.c.get() != null) {
            this.c.get().W1(c795340V1t.error, c795340V1t.errorMsg, str, c795340V1t.LIZLLL, c795340V1t);
        }
    }
}
