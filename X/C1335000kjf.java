package X;

import android.view.View;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.0kjf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335000kjf extends PagerSnapHelper {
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
    public final int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        int iFindTargetSnapPosition = super.findTargetSnapPosition(layoutManager, i, i2);
        this.LIZ = iFindTargetSnapPosition;
        return iFindTargetSnapPosition;
    }
}
