package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.jvm.JvmStatic;

/* renamed from: X.16W3, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16W3 {
    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final ViewGroup LIZIZ(View view) {
        if (view != 0 && (view instanceof ViewGroup)) {
            if (view instanceof C16WP) {
                if (!((C16WP) view).LJI()) {
                    return null;
                }
                return (ViewGroup) view;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                ViewGroup viewGroupLIZIZ = LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount));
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
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
                int left = (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight()) / 2;
                int scrollX = viewGroup.getScrollX();
                if (left > scrollX && left < scrollX + viewGroup.getWidth() && (recyclerViewLIZ = LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null) {
                    return recyclerViewLIZ;
                }
            }
        }
        return null;
    }
}
