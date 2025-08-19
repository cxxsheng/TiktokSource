package X;

/* renamed from: X.0fUp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133600fUp extends C1126450fJI {
    public final InterfaceC1133320fUN LIZ = null;
    public final InterfaceC1133320fUN LIZIZ = null;
    public final /* synthetic */ InterfaceC1133380fUT LIZJ;
    public final /* synthetic */ C1133420fUX LIZLLL;

    @Override // X.C1126450fJI, X.InterfaceC1133380fUT
    public final InterfaceC1133320fUN LIZLLL() {
        return this.LIZIZ;
    }

    @Override // X.C1126450fJI, X.InterfaceC1133380fUT
    public final InterfaceC1133320fUN LJ() {
        return this.LIZ;
    }

    @Override // X.C1126450fJI, X.InterfaceC1133320fUN
    public final void onFailed() {
        this.LIZLLL.bl1();
        InterfaceC1133380fUT interfaceC1133380fUT = this.LIZJ;
        if (interfaceC1133380fUT != null) {
            interfaceC1133380fUT.onFailed();
        }
    }

    @Override // X.C1126450fJI, X.InterfaceC1133320fUN
    public final void LIZIZ(boolean z) {
        this.LIZLLL.bl1();
        InterfaceC1133380fUT interfaceC1133380fUT = this.LIZJ;
        if (interfaceC1133380fUT != null) {
            interfaceC1133380fUT.LIZIZ(z);
        }
    }

    @Override // X.C1126450fJI, X.InterfaceC1133320fUN
    public final void LIZJ(boolean z) {
        this.LIZLLL.bl1();
        InterfaceC1133380fUT interfaceC1133380fUT = this.LIZJ;
        if (interfaceC1133380fUT != null) {
            interfaceC1133380fUT.LIZJ(z);
        }
    }

    public C1133600fUp(C1136620fZh c1136620fZh, C1133420fUX c1133420fUX) {
        this.LIZJ = c1136620fZh;
        this.LIZLLL = c1133420fUX;
    }
}
