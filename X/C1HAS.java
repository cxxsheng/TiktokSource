package X;

/* renamed from: X.1HAS, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HAS implements Comparable<C1HAS> {
    public final C1H48 a;
    public final Long b;
    public final int c;

    @Override // java.lang.Comparable
    public final int compareTo(C1HAS c1has) {
        C1HAS c1has2 = c1has;
        int iCompareTo = this.b.compareTo(c1has2.b);
        if (iCompareTo == 0) {
            int i = this.c;
            int i2 = c1has2.c;
            if (i < i2) {
                return -1;
            }
            if (i == i2) {
                return 0;
            }
            return 1;
        }
        return iCompareTo;
    }

    public C1HAS(C1H48 c1h48, Long l, int i) {
        this.a = c1h48;
        this.b = l;
        this.c = i;
    }
}
