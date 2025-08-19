package X;

/* renamed from: X.1Ho9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373021Ho9 extends C2372961Ho3 implements Comparable<C2373021Ho9> {
    public C2373021Ho9(int i) {
        super(i);
    }

    @Override // java.lang.Comparable
    /* renamed from: LJI, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C2373021Ho9 c2373021Ho9) {
        int i;
        int length = this.b.length;
        int length2 = c2373021Ho9.b.length;
        if (length < length2) {
            i = length;
        } else {
            i = length2;
        }
        for (int i2 = 0; i2 < i; i2++) {
            int iCompareTo = ((AbstractC2372861Hnt) LIZLLL(i2)).compareTo((AbstractC2372861Hnt) c2373021Ho9.LIZLLL(i2));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        if (length < length2) {
            return -1;
        }
        if (length <= length2) {
            return 0;
        }
        return 1;
    }
}
