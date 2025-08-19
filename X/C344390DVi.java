package X;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.0DVi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public class C344390DVi extends SnapHelper {
    public OrientationHelper LIZ;
    public OrientationHelper LIZIZ;

    @Override // androidx.recyclerview.widget.SnapHelper
    public View findSnapView(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.canScrollVertically()) {
            return findCenterView(layoutManager, getVerticalHelper(layoutManager));
        }
        if (layoutManager.canScrollHorizontally()) {
            return findCenterView(layoutManager, getHorizontalHelper(layoutManager));
        }
        return null;
    }

    public final OrientationHelper getHorizontalHelper(RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.LIZIZ;
        if (orientationHelper == null || orientationHelper.getLayoutManager() != layoutManager) {
            this.LIZIZ = OrientationHelper.createHorizontalHelper(layoutManager);
        }
        return this.LIZIZ;
    }

    public final OrientationHelper getVerticalHelper(RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.LIZ;
        if (orientationHelper == null || orientationHelper.getLayoutManager() != layoutManager) {
            this.LIZ = OrientationHelper.createVerticalHelper(layoutManager);
        }
        return this.LIZ;
    }

    public final View findCenterView(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper) {
        int childCount = layoutManager.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int startAfterPadding = orientationHelper.getStartAfterPadding() + (orientationHelper.getTotalSpace() / 2);
        int i = UserPublishActiveness.INVALID_VALUE;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = layoutManager.getChildAt(i2);
            int iAbs = Math.abs((orientationHelper.getDecoratedStart(childAt) + (orientationHelper.getDecoratedMeasurement(childAt) / 2)) - startAfterPadding);
            if (iAbs < i) {
                view = childAt;
                i = iAbs;
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public final int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View view) {
        int[] iArr = new int[2];
        if (layoutManager.canScrollHorizontally()) {
            OrientationHelper horizontalHelper = getHorizontalHelper(layoutManager);
            iArr[0] = (horizontalHelper.getDecoratedStart(view) + (horizontalHelper.getDecoratedMeasurement(view) / 2)) - (horizontalHelper.getStartAfterPadding() + (horizontalHelper.getTotalSpace() / 2));
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.canScrollVertically()) {
            OrientationHelper verticalHelper = getVerticalHelper(layoutManager);
            iArr[1] = (verticalHelper.getDecoratedStart(view) + (verticalHelper.getDecoratedMeasurement(view) / 2)) - (verticalHelper.getStartAfterPadding() + (verticalHelper.getTotalSpace() / 2));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.SnapHelper
    public final int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        int itemCount;
        View viewFindSnapView;
        int position;
        int i3;
        PointF pointFComputeScrollVectorForPosition;
        int iLIZ;
        int iLIZ2;
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) || (itemCount = layoutManager.getItemCount()) == 0 || (viewFindSnapView = findSnapView(layoutManager)) == null || (position = layoutManager.getPosition(viewFindSnapView)) == -1 || (pointFComputeScrollVectorForPosition = ((RecyclerView.SmoothScroller.ScrollVectorProvider) layoutManager).computeScrollVectorForPosition(itemCount - 1)) == null) {
            return -1;
        }
        int i4 = 0;
        if (layoutManager.canScrollHorizontally()) {
            iLIZ = LIZ(layoutManager, getHorizontalHelper(layoutManager), i, 0);
            if (pointFComputeScrollVectorForPosition.x < 0.0f) {
                iLIZ = -iLIZ;
            }
        } else {
            iLIZ = 0;
        }
        if (layoutManager.canScrollVertically()) {
            iLIZ2 = LIZ(layoutManager, getVerticalHelper(layoutManager), 0, i2);
            if (pointFComputeScrollVectorForPosition.y < 0.0f) {
                iLIZ2 = -iLIZ2;
            }
        } else {
            iLIZ2 = 0;
        }
        if (layoutManager.canScrollVertically()) {
            iLIZ = iLIZ2;
        }
        if (iLIZ == 0) {
            return -1;
        }
        int i5 = position + iLIZ;
        if (i5 >= 0) {
            i4 = i5;
        }
        if (i4 < itemCount) {
            return i4;
        }
        return i3;
    }

    public final int LIZ(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper, int i, int i2) {
        int i3;
        int[] iArrCalculateScrollDistance = calculateScrollDistance(i, i2);
        int childCount = layoutManager.getChildCount();
        float f = 1.0f;
        if (childCount != 0) {
            View view = null;
            int i4 = Integer.MIN_VALUE;
            int i5 = UserPublishActiveness.INVALID_VALUE;
            View view2 = null;
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = layoutManager.getChildAt(i6);
                int position = layoutManager.getPosition(childAt);
                if (position != -1) {
                    if (position < i5) {
                        view = childAt;
                        i5 = position;
                    }
                    if (position > i4) {
                        view2 = childAt;
                        i4 = position;
                    }
                }
            }
            if (view != null && view2 != null) {
                int iMax = Math.max(orientationHelper.getDecoratedEnd(view), orientationHelper.getDecoratedEnd(view2)) - Math.min(orientationHelper.getDecoratedStart(view), orientationHelper.getDecoratedStart(view2));
                if (iMax != 0) {
                    f = (iMax * 1.0f) / ((i4 - i5) + 1);
                    if (f <= 0.0f) {
                        return 0;
                    }
                }
            }
        }
        if (Math.abs(iArrCalculateScrollDistance[0]) > Math.abs(iArrCalculateScrollDistance[1])) {
            i3 = iArrCalculateScrollDistance[0];
        } else {
            i3 = iArrCalculateScrollDistance[1];
        }
        if (i3 < f) {
            i3 *= 2;
        }
        return Math.round(i3 / f);
    }
}
