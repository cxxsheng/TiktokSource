package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0FJT, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FJT {
    public static final long LIZIZ(int i, long j) {
        int i2 = C0FJU.LIZJ;
        int i3 = (int) (j >> 32);
        int iCoerceIn = RangesKt___RangesKt.coerceIn(i3, 0, i);
        int iCoerceIn2 = RangesKt___RangesKt.coerceIn(C0FJU.LIZ(j), 0, i);
        if (iCoerceIn == i3 && iCoerceIn2 == C0FJU.LIZ(j)) {
            return j;
        }
        return LIZ(iCoerceIn, iCoerceIn2);
    }

    public static final long LIZ(int i, int i2) {
        boolean z;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (i2 >= 0) {
                long j = (i2 & 4294967295L) | (i << 32);
                int i3 = C0FJU.LIZJ;
                return j;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("end cannot be negative. [start: ");
            sb.append(i);
            sb.append(", end: ");
            sb.append(i2);
            sb.append(']');
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("start cannot be negative. [start: ");
        sb2.append(i);
        sb2.append(", end: ");
        sb2.append(i2);
        sb2.append(']');
        String strRelease2 = StringBuilderCache.release(sb2);
        strRelease2.toString();
        throw new IllegalArgumentException(strRelease2);
    }
}
