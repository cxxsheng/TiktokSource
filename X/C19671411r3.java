package X;

/* renamed from: X.11r3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19671411r3 {
    public final int LIZ;
    public final int LIZIZ;

    public final int LIZ(float f) {
        if (f <= 0.0f) {
            return this.LIZ;
        }
        if (f >= 1.0f) {
            return this.LIZIZ;
        }
        return (int) (this.LIZ + ((this.LIZIZ - r2) * f));
    }

    public C19671411r3(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
