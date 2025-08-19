package X;

/* renamed from: X.0b0d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961120b0d {
    public final float LIZ;
    public final InterfaceC371120Ea3 LIZIZ;
    public final float LIZJ;

    public final double LIZIZ(float f) {
        return Math.log((Math.abs(f) * 0.35f) / (this.LIZ * this.LIZJ));
    }

    public final C776790USk LIZ(float f) {
        double dLIZIZ = LIZIZ(f);
        double d = C961130b0e.LIZ;
        double d2 = d - 1.0d;
        return new C776790USk(f, (float) (this.LIZ * this.LIZJ * Math.exp((d / d2) * dLIZIZ)), (long) (Math.exp(dLIZIZ / d2) * 1000.0d));
    }

    public C961120b0d(float f, InterfaceC371120Ea3 interfaceC371120Ea3) {
        this.LIZ = f;
        this.LIZIZ = interfaceC371120Ea3;
        float density = interfaceC371120Ea3.getDensity();
        float f2 = C961130b0e.LIZ;
        this.LIZJ = density * 386.0878f * 160.0f * 0.84f;
    }
}
