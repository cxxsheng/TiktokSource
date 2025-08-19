package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* renamed from: X.0BLG, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BLG extends RecyclerView.ItemDecoration {
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int iLIZJ;
        if (view.getVisibility() == 0) {
            iLIZJ = C1621630sBy.LIZJ(2.0f);
        } else {
            iLIZJ = 0;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        if ((layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) && ((StaggeredGridLayoutManager.LayoutParams) layoutParams).isFullSpan()) {
            iLIZJ = C1621630sBy.LIZJ(2.0f);
        }
        int iLIZJ2 = C1621630sBy.LIZJ(1.0f);
        rect.set(iLIZJ2, iLIZJ, iLIZJ2, 0);
    }
}
