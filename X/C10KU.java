package X;

import Y.ARunnableS44S0101000_38;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10KU, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C10KU<Item> {
    public abstract RecyclerView.ViewHolder LIZJ(ViewGroup viewGroup, C2180481AFf<Item, ?, ?> c2180481AFf, int i);

    public boolean LIZLLL() {
        return this instanceof C10FE;
    }

    public int LJ() {
        return -2;
    }

    public abstract boolean LJFF(Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    public void LJIIIIZZ(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C10KW) {
            ((C10KW) holder).detach();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LJIIIZ(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C10KV) {
            ((C10KV) holder).unbind();
        }
    }

    public void LIZ(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        View view = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "holder.itemView");
        if (view.getLayoutParams() == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, LJ()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LJII(RecyclerView.ViewHolder holder) {
        C10KX c10kx;
        C10KX c10kx2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        View view = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "holder.itemView");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
            if (layoutParams2.isFullSpan() != LIZLLL()) {
                layoutParams2.setFullSpan(LIZLLL());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
        }
        ViewParent parent = view.getParent();
        if (parent instanceof RecyclerView) {
            RecyclerView.LayoutManager layoutManager = ((RecyclerView) parent).getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                if (LIZLLL()) {
                    GridLayoutManager.SpanSizeLookup spanSizeLookup = ((GridLayoutManager) layoutManager).getSpanSizeLookup();
                    if ((spanSizeLookup instanceof C10KX) && (c10kx2 = (C10KX) spanSizeLookup) != null) {
                        int itemViewType = holder.getItemViewType();
                        if (!c10kx2.LIZLLL.contains(Integer.valueOf(itemViewType))) {
                            c10kx2.LJ.post(new ARunnableS44S0101000_38(c10kx2, itemViewType, 1));
                        }
                    }
                } else {
                    GridLayoutManager.SpanSizeLookup spanSizeLookup2 = ((GridLayoutManager) layoutManager).getSpanSizeLookup();
                    if ((spanSizeLookup2 instanceof C10KX) && (c10kx = (C10KX) spanSizeLookup2) != null) {
                        int itemViewType2 = holder.getItemViewType();
                        if (c10kx.LIZLLL.contains(Integer.valueOf(itemViewType2))) {
                            c10kx.LJ.post(new ARunnableS44S0101000_38(c10kx, itemViewType2, 2));
                        }
                    }
                }
            }
        }
        if (holder instanceof C10KW) {
            ((C10KW) holder).LIZIZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LIZIZ(List<? extends Item> items, int i, RecyclerView.ViewHolder holder, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (holder instanceof C10KV) {
            ((C10KV) holder).bind(items.get(i), i, payloads);
        }
    }

    public final void LJI(List<? extends Item> items, int i, RecyclerView.ViewHolder holder, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        LIZIZ(items, i, holder, payloads);
        LIZ(holder);
    }
}
