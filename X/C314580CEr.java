package X;

/* renamed from: X.0CEr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C314580CEr {
    public C639220OvV LIZ;
    public InterfaceC1477200oR1 LIZIZ;

    public final C639220OvV LIZ() {
        if (this.LIZ == null) {
            this.LIZ = new C639220OvV();
        }
        return this.LIZ;
    }

    public final C0CMI LIZJ() {
        InterfaceC1477200oR1 interfaceC1477200oR1LIZIZ = LIZIZ();
        if (interfaceC1477200oR1LIZIZ instanceof C0CMI) {
            return (C0CMI) interfaceC1477200oR1LIZIZ;
        }
        return null;
    }

    public final InterfaceC1477200oR1 LIZIZ() {
        if (C314530CEm.LJI()) {
            InterfaceC1477200oR1 interfaceC1477200oR1 = this.LIZIZ;
            if (interfaceC1477200oR1 == null || (interfaceC1477200oR1 instanceof C0CMI)) {
                this.LIZIZ = new C639140OvN();
            }
        } else {
            InterfaceC1477200oR1 interfaceC1477200oR12 = this.LIZIZ;
            if (interfaceC1477200oR12 == null || (interfaceC1477200oR12 instanceof C639140OvN)) {
                this.LIZIZ = new C0CMI();
            }
        }
        return this.LIZIZ;
    }
}
