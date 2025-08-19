package X;

/* renamed from: X.1HoF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373081HoF extends C2372961Ho3 implements Comparable<C2373081HoF> {
    public static final C2373081HoF c = new C2373081HoF(0);

    public C2373081HoF(int i) {
        super(i);
    }

    @Override // java.lang.Comparable
    public final int compareTo(C2373081HoF c2373081HoF) {
        C2373081HoF c2373081HoF2 = c2373081HoF;
        if (this != c2373081HoF2) {
            int length = this.b.length;
            int length2 = c2373081HoF2.b.length;
            int iMin = Math.min(length, length2);
            for (int i = 0; i < iMin; i++) {
                int iCompareTo = ((C2373091HoG) LIZLLL(i)).compareTo((C2373091HoG) c2373081HoF2.LIZLLL(i));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            if (length < length2) {
                return -1;
            }
            if (length > length2) {
                return 1;
            }
        }
        return 0;
    }
}
