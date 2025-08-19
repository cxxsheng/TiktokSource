package X;

/* renamed from: X.0Eye, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386370Eye {
    public boolean LIZJ;
    public double LIZLLL;
    public double LJ;
    public double LJFF;
    public float LIZ = 1.0f;
    public double LIZIZ = Math.sqrt(50.0d);
    public float LJI = 1.0f;

    public final long LIZ(float f, float f2, long j) {
        double dExp;
        double dCos;
        if (!this.LIZJ) {
            if (this.LIZ == Float.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            float f3 = this.LJI;
            double d = f3;
            double d2 = d * d;
            if (f3 > 1.0f) {
                double d3 = this.LIZIZ;
                double d4 = d2 - 1;
                this.LIZLLL = ((-f3) * d3) + (d3 * Math.sqrt(d4));
                double d5 = -this.LJI;
                double d6 = this.LIZIZ;
                this.LJ = (d5 * d6) - (d6 * Math.sqrt(d4));
            } else if (f3 >= 0.0f && f3 < 1.0f) {
                this.LJFF = this.LIZIZ * Math.sqrt(1 - d2);
            }
            this.LIZJ = true;
        }
        float f4 = f - this.LIZ;
        double d7 = j / 1000.0d;
        float f5 = this.LJI;
        if (f5 > 1.0f) {
            double d8 = f4;
            double d9 = this.LJ;
            double d10 = f2;
            double d11 = this.LIZLLL;
            double d12 = d8 - (((d9 * d8) - d10) / (d9 - d11));
            double d13 = ((d8 * d9) - d10) / (d9 - d11);
            dExp = (Math.exp(d9 * d7) * d12) + (Math.exp(this.LIZLLL * d7) * d13);
            double d14 = this.LJ;
            double dExp2 = d12 * d14 * Math.exp(d14 * d7);
            double d15 = this.LIZLLL;
            dCos = dExp2 + (d13 * d15 * Math.exp(d15 * d7));
        } else if (f5 == 1.0f) {
            double d16 = this.LIZIZ;
            double d17 = f4;
            double d18 = f2 + (d16 * d17);
            double d19 = d17 + (d18 * d7);
            dExp = Math.exp((-d16) * d7) * d19;
            double dExp3 = d19 * Math.exp((-this.LIZIZ) * d7);
            double d20 = this.LIZIZ;
            dCos = (dExp3 * (-d20)) + (d18 * Math.exp((-d20) * d7));
        } else {
            double d21 = 1 / this.LJFF;
            double d22 = this.LIZIZ;
            double d23 = f4;
            double d24 = d21 * ((f5 * d22 * d23) + f2);
            dExp = Math.exp((-f5) * d22 * d7) * ((Math.cos(this.LJFF * d7) * d23) + (Math.sin(this.LJFF * d7) * d24));
            double d25 = this.LIZIZ;
            double d26 = (-d25) * dExp * this.LJI;
            double dExp4 = Math.exp((-r15) * d25 * d7);
            double d27 = this.LJFF;
            double dSin = (-d27) * d23 * Math.sin(d27 * d7);
            double d28 = this.LJFF;
            dCos = d26 + (dExp4 * (dSin + (d24 * d28 * Math.cos(d28 * d7))));
        }
        return (Float.floatToRawIntBits((float) dCos) & 4294967295L) | (Float.floatToRawIntBits((float) (dExp + this.LIZ)) << 32);
    }
}
