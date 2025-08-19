package X;

import java.util.Comparator;

/* renamed from: X.0usY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1724910usY<T> implements Comparator {
    public static final C1724910usY<T> a = new C1724910usY<>();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        long jLJIJJ;
        AbstractC1859050yMu abstractC1859050yMu = (AbstractC1859050yMu) obj;
        AbstractC1859050yMu abstractC1859050yMu2 = (AbstractC1859050yMu) obj2;
        long jLJIJJ2 = -1;
        if (abstractC1859050yMu2 != null) {
            jLJIJJ = abstractC1859050yMu2.LJIJJ();
        } else {
            jLJIJJ = -1;
        }
        if (abstractC1859050yMu != null) {
            jLJIJJ2 = abstractC1859050yMu.LJIJJ();
        }
        return Long.compare(jLJIJJ, jLJIJJ2);
    }
}
