package X;

import java.util.List;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0F1C, reason: invalid class name */
/* loaded from: classes54.dex */
public abstract class C0F1C {
    public final boolean LIZ;
    public final C0F2L LIZIZ;
    public final C0F2Y LIZJ;
    public final C0F2W LIZLLL;

    public abstract C0F16 LIZ(int i, int i2, int i3, Object obj, Object obj2, List<? extends C0FCX> list);

    public final C0F16 LIZIZ(int i, long j) {
        int i2;
        long jLIZLLL;
        Object key = this.LIZIZ.getKey(i);
        Object objLIZJ = this.LIZIZ.LIZJ(i);
        int length = this.LIZLLL.LIZIZ.length;
        int i3 = (int) (j >> 32);
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i3, length - 1);
        int iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(((int) (j & 4294967295L)) - i3, length - iCoerceAtMost);
        C0F2Y c0f2y = this.LIZJ;
        if (iCoerceAtMost2 == 1) {
            i2 = this.LIZLLL.LIZIZ[iCoerceAtMost];
        } else {
            C0F2W c0f2w = this.LIZLLL;
            int[] iArr = c0f2w.LIZ;
            int i4 = (iCoerceAtMost + iCoerceAtMost2) - 1;
            i2 = (iArr[i4] + c0f2w.LIZIZ[i4]) - iArr[iCoerceAtMost];
        }
        if (this.LIZ) {
            jLIZLLL = C0F41.LJ(i2);
        } else {
            jLIZLLL = C0F41.LIZLLL(i2);
        }
        return LIZ(i, iCoerceAtMost, iCoerceAtMost2, key, objLIZJ, c0f2y.LJIIL(i, jLIZLLL));
    }

    public C0F1C(boolean z, C0F2L c0f2l, C0F2Y c0f2y, C0F2W c0f2w) {
        this.LIZ = z;
        this.LIZIZ = c0f2l;
        this.LIZJ = c0f2y;
        this.LIZLLL = c0f2w;
    }
}
