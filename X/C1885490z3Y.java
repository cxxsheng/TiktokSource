package X;

/* renamed from: X.0z3Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1885490z3Y {
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public int getBlurRadius() {
        return this.LIZJ;
    }

    public int getHeight() {
        return this.LJ;
    }

    public int getIterations() {
        return this.LIZIZ;
    }

    public int getWidth() {
        return this.LIZLLL;
    }

    public boolean isOptVvic() {
        return this.LIZ;
    }

    public C1885490z3Y(int i, int i2, int i3, int i4) {
        this(false, i, i2, i3, i4);
    }

    public C1885490z3Y(boolean z, int i, int i2, int i3, int i4) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
    }

    public C1885490z3Y(int i, int i2, int i3, int i4, int i5) {
        this.LIZ = i == 1;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
    }
}
