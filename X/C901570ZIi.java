package X;

import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0ZIi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C901570ZIi {
    public static int LIZ(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        int spanCount = staggeredGridLayoutManager.getSpanCount();
        int[] iArr = new int[spanCount];
        for (int i = 0; i < spanCount; i++) {
            iArr[i] = 0;
        }
        staggeredGridLayoutManager.findFirstVisibleItemPositions(iArr);
        int iCoerceAtMost = -1;
        for (int i2 = 0; i2 < spanCount; i2++) {
            int i3 = iArr[i2];
            if (iCoerceAtMost == -1) {
                iCoerceAtMost = i3;
            } else if (i3 != -1) {
                iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i3, iCoerceAtMost);
            }
        }
        return iCoerceAtMost;
    }
}
