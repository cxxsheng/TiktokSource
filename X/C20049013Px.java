package X;

/* renamed from: X.13Px, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20049013Px implements InterfaceC20049113Py {
    public static int LIZJ = 10;
    public static volatile C20049013Px LIZLLL;
    public final C13CJ LIZ;
    public InterfaceC20049113Py LIZIZ;

    @Override // X.InterfaceC20049113Py
    public final void LIZ() {
        this.LIZIZ.LIZ();
    }

    @Override // X.InterfaceC20049113Py
    public final double calculateSpeed() {
        return this.LIZIZ.calculateSpeed();
    }

    @Override // X.InterfaceC20049213Pz
    public final double getSpeed() {
        return this.LIZIZ.getSpeed();
    }

    public C20049013Px() {
        C13CJ c13cj = new C13CJ();
        this.LIZ = c13cj;
        this.LIZIZ = c13cj;
    }

    public static int LIZLLL() {
        double speed = LJ().getSpeed();
        if (speed == -1.0d) {
            return -1;
        }
        return (int) ((speed / 8.0d) / 1000.0d);
    }

    public static C20049013Px LJ() {
        if (LIZLLL == null) {
            synchronized (C20049013Px.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C20049013Px();
                }
            }
        }
        return LIZLLL;
    }

    @Override // X.InterfaceC20049113Py
    public final void LIZIZ(double d) {
        this.LIZIZ.LIZIZ(d);
    }

    @Override // X.InterfaceC20049113Py
    public final void LIZJ(C13CV c13cv) {
        this.LIZIZ.LIZJ(c13cv);
    }

    @Override // X.InterfaceC20049113Py
    public final void setSpeedQueueSize(int i) {
        this.LIZIZ.setSpeedQueueSize(i);
    }

    @Override // X.InterfaceC20049113Py
    public final void monitorVideoSpeed(double d, double d2, long j) {
        this.LIZIZ.monitorVideoSpeed(d, d2, j);
    }
}
