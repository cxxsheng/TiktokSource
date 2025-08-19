package X;

/* renamed from: X.1Hvk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2377731Hvk {
    public static volatile C2377731Hvk LJ;
    public volatile int LIZ;
    public volatile InterfaceC2377751Hvm LIZIZ;
    public volatile boolean LIZJ;
    public C2377781Hvp LIZLLL;

    public C2377731Hvk() {
        System.currentTimeMillis();
        this.LIZ = 1;
        C661402bJ.LIZ().LIZIZ(2, new InterfaceC661302bI() { // from class: X.1Hvl
            @Override // X.InterfaceC661302bI
            public final void onResult(boolean z) {
                C2377731Hvk c2377731Hvk = this.LIZ;
                if (z) {
                    c2377731Hvk.LIZ = 2;
                    c2377731Hvk.LIZIZ = new C2377801Hvr();
                } else {
                    c2377731Hvk.LIZ = 3;
                    c2377731Hvk.LIZIZ = new InterfaceC2377751Hvm() { // from class: X.1Hvn
                        @Override // X.InterfaceC2377751Hvm
                        public final void LIZ(C2377781Hvp c2377781Hvp) {
                        }

                        @Override // X.InterfaceC2377751Hvm
                        public final void end() {
                        }
                    };
                    C667602cJ.LIZLLL = true;
                }
            }
        });
    }

    public static C2377731Hvk LIZ() {
        if (LJ == null) {
            synchronized (C2377731Hvk.class) {
                if (LJ == null) {
                    LJ = new C2377731Hvk();
                }
            }
        }
        return LJ;
    }

    public final boolean LIZIZ(C2377781Hvp c2377781Hvp) {
        if (this.LIZ != 2 || !this.LIZJ || c2377781Hvp != this.LIZLLL) {
            return false;
        }
        this.LIZIZ.end();
        this.LIZJ = false;
        this.LIZLLL = null;
        return true;
    }
}
