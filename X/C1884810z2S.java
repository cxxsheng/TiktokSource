package X;

/* renamed from: X.0z2S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1884810z2S {
    public final int LIZ;
    public final int LIZIZ;
    public final float LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final int LJFF;

    public int getHeight() {
        return this.LIZIZ;
    }

    public float getPunch() {
        return this.LIZJ;
    }

    public int getTargetHeight() {
        return this.LJFF;
    }

    public int getTargetWidth() {
        return this.LJ;
    }

    public int getWidth() {
        return this.LIZ;
    }

    public boolean isUseCache() {
        return this.LIZLLL;
    }

    public C1884810z2S(int i, int i2) {
        this(i, i2, 1.0f, true);
    }

    public C1884810z2S(int i, int i2, float f, boolean z) {
        this(i, i2, f, z, 0, 0);
    }

    public C1884810z2S(int i, int i2, float f, boolean z, int i3, int i4) {
        this.LIZ = Math.min(i, 100);
        this.LIZIZ = Math.min(i2, 100);
        this.LIZJ = f;
        this.LIZLLL = z;
        this.LJ = i3;
        this.LJFF = i4;
    }
}
