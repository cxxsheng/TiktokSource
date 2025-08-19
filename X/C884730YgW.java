package X;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* renamed from: X.0YgW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C884730YgW {
    public static void LIZ(RecyclerView recyclerView, C884720YgV c884720YgV) {
        int spanCount;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            spanCount = ((GridLayoutManager) layoutManager).getSpanCount();
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            spanCount = ((StaggeredGridLayoutManager) layoutManager).getSpanCount();
        } else {
            spanCount = 1;
        }
        c884720YgV.LIZLLL = spanCount;
        c884720YgV.LIZJ = spanCount * c884720YgV.LIZ;
    }
}
