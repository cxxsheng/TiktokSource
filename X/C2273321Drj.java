package X;

/* renamed from: X.1Drj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2273321Drj {
    public static <T> int LIZ(T... tArr) {
        int iHashCode;
        if (tArr == null) {
            return 0;
        }
        int i = 1;
        for (T t2 : tArr) {
            if (t2 == null) {
                iHashCode = 0;
            } else {
                iHashCode = t2.hashCode();
            }
            i = ((i << 5) - i) ^ iHashCode;
        }
        return i;
    }
}
