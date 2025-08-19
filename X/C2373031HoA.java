package X;

/* renamed from: X.1HoA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2373031HoA extends C2372961Ho3 {
    public final C2372971Ho4 c;

    public final int LJI() {
        int i = this.c.c - 1;
        while (i >= 0 && this.c.LJ(i) < 0) {
            i--;
        }
        int i2 = i + 1;
        C2372971Ho4 c2372971Ho4 = this.c;
        if (i2 >= 0) {
            if (i2 <= c2372971Ho4.c) {
                c2372971Ho4.LIZJ();
                c2372971Ho4.c = i2;
                return i2;
            }
            throw new IllegalArgumentException("newSize > size");
        }
        c2372971Ho4.getClass();
        throw new IllegalArgumentException("newSize < 0");
    }

    public C2373031HoA(int i) {
        super(i);
        this.c = new C2372971Ho4(i);
    }
}
