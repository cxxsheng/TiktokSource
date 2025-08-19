package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0F42, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F42 {
    public static final int LJ(int i, long j) {
        return RangesKt___RangesKt.coerceIn(i, C0F43.LJIIIIZZ(j), C0F43.LJI(j));
    }

    public static final int LJFF(int i, long j) {
        return RangesKt___RangesKt.coerceIn(i, C0F43.LJIIIZ(j), C0F43.LJII(j));
    }

    public static final long LIZJ(long j, long j2) {
        return C386400Eyh.LIZ(RangesKt___RangesKt.coerceIn((int) (j2 >> 32), C0F43.LJIIIZ(j), C0F43.LJII(j)), RangesKt___RangesKt.coerceIn(C0F47.LIZIZ(j2), C0F43.LJIIIIZZ(j), C0F43.LJI(j)));
    }

    public static final long LIZLLL(long j, long j2) {
        return LIZ(RangesKt___RangesKt.coerceIn(C0F43.LJIIIZ(j2), C0F43.LJIIIZ(j), C0F43.LJII(j)), RangesKt___RangesKt.coerceIn(C0F43.LJII(j2), C0F43.LJIIIZ(j), C0F43.LJII(j)), RangesKt___RangesKt.coerceIn(C0F43.LJIIIIZZ(j2), C0F43.LJIIIIZZ(j), C0F43.LJI(j)), RangesKt___RangesKt.coerceIn(C0F43.LJI(j2), C0F43.LJIIIIZZ(j), C0F43.LJI(j)));
    }

    public static final long LJI(int i, int i2, long j) {
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(C0F43.LJIIIZ(j) + i, 0);
        int iLJII = C0F43.LJII(j);
        if (iLJII != Integer.MAX_VALUE) {
            iLJII = RangesKt___RangesKt.coerceAtLeast(iLJII + i, 0);
        }
        int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(C0F43.LJIIIIZZ(j) + i2, 0);
        int iLJI = C0F43.LJI(j);
        if (iLJI != Integer.MAX_VALUE) {
            iLJI = RangesKt___RangesKt.coerceAtLeast(iLJI + i2, 0);
        }
        return LIZ(iCoerceAtLeast, iLJII, iCoerceAtLeast2, iLJI);
    }

    public static final long LIZ(int i, int i2, int i3, int i4) {
        boolean z;
        if (i2 >= i) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (i4 >= i3) {
                if (i >= 0 && i3 >= 0) {
                    return C0F41.LIZIZ(i, i2, i3, i4);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("minWidth(");
                sb.append(i);
                sb.append(") and minHeight(");
                sb.append(i3);
                sb.append(") must be >= 0");
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalArgumentException(strRelease);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("maxHeight(");
            sb2.append(i4);
            sb2.append(") must be >= than minHeight(");
            sb2.append(i3);
            sb2.append(')');
            String strRelease2 = StringBuilderCache.release(sb2);
            strRelease2.toString();
            throw new IllegalArgumentException(strRelease2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("maxWidth(");
        sb3.append(i2);
        sb3.append(") must be >= than minWidth(");
        sb3.append(i);
        sb3.append(')');
        String strRelease3 = StringBuilderCache.release(sb3);
        strRelease3.toString();
        throw new IllegalArgumentException(strRelease3);
    }
}
