package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gfo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractC2342371Gfo<T, VH extends RecyclerView.ViewHolder> extends C1AJ2<T, VH> {
    public boolean b;

    public abstract void LLLLLILLIL(VH vh, int i, List<Object> list);

    @Override // X.C1AJ2, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int itemCount = super.getItemCount();
        if (this.b) {
            return itemCount + 1;
        }
        return itemCount;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2342371Gfo(C2342661GgH diffCallback) {
        super(diffCallback);
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        final RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            ((GridLayoutManager) layoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup(this) { // from class: X.1GgD
                public final /* synthetic */ AbstractC2342371Gfo<T, VH> LIZ;

                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    int itemViewType = this.LIZ.getItemViewType(i);
                    if (itemViewType != Integer.MIN_VALUE && itemViewType != Integer.MAX_VALUE) {
                        this.LIZ.getClass();
                        return 1;
                    }
                    return ((GridLayoutManager) layoutManager).getSpanCount();
                }

                {
                    this.LIZ = this;
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(VH holder) {
        StaggeredGridLayoutManager.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        int itemViewType = getItemViewType(holder.getLayoutPosition());
        boolean z = false;
        if (itemViewType != Integer.MIN_VALUE && itemViewType != Integer.MAX_VALUE) {
            holder.getLayoutPosition();
        } else {
            z = true;
        }
        ViewGroup.LayoutParams layoutParams2 = holder.itemView.getLayoutParams();
        if ((layoutParams2 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams2) != null) {
            layoutParams.setFullSpan(z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0049  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getItemViewType(int r7) {
        /*
            r6 = this;
            boolean r0 = r6.b
            r4 = 1
            if (r0 == 0) goto L10
            int r0 = r6.getItemCount()
            int r0 = r0 - r4
            if (r7 < r0) goto L10
            r3 = 2147483647(0x7fffffff, float:NaN)
        Lf:
            return r3
        L10:
            r3 = 0
            r2 = r6
            com.bytedance.locallife.live.goodsshelves.adapter.LiveLocalLifePagedGoodsAdapter r2 = (com.bytedance.locallife.live.goodsshelves.adapter.LiveLocalLifePagedGoodsAdapter) r2
            int r0 = r2.getItemCount()
            int r0 = r0 - r4
            if (r7 > r0) goto Lf
            java.lang.Object r5 = r2.getItem(r7)
            X.1Gfy r5 = (X.C2342471Gfy) r5
            if (r5 == 0) goto Lf
            boolean r0 = X.AnonymousClass0290.LIZ()
            if (r0 == 0) goto L49
            java.util.Map<java.lang.String, java.lang.Object> r0 = r5.LIZJ
            if (r0 == 0) goto L49
            boolean r0 = com.bytedance.locallife.live.dsl.LiveLocalLifeDSLEngine.LIZ
            java.lang.String r1 = r2.LLLLLJLJLL()
            java.lang.String r0 = "live_life_shelf_item"
            boolean r0 = com.bytedance.locallife.live.dsl.LiveLocalLifeDSLEngine.LIZIZ(r0, r1)
            if (r0 == 0) goto L49
            com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard r0 = r5.LIZ
            int r1 = r0.getCardDynamicType()
            r0 = 2
            if (r1 < r0) goto L49
            r3 = 8
        L46:
            r2.j = r3
            return r3
        L49:
            java.lang.String r0 = X.C2342301Gfh.LJIIJJI()
            boolean r0 = X.C2340471Gck.LIZJ(r0)
            if (r0 == 0) goto L46
            com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard r0 = r5.LIZ
            int r0 = r0.getCardDynamicType()
            if (r0 < r4) goto L46
            r3 = 7
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2342371Gfo.getItemViewType(int):int");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(VH holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        int itemViewType = getItemViewType(i);
        if (itemViewType != Integer.MIN_VALUE) {
            int i2 = 0;
            if (itemViewType != Integer.MAX_VALUE) {
                LLLLLILLIL(holder, i, null);
                return;
            }
            View view = holder.itemView;
            if (super.getItemCount() <= 0) {
                i2 = 8;
            }
            view.setVisibility(i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00be  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final VH onCreateViewHolder(android.view.ViewGroup r8, int r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2342371Gfo.onCreateViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(VH holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        int itemViewType = getItemViewType(i);
        if (itemViewType != Integer.MIN_VALUE) {
            int i2 = 0;
            if (itemViewType != Integer.MAX_VALUE) {
                LLLLLILLIL(holder, i, payloads);
                return;
            }
            View view = holder.itemView;
            if (super.getItemCount() <= 0) {
                i2 = 8;
            }
            view.setVisibility(i2);
        }
    }
}
