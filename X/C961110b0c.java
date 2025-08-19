package X;

/* renamed from: X.0b0c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961110b0c implements InterfaceC386250EyS {
    public final C961120b0d LIZ;

    @Override // X.InterfaceC386250EyS
    public final void LIZ() {
    }

    public C961110b0c(InterfaceC371120Ea3 interfaceC371120Ea3) {
        this.LIZ = new C961120b0d(C385050EwW.LIZ, interfaceC371120Ea3);
    }

    @Override // X.InterfaceC386250EyS
    public final long LJ(float f) {
        return ((long) (Math.exp(this.LIZ.LIZIZ(f) / (C961130b0e.LIZ - 1.0d)) * 1000.0d)) * 1000000;
    }

    @Override // X.InterfaceC386250EyS
    public final float LIZIZ(float f, float f2) {
        double dLIZIZ = this.LIZ.LIZIZ(f2);
        double d = C961130b0e.LIZ;
        return f + (((float) (r2.LIZ * r2.LIZJ * Math.exp((d / (d - 1.0d)) * dLIZIZ))) * Math.signum(f2));
    }

    @Override // X.InterfaceC386250EyS
    public final float LIZJ(float f, long j) {
        float f2;
        long j2 = j / 1000000;
        C776790USk c776790USkLIZ = this.LIZ.LIZ(f);
        long j3 = c776790USkLIZ.LIZJ;
        if (j3 > 0) {
            f2 = j2 / j3;
        } else {
            f2 = 1.0f;
        }
        return (((C960720azz.LIZ(f2).LIZIZ * Math.signum(c776790USkLIZ.LIZ)) * c776790USkLIZ.LIZIZ) / c776790USkLIZ.LIZJ) * 1000.0f;
    }

    @Override // X.InterfaceC386250EyS
    public final float LIZLLL(float f, float f2, long j) {
        float f3;
        long j2 = j / 1000000;
        C776790USk c776790USkLIZ = this.LIZ.LIZ(f2);
        long j3 = c776790USkLIZ.LIZJ;
        if (j3 > 0) {
            f3 = j2 / j3;
        } else {
            f3 = 1.0f;
        }
        return f + (c776790USkLIZ.LIZIZ * Math.signum(c776790USkLIZ.LIZ) * C960720azz.LIZ(f3).LIZ);
    }
}
