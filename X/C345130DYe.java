package X;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DYe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C345130DYe extends PagerSnapHelper {
    public int LIZ;

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
        int position;
        View viewFindSnapView = super.findSnapView(layoutManager);
        if (viewFindSnapView == null) {
            return null;
        }
        if (layoutManager != null) {
            position = layoutManager.getPosition(viewFindSnapView);
        } else {
            position = 0;
        }
        this.LIZ = position;
        return viewFindSnapView;
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public final int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View targetView) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        int[] iArr = new int[2];
        if (layoutManager instanceof LinearLayoutManager) {
            iArr[0] = targetView.getLeft();
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public final int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        int iFindTargetSnapPosition = super.findTargetSnapPosition(layoutManager, i, i2);
        this.LIZ = iFindTargetSnapPosition;
        return iFindTargetSnapPosition;
    }
}
