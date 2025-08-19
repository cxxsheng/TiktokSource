package X;

/* renamed from: X.0s7S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1618830s7S {
    public final InterfaceC1618840s7T LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;

    public final boolean LIZ() {
        if (!this.LIZIZ && !this.LIZJ) {
            return false;
        }
        return true;
    }

    public final void LIZJ() {
        if (!this.LIZIZ) {
            this.LIZIZ = true;
            InterfaceC1618840s7T interfaceC1618840s7T = this.LIZ;
            if (interfaceC1618840s7T != null) {
                interfaceC1618840s7T.onLoadSuccess();
            }
        }
    }

    public final void LIZIZ() {
        if (!this.LIZIZ && !this.LIZJ) {
            this.LIZJ = true;
            InterfaceC1618840s7T interfaceC1618840s7T = this.LIZ;
            if (interfaceC1618840s7T != null) {
                interfaceC1618840s7T.onLoadFail();
            }
        }
    }

    public C1618830s7S(InterfaceC1618840s7T interfaceC1618840s7T) {
        this.LIZ = interfaceC1618840s7T;
    }
}
