package X;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DVb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public class C344320DVb extends PagerSnapHelper {
    public final InterfaceC330420Cqb LIZ;
    public OrientationHelper LIZIZ;
    public OrientationHelper LIZJ;

    public final int LIZLLL() {
        return this.LIZ.me();
    }

    public final boolean LJ() {
        if (!this.LIZ.LQ() && !this.LIZ.isExpanded() && LIZLLL() > 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public final void attachToRecyclerView(RecyclerView recyclerView) {
        super.attachToRecyclerView(recyclerView);
    }

    public C344320DVb(InterfaceC330420Cqb headAbility) {
        Intrinsics.checkNotNullParameter(headAbility, "headAbility");
        this.LIZ = headAbility;
    }

    public final View LIZ(RecyclerView.LayoutManager layoutManager) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        return super.findSnapView(layoutManager);
    }

    public final OrientationHelper getHorizontalHelper(RecyclerView.LayoutManager layoutManager) {
        if (this.LIZJ == null) {
            this.LIZJ = OrientationHelper.createHorizontalHelper(layoutManager);
        }
        OrientationHelper orientationHelper = this.LIZJ;
        Intrinsics.checkNotNull(orientationHelper);
        return orientationHelper;
    }

    public final OrientationHelper getVerticalHelper(RecyclerView.LayoutManager layoutManager) {
        if (this.LIZIZ == null) {
            this.LIZIZ = OrientationHelper.createVerticalHelper(layoutManager);
        }
        OrientationHelper orientationHelper = this.LIZIZ;
        Intrinsics.checkNotNull(orientationHelper);
        return orientationHelper;
    }

    public final OrientationHelper getOrientationHelper(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.canScrollVertically()) {
            return getVerticalHelper(layoutManager);
        }
        if (layoutManager.canScrollHorizontally()) {
            return getHorizontalHelper(layoutManager);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public View findSnapView(RecyclerView.LayoutManager layoutManager) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        if (LJ()) {
            return super.findSnapView(layoutManager);
        }
        if (layoutManager.canScrollVertically()) {
            return findCenterView(layoutManager, getVerticalHelper(layoutManager));
        }
        if (layoutManager.canScrollHorizontally()) {
            return findCenterView(layoutManager, getHorizontalHelper(layoutManager));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isReverseLayout(RecyclerView.LayoutManager layoutManager) {
        PointF pointFComputeScrollVectorForPosition;
        int itemCount = layoutManager.getItemCount();
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) || (pointFComputeScrollVectorForPosition = ((RecyclerView.SmoothScroller.ScrollVectorProvider) layoutManager).computeScrollVectorForPosition(itemCount - 1)) == null) {
            return false;
        }
        if (pointFComputeScrollVectorForPosition.x >= 0.0f && pointFComputeScrollVectorForPosition.y >= 0.0f) {
            return false;
        }
        return true;
    }

    public final int LIZIZ(View view, OrientationHelper orientationHelper) {
        return (orientationHelper.getDecoratedStart(view) + (orientationHelper.getDecoratedMeasurement(view) / 2)) - (orientationHelper.getStartAfterPadding() + (orientationHelper.getTotalSpace() / 2));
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
            int iAbs = (int) Math.abs((orientationHelper.getDecoratedStart(childAt) + (orientationHelper.getDecoratedMeasurement(childAt) / 2)) - startAfterPadding);
            if (iAbs < i) {
                view = childAt;
                i = iAbs;
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View targetView) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        if (LJ()) {
            return super.calculateDistanceToFinalSnap(layoutManager, targetView);
        }
        if (layoutManager.getPosition(targetView) >= LIZLLL() - 1) {
            int[] iArr = new int[2];
            if (layoutManager.canScrollHorizontally()) {
                OrientationHelper horizontalHelper = getHorizontalHelper(layoutManager);
                iArr[0] = (horizontalHelper.getDecoratedStart(targetView) + horizontalHelper.getDecoratedMeasurement(targetView)) - (horizontalHelper.getStartAfterPadding() + horizontalHelper.getTotalSpace());
            } else {
                iArr[0] = 0;
            }
            iArr[1] = 0;
            return iArr;
        }
        return new int[2];
    }

    public final boolean isForwardFling(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        if (layoutManager.canScrollHorizontally()) {
            if (i > 0) {
                return true;
            }
            return false;
        }
        if (i2 > 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003f A[PHI: r3 r4
      0x003f: PHI (r3v7 int) = (r3v4 int), (r3v8 int) binds: [B:15:0x0037, B:18:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x003f: PHI (r4v4 android.view.View) = (r4v2 android.view.View), (r4v5 android.view.View) binds: [B:15:0x0037, B:18:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int findTargetSnapPosition(androidx.recyclerview.widget.RecyclerView.LayoutManager r13, int r14, int r15) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C344320DVb.findTargetSnapPosition(androidx.recyclerview.widget.RecyclerView$LayoutManager, int, int):int");
    }

    public final int LIZJ(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper, int i, int i2) {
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
                Intrinsics.checkNotNull(childAt);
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
                int iMax = ((int) Math.max(orientationHelper.getDecoratedEnd(view), orientationHelper.getDecoratedEnd(view2))) - ((int) Math.min(orientationHelper.getDecoratedStart(view), orientationHelper.getDecoratedStart(view2)));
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
        return Math.round(i3 / f);
    }
}
