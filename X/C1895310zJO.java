package X;

/* renamed from: X.0zJO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1895310zJO {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ = 0.0f;
    public final float LIZLLL = 0.0f;
    public final float LJ;
    public final float LJFF;

    public final float[] LIZ(float f, float f2) {
        float[] fArr = {0.0f, 0.0f};
        float f3 = (((f - this.LIZJ) * 2.0f) / this.LIZ) - 1.0f;
        float f4 = 1.0f - (((f2 - this.LIZLLL) * 2.0f) / this.LIZIZ);
        fArr[0] = f3 * (this.LJ / 2.0f);
        fArr[1] = f4 * (this.LJFF / 2.0f);
        return fArr;
    }

    public C1895310zJO(float f, float f2, float f3, float f4) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LJ = f3;
        this.LJFF = f4;
    }
}
