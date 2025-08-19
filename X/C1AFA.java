package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.fluent2.cache.ListCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AFA, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AFA {
    public final C1AE8<?> LIZ;
    public final InterfaceC2180411AEy<?> LIZIZ;
    public RecyclerView LIZJ;
    public boolean LIZLLL;

    public final void LIZ(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (!this.LIZLLL && layoutManager != null) {
            this.LIZLLL = true;
            if (!(layoutManager instanceof GridLayoutManager)) {
                return;
            }
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            if (!(gridLayoutManager.getSpanSizeLookup() instanceof C1AF9)) {
                int spanCount = gridLayoutManager.getSpanCount();
                C1AE8<?> c1ae8 = this.LIZ;
                InterfaceC2180411AEy<?> interfaceC2180411AEy = this.LIZIZ;
                GridLayoutManager.SpanSizeLookup spanSizeLookup = gridLayoutManager.getSpanSizeLookup();
                Intrinsics.checkNotNullExpressionValue(spanSizeLookup, "layoutManager.spanSizeLookup");
                gridLayoutManager.setSpanSizeLookup(new C1AF9(spanCount, c1ae8, interfaceC2180411AEy, recyclerView, spanSizeLookup));
            }
        }
    }

    public final void LIZJ(RecyclerView recyclerView) {
        GridLayoutManager gridLayoutManager;
        C1AF9 c1af9;
        GridLayoutManager.SpanSizeLookup spanSizeLookup;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof GridLayoutManager) && (gridLayoutManager = (GridLayoutManager) layoutManager) != null) {
            GridLayoutManager.SpanSizeLookup spanSizeLookup2 = gridLayoutManager.getSpanSizeLookup();
            if ((spanSizeLookup2 instanceof C1AF9) && (c1af9 = (C1AF9) spanSizeLookup2) != null && (spanSizeLookup = c1af9.LJ) != null) {
                gridLayoutManager.setSpanSizeLookup(spanSizeLookup);
            }
        }
        this.LIZJ = null;
    }

    public C1AFA(C1AE8 uiConfig, ListCache cache) {
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        Intrinsics.checkNotNullParameter(cache, "cache");
        this.LIZ = uiConfig;
        this.LIZIZ = cache;
    }

    public final void LIZIZ(int i, RecyclerView.ViewHolder holder) {
        RecyclerView.LayoutManager layoutManager;
        StaggeredGridLayoutManager.LayoutParams layoutParams;
        StaggeredGridLayoutManager.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i != 0) {
            return;
        }
        RecyclerView recyclerView = this.LIZJ;
        if (recyclerView == null) {
            layoutManager = null;
        } else {
            layoutManager = recyclerView.getLayoutManager();
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            View view = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(view, "holder.itemView");
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams2 = new StaggeredGridLayoutManager.LayoutParams(-1, -2);
            } else if (layoutParams3 instanceof StaggeredGridLayoutManager.LayoutParams) {
                layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams3;
            } else {
                if (layoutParams3 instanceof RecyclerView.LayoutParams) {
                    layoutParams = new StaggeredGridLayoutManager.LayoutParams((RecyclerView.LayoutParams) layoutParams3);
                } else if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                    layoutParams = new StaggeredGridLayoutManager.LayoutParams((ViewGroup.MarginLayoutParams) layoutParams3);
                } else {
                    layoutParams = new StaggeredGridLayoutManager.LayoutParams(layoutParams3);
                }
                layoutParams2 = layoutParams;
            }
            layoutParams2.setFullSpan(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
            return;
        }
        if (!(layoutManager instanceof GridLayoutManager)) {
            return;
        }
        GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
        if (gridLayoutManager.getSpanSizeLookup() instanceof C1AF9) {
            return;
        }
        int spanCount = gridLayoutManager.getSpanCount();
        C1AE8<?> c1ae8 = this.LIZ;
        InterfaceC2180411AEy<?> interfaceC2180411AEy = this.LIZIZ;
        GridLayoutManager.SpanSizeLookup spanSizeLookup = gridLayoutManager.getSpanSizeLookup();
        Intrinsics.checkNotNullExpressionValue(spanSizeLookup, "layoutManager.spanSizeLookup");
        gridLayoutManager.setSpanSizeLookup(new C1AF9(spanCount, c1ae8, interfaceC2180411AEy, recyclerView, spanSizeLookup));
        recyclerView.requestLayout();
    }
}
