package X;

import Y.ASListenerS6S0101000_46;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AIl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2181321AIl {
    public static void LIZ(FpsRecyclerView recyclerView, int i) {
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != -1) {
            recyclerView.scrollToPosition(i);
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                linearLayoutManager.scrollToPositionWithOffset(i, 0);
            }
        }
    }

    public final void LIZIZ(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == -1) {
            return;
        }
        int childLayoutPosition = recyclerView.getChildLayoutPosition(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, 0));
        int childLayoutPosition2 = recyclerView.getChildLayoutPosition(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, recyclerView.getChildCount() - 1));
        if (i < childLayoutPosition) {
            recyclerView.smoothScrollToPosition(i);
            return;
        }
        if (i <= childLayoutPosition2) {
            int i2 = i - childLayoutPosition;
            if (i2 < 0 || i2 >= recyclerView.getChildCount()) {
                return;
            }
            recyclerView.smoothScrollBy(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i2).getTop());
            return;
        }
        recyclerView.smoothScrollToPosition(i);
        recyclerView.addOnScrollListener(new ASListenerS6S0101000_46(this, i, 0));
    }
}
