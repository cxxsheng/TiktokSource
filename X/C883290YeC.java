package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0YeC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C883290YeC {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(StaggeredGridLayoutManager layoutManager) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        int spanCount = layoutManager.getSpanCount();
        int[] iArr = new int[spanCount];
        for (int i = 0; i < spanCount; i++) {
            iArr[i] = 0;
        }
        layoutManager.findFirstVisibleItemPositions(iArr);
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

    public static int LIZIZ(StaggeredGridLayoutManager layoutManager) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        int spanCount = layoutManager.getSpanCount();
        int[] iArr = new int[spanCount];
        for (int i = 0; i < spanCount; i++) {
            iArr[i] = 0;
        }
        layoutManager.findLastVisibleItemPositions(iArr);
        int iCoerceAtLeast = -1;
        for (int i2 = 0; i2 < spanCount; i2++) {
            int i3 = iArr[i2];
            if (iCoerceAtLeast == -1) {
                iCoerceAtLeast = i3;
            } else if (i3 != -1) {
                iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iCoerceAtLeast, i3);
            }
        }
        return iCoerceAtLeast;
    }

    public static int LIZJ(View view) {
        ViewGroup.LayoutParams layoutParams;
        StaggeredGridLayoutManager.LayoutParams layoutParams2 = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
        }
        if (layoutParams2 == null) {
            return -1;
        }
        if (layoutParams2.isFullSpan()) {
            return -2;
        }
        if (layoutParams2.getSpanIndex() == -1) {
            return -1;
        }
        return layoutParams2.getSpanIndex();
    }
}
