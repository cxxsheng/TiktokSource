package X;

/* renamed from: X.17z7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21250217z7<V> {
    public static final int[] LJIIIZ = new int[0];
    public static final Object[] LJIIJ = new Object[0];
    public final float LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int[] LJ;
    public final V[] LJFF;
    public int LJI;
    public V LJII;
    public boolean LJIIIIZZ;

    public C21250217z7(int i, float f) {
        if (i == 0) {
            this.LJ = LJIIIZ;
            this.LJFF = (V[]) LJIIJ;
        } else {
            this.LJ = new int[i];
            this.LJFF = (V[]) new Object[i];
        }
        this.LIZ = f;
        this.LIZIZ = (int) (i * f);
        int i2 = i - 1;
        this.LIZLLL = i2;
        this.LIZJ = Long.numberOfLeadingZeros(i2);
    }
}
