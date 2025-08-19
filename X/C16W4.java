package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.JvmStatic;

/* renamed from: X.16W4, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16W4 {
    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final ViewGroup LIZIZ(View view) {
        if (view != 0 && (view instanceof ViewGroup)) {
            if (view instanceof C16WQ) {
                if (!((C16WQ) view).LJI()) {
                    return null;
                }
                return (ViewGroup) view;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                ViewGroup viewGroupLIZIZ = LIZIZ(viewGroup.getChildAt(childCount));
                if (viewGroupLIZIZ != null) {
                    return viewGroupLIZIZ;
                }
            }
        }
        return null;
    }

    @JvmStatic
    public static final RecyclerView LIZ(View view) {
        RecyclerView recyclerViewLIZ;
        if (view != null && view.getVisibility() == 0) {
            if (view instanceof RecyclerView) {
                RecyclerView recyclerView = (RecyclerView) view;
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if (layoutManager == null || !layoutManager.canScrollVertically()) {
                    return null;
                }
                return recyclerView;
            }
            if (!(view instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int left = (childAt.getLeft() + childAt.getRight()) / 2;
                int scrollX = viewGroup.getScrollX();
                if (left > scrollX && left < scrollX + viewGroup.getWidth() && (recyclerViewLIZ = LIZ(childAt)) != null) {
                    return recyclerViewLIZ;
                }
            }
        }
        return null;
    }
}
