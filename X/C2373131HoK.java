package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1HoK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373131HoK extends C2373031HoA {
    public int d;

    public C2373131HoK(int i) {
        super(i);
        this.d = -1;
    }

    public final C2373141HoL LJII(int i) {
        return (C2373141HoL) LIZLLL(i);
    }

    public final C2373141HoL LJIIIIZZ(int i) {
        int iLJ;
        C2372971Ho4 c2372971Ho4 = this.c;
        if (i < c2372971Ho4.c && (iLJ = c2372971Ho4.LJ(i)) >= 0) {
            return LJII(iLJ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("no such label: ");
        sb.append(C2374501HqX.LIZJ(i));
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
