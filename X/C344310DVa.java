package X;

import android.view.View;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0DVa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C344310DVa extends PagerSnapHelper {
    public OrientationHelper LIZ;

    public final OrientationHelper getVerticalHelper(RecyclerView.LayoutManager layoutManager) {
        RecyclerView.LayoutManager layoutManager2;
        OrientationHelper orientationHelper = this.LIZ;
        if (orientationHelper != null) {
            layoutManager2 = orientationHelper.getLayoutManager();
        } else {
            layoutManager2 = null;
        }
        if (this.LIZ == null || layoutManager2 != layoutManager) {
            this.LIZ = OrientationHelper.createVerticalHelper(layoutManager);
        }
        return this.LIZ;
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
        int childCount;
        OrientationHelper verticalHelper;
        int iAbs;
        View view = null;
        if (layoutManager != null && !layoutManager.isSmoothScrolling() && (childCount = layoutManager.getChildCount()) != 0 && (verticalHelper = getVerticalHelper(layoutManager)) != null) {
            int i = UserPublishActiveness.INVALID_VALUE;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = layoutManager.getChildAt(i2);
                if (childAt != null && (iAbs = Math.abs(verticalHelper.getDecoratedStart(childAt) - verticalHelper.getStartAfterPadding())) < i) {
                    view = childAt;
                    i = iAbs;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public final int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View targetView) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        int[] iArr = {0, 0};
        OrientationHelper verticalHelper = getVerticalHelper(layoutManager);
        if (verticalHelper != null) {
            iArr[1] = verticalHelper.getDecoratedStart(targetView) - verticalHelper.getStartAfterPadding();
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public final int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        int itemCount;
        View viewFindSnapView;
        if (layoutManager == null || (itemCount = layoutManager.getItemCount()) == 0 || layoutManager.isSmoothScrolling() || (viewFindSnapView = findSnapView(layoutManager)) == null) {
            return -1;
        }
        int position = layoutManager.getPosition(viewFindSnapView);
        if (i2 < 0) {
            return RangesKt___RangesKt.coerceAtLeast(position - 1, 0);
        }
        return RangesKt___RangesKt.coerceAtMost(position + 1, itemCount - 1);
    }
}
