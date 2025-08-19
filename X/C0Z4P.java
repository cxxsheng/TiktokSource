package X;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.alibaba.android.vlayout.LayoutHelper;
import com.alibaba.android.vlayout.layout.GridLayoutHelper;
import com.alibaba.android.vlayout.layout.StaggeredGridLayoutHelper;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.cachalot.CachalotEventServiceImpl;
import com.ss.ugc.android.cachalot.common.container.core.CachalotLayoutManager;
import com.ss.ugc.android.cachalot.core.monitor.CachalotEvent;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z4P, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z4P {
    public static void LJ(Throwable th) {
        LJFF(th);
        CachalotEvent.IService iServiceLJ = CachalotEventServiceImpl.LJ();
        if (iServiceLJ != null) {
            iServiceLJ.LIZ(th);
        }
    }

    public static void LJFF(Throwable th) {
        String message;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AsyncBindException: ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        Ensure.ensureNotReachHereWithLogType("AsyncBindException", th, StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static Integer LIZ(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return null;
        }
        if (layoutManager instanceof CachalotLayoutManager) {
            return Integer.valueOf(((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition());
        }
        if (layoutManager instanceof LinearLayoutManager) {
            return Integer.valueOf(((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition());
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            int[] iArrFindFirstVisibleItemPositions = ((StaggeredGridLayoutManager) layoutManager).findFirstVisibleItemPositions(null);
            if (iArrFindFirstVisibleItemPositions == null) {
                return null;
            }
            return ArraysKt___ArraysKt.minOrNull(iArrFindFirstVisibleItemPositions);
        }
        if (!(layoutManager instanceof GridLayoutManager)) {
            return null;
        }
        return Integer.valueOf(((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition());
    }

    @JvmStatic
    public static Integer LIZIZ(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return null;
        }
        if (layoutManager instanceof CachalotLayoutManager) {
            return Integer.valueOf(((LinearLayoutManager) layoutManager).findLastVisibleItemPosition());
        }
        if (layoutManager instanceof LinearLayoutManager) {
            return Integer.valueOf(((LinearLayoutManager) layoutManager).findLastVisibleItemPosition());
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            int[] iArrFindLastVisibleItemPositions = ((StaggeredGridLayoutManager) layoutManager).findLastVisibleItemPositions(null);
            if (iArrFindLastVisibleItemPositions == null) {
                return null;
            }
            return ArraysKt___ArraysKt.maxOrNull(iArrFindLastVisibleItemPositions);
        }
        if (!(layoutManager instanceof GridLayoutManager)) {
            return null;
        }
        return Integer.valueOf(((LinearLayoutManager) layoutManager).findLastVisibleItemPosition());
    }

    public static View LIZJ(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        int childCount = recyclerView.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i2);
            if (recyclerView.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).getAdapterPosition() == i) {
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            }
        }
        return null;
    }

    @JvmStatic
    public static int LIZLLL(RecyclerView recyclerView, Integer num) {
        RecyclerView.LayoutManager layoutManager;
        if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
            if (layoutManager instanceof CachalotLayoutManager) {
                if (num != null) {
                    num.intValue();
                    LayoutHelper layoutHelperLJIIZILJ = ((CachalotLayoutManager) layoutManager).LJIIZILJ(num.intValue());
                    if (layoutHelperLJIIZILJ instanceof StaggeredGridLayoutHelper) {
                        return ((StaggeredGridLayoutHelper) layoutHelperLJIIZILJ).getLane();
                    }
                    if (layoutHelperLJIIZILJ instanceof GridLayoutHelper) {
                        return ((GridLayoutHelper) layoutHelperLJIIZILJ).getSpanCount();
                    }
                    return 1;
                }
                return 1;
            }
            if (layoutManager instanceof GridLayoutManager) {
                return ((GridLayoutManager) layoutManager).getSpanCount();
            }
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                return ((StaggeredGridLayoutManager) layoutManager).getSpanCount();
            }
            return 1;
        }
        return 1;
    }
}
