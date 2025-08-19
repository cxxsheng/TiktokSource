package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.livesdk.livecommerce.promotionlist.adapter.LivePromotionListPageAdapter;
import com.bytedance.android.livesdk.livecommerce.promotionlist.base.LivePromotionListFooterView;
import com.bytedance.android.livesdk.livecommerce.promotionlist.viewholder.LivePromotionListFooterViewHolder;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GgG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractC2342651GgG<T, VH extends RecyclerView.ViewHolder> extends AbstractC598900NUf<T, VH> {
    public boolean c;
    public boolean d;

    public abstract void LLLLLJIL(VH vh, int i, List<Object> list);

    public abstract void LLLLLJLJLL(VH vh);

    public abstract VH onCreateBasicViewHolder(ViewGroup viewGroup, int i);

    @Override // X.C1AJ2, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int itemCount = super.getItemCount();
        if (this.d) {
            itemCount++;
        }
        if (this.c) {
            return itemCount + 1;
        }
        return itemCount;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2342651GgG(C2182231ALy diffCallback) {
        super(diffCallback);
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.d && i == 0) {
            return Integer.MIN_VALUE;
        }
        if (this.c && i >= getItemCount() - 1) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        final RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            ((GridLayoutManager) layoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup(this) { // from class: X.1GgF
                public final /* synthetic */ AbstractC2342651GgG<T, VH> LIZ;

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
    public void onViewAttachedToWindow(VH holder) {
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

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(VH holder, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        int itemViewType = getItemViewType(i);
        if (itemViewType != Integer.MIN_VALUE) {
            if (itemViewType != Integer.MAX_VALUE) {
                LLLLLJIL(holder, i - (this.d ? 1 : 0), null);
                return;
            }
            View view = holder.itemView;
            if (super.getItemCount() > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            view.setVisibility(i2);
            LivePromotionListPageAdapter livePromotionListPageAdapter = (LivePromotionListPageAdapter) this;
            ((LivePromotionListFooterViewHolder) holder).h2(livePromotionListPageAdapter.e, livePromotionListPageAdapter.f6841t, livePromotionListPageAdapter.f);
            return;
        }
        LLLLLJLJLL(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final VH onCreateViewHolder(ViewGroup parent, int i) {
        LivePromotionListFooterView livePromotionListFooterView;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != Integer.MIN_VALUE) {
            if (i != Integer.MAX_VALUE) {
                return (VH) onCreateBasicViewHolder(parent, i);
            }
            LivePromotionListPageAdapter livePromotionListPageAdapter = (LivePromotionListPageAdapter) this;
            LivePromotionListFooterViewHolder livePromotionListFooterViewHolder = new LivePromotionListFooterViewHolder(parent, livePromotionListPageAdapter.g, livePromotionListPageAdapter.e);
            View view = livePromotionListFooterViewHolder.itemView;
            if ((view instanceof LivePromotionListFooterView) && (livePromotionListFooterView = (LivePromotionListFooterView) view) != null) {
                livePromotionListFooterView.setRecyclerView(livePromotionListPageAdapter.h);
            }
            Intrinsics.checkNotNull(livePromotionListFooterViewHolder);
            return livePromotionListFooterViewHolder;
        }
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C2344601GjP c2344601GjP = new C2344601GjP(new C282450AvQ(context));
        Intrinsics.checkNotNull(c2344601GjP);
        return c2344601GjP;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(VH holder, int i, List<Object> payloads) {
        int i2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        int itemViewType = getItemViewType(i);
        if (itemViewType != Integer.MIN_VALUE) {
            if (itemViewType != Integer.MAX_VALUE) {
                LLLLLJIL(holder, i - (this.d ? 1 : 0), payloads);
                return;
            }
            View view = holder.itemView;
            if (super.getItemCount() > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            view.setVisibility(i2);
            LivePromotionListPageAdapter livePromotionListPageAdapter = (LivePromotionListPageAdapter) this;
            ((LivePromotionListFooterViewHolder) holder).h2(livePromotionListPageAdapter.e, livePromotionListPageAdapter.f6841t, livePromotionListPageAdapter.f);
            return;
        }
        LLLLLJLJLL(holder);
    }
}
