package X;

import androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider;
import java.util.List;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0F1G, reason: invalid class name */
/* loaded from: classes54.dex */
public abstract class C0F1G {
    public final boolean LIZ;
    public final C0F2U LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final C0F1I LJ;
    public final LazyGridSpanLayoutProvider LJFF;

    public abstract C0F1F LIZIZ(int i, C0F13[] c0f13Arr, List<C387630F1q> list, int i2);

    public final C0F1F LIZJ(int i) {
        int i2;
        C387620F1p c387620F1pLIZIZ = this.LJFF.LIZIZ(i);
        int size = c387620F1pLIZIZ.LIZIZ.size();
        if (size != 0 && c387620F1pLIZIZ.LIZ + size != this.LIZJ) {
            i2 = this.LIZLLL;
        } else {
            i2 = 0;
        }
        C0F13[] c0f13Arr = new C0F13[size];
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            int i5 = (int) c387620F1pLIZIZ.LIZIZ.get(i4).LIZ;
            long jLIZ = LIZ(i3, i5);
            i3 += i5;
            c0f13Arr[i4] = this.LJ.LIZIZ(c387620F1pLIZIZ.LIZ + i4, i2, jLIZ);
        }
        return LIZIZ(i, c0f13Arr, c387620F1pLIZIZ.LIZIZ, i2);
    }

    public final long LIZ(int i, int i2) {
        int i3;
        if (i2 == 1) {
            i3 = this.LIZIZ.LIZ[i];
        } else {
            int i4 = (i2 + i) - 1;
            C0F2U c0f2u = this.LIZIZ;
            int[] iArr = c0f2u.LIZIZ;
            i3 = (iArr[i4] + c0f2u.LIZ[i4]) - iArr[i];
        }
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i3, 0);
        if (this.LIZ) {
            return C0F41.LJ(iCoerceAtLeast);
        }
        return C0F41.LIZLLL(iCoerceAtLeast);
    }

    public C0F1G(boolean z, C0F2U c0f2u, int i, int i2, C0F1I c0f1i, LazyGridSpanLayoutProvider lazyGridSpanLayoutProvider) {
        this.LIZ = z;
        this.LIZIZ = c0f2u;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = c0f1i;
        this.LJFF = lazyGridSpanLayoutProvider;
    }
}
