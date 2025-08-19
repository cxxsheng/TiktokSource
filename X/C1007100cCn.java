package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.0cCn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1007100cCn {
    public static RecyclerView LIZ(C16WQ c16wq, View view) {
        RecyclerView recyclerView;
        RecyclerView.LayoutManager layoutManager;
        if (view != null && view.getVisibility() == 0) {
            if ((view instanceof RecyclerView) && (layoutManager = (recyclerView = (RecyclerView) view).getLayoutManager()) != null && layoutManager.canScrollVertically()) {
                return recyclerView;
            }
            if (!(view instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                RecyclerView recyclerViewLJIILL = c16wq.LJIILL(viewGroup.getChildAt(childCount));
                if (recyclerViewLJIILL != null) {
                    return recyclerViewLJIILL;
                }
            }
        }
        return null;
    }
}
