package X;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DVk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C344410DVk extends SnapHelper {
    public OrientationHelper LIZ;
    public OrientationHelper LIZIZ;
    public RecyclerView LIZJ;
    public int LIZLLL = -1;

    @Override // androidx.recyclerview.widget.SnapHelper
    public final void attachToRecyclerView(RecyclerView recyclerView) {
        if (!Intrinsics.areEqual(recyclerView, this.LIZJ)) {
            this.LIZJ = recyclerView;
        }
        super.attachToRecyclerView(recyclerView);
    }

    public final OrientationHelper getHorizontalHelper(RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.LIZIZ;
        if (orientationHelper == null || orientationHelper.getLayoutManager() != layoutManager) {
            this.LIZIZ = OrientationHelper.createHorizontalHelper(layoutManager);
        }
        OrientationHelper orientationHelper2 = this.LIZIZ;
        Intrinsics.checkNotNull(orientationHelper2);
        return orientationHelper2;
    }

    public final OrientationHelper getVerticalHelper(RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelper = this.LIZ;
        if (orientationHelper == null || orientationHelper.getLayoutManager() != layoutManager) {
            this.LIZ = OrientationHelper.createVerticalHelper(layoutManager);
        }
        OrientationHelper orientationHelper2 = this.LIZ;
        Intrinsics.checkNotNull(orientationHelper2);
        return orientationHelper2;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        if (layoutManager.canScrollVertically()) {
            return findCenterView(layoutManager, getVerticalHelper(layoutManager));
        }
        if (layoutManager.canScrollHorizontally()) {
            return findCenterView(layoutManager, getHorizontalHelper(layoutManager));
        }
        return null;
    }

    public static View LIZJ(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper) {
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
    public final int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View targetView) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        int[] iArr = new int[2];
        if (layoutManager.canScrollHorizontally()) {
            iArr[0] = LIZ(targetView, getHorizontalHelper(layoutManager));
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.canScrollVertically()) {
            iArr[1] = LIZ(targetView, getVerticalHelper(layoutManager));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    public final int LIZ(View view, OrientationHelper orientationHelper) {
        RecyclerView recyclerView;
        int itemCount;
        RecyclerView.Adapter adapter;
        RecyclerView recyclerView2;
        if (orientationHelper.getDecoratedStart(view) == 0 && (recyclerView2 = this.LIZJ) != null && recyclerView2.getChildAdapterPosition(view) == 0) {
            return 0;
        }
        if (orientationHelper.getDecoratedEnd(view) == orientationHelper.getEndAfterPadding() && (recyclerView = this.LIZJ) != null) {
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            RecyclerView recyclerView3 = this.LIZJ;
            if (recyclerView3 != null && (adapter = recyclerView3.getAdapter()) != null) {
                itemCount = adapter.getItemCount();
            } else {
                itemCount = 0;
            }
            if (childAdapterPosition == itemCount - 1) {
                return 0;
            }
        }
        return (orientationHelper.getDecoratedStart(view) + (orientationHelper.getDecoratedMeasurement(view) / 2)) - (orientationHelper.getStartAfterPadding() + (orientationHelper.getTotalSpace() / 2));
    }

    public final View findCenterView(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper) {
        Object objCreateFailure;
        int position;
        Object objCreateFailure2;
        int position2;
        Object objCreateFailure3;
        int childCount = layoutManager.getChildCount();
        Object obj = null;
        if (childCount == 0) {
            return null;
        }
        boolean z = false;
        try {
            objCreateFailure = layoutManager.getChildAt(0);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.ui.h.fix3", "fincev", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        View view = (View) objCreateFailure;
        if (view != null) {
            position = layoutManager.getPosition(view);
        } else {
            position = -1;
        }
        try {
            objCreateFailure2 = layoutManager.getChildAt(childCount - 1);
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.cla.ui.h.fix3", "fincev", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (Result.m1872isFailureimpl(objCreateFailure2)) {
            objCreateFailure2 = null;
        }
        View view2 = (View) objCreateFailure2;
        if (view2 != null) {
            position2 = layoutManager.getPosition(view2);
        } else {
            position2 = -1;
        }
        int i = this.LIZLLL;
        if (position <= i && i <= position2) {
            z = true;
        }
        if (!z) {
            return null;
        }
        int i2 = i - position;
        this.LIZLLL = -1;
        try {
            objCreateFailure3 = layoutManager.getChildAt(i2);
            Result.m1866constructorimpl(objCreateFailure3);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.ie.u.aw.cla.ui.h.fix3", "fincev", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure3 = ResultKt.createFailure(th3);
            Result.m1866constructorimpl(objCreateFailure3);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure3)) {
            obj = objCreateFailure3;
        }
        return (View) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.SnapHelper
    public final int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        int itemCount;
        View viewLIZJ;
        int position;
        int i3;
        PointF pointFComputeScrollVectorForPosition;
        int iLIZIZ;
        int iLIZIZ2;
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) || (itemCount = layoutManager.getItemCount()) == 0) {
            return -1;
        }
        if (layoutManager.canScrollVertically()) {
            viewLIZJ = LIZJ(layoutManager, getVerticalHelper(layoutManager));
        } else {
            if (layoutManager.canScrollHorizontally()) {
                viewLIZJ = LIZJ(layoutManager, getHorizontalHelper(layoutManager));
            }
            return -1;
        }
        if (viewLIZJ == null || (position = layoutManager.getPosition(viewLIZJ)) == -1 || (pointFComputeScrollVectorForPosition = ((RecyclerView.SmoothScroller.ScrollVectorProvider) layoutManager).computeScrollVectorForPosition(itemCount - 1)) == null) {
            return -1;
        }
        int i4 = 0;
        if (layoutManager.canScrollHorizontally()) {
            iLIZIZ = LIZIZ(layoutManager, getHorizontalHelper(layoutManager), i, 0);
            if (pointFComputeScrollVectorForPosition.x < 0.0f) {
                iLIZIZ = -iLIZIZ;
            }
        } else {
            iLIZIZ = 0;
        }
        if (layoutManager.canScrollVertically()) {
            iLIZIZ2 = LIZIZ(layoutManager, getVerticalHelper(layoutManager), 0, i2);
            if (pointFComputeScrollVectorForPosition.y < 0.0f) {
                iLIZIZ2 = -iLIZIZ2;
            }
        } else {
            iLIZIZ2 = 0;
        }
        if (layoutManager.canScrollVertically()) {
            iLIZIZ = iLIZIZ2;
        }
        if (iLIZIZ == 0) {
            return -1;
        }
        int i5 = position + iLIZIZ;
        if (i5 >= 0) {
            i4 = i5;
        }
        if (i4 < itemCount) {
            return i4;
        }
        return i3;
    }

    public final int LIZIZ(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper, int i, int i2) {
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
        return Math.round(i3 / f);
    }
}
