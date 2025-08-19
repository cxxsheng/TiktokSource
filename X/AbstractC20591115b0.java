package X;

import Y.AObjectS179S0100000_42;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.ec.core.data.PagingLoadingStatus;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.shopping.anchorv3.auction.AuctionOfferRecordItemView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15b0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public abstract class AbstractC20591115b0<T, VH extends RecyclerView.ViewHolder> extends C1AJ2<T, VH> {
    public boolean b;

    public abstract void onBindBasicViewHolder(VH vh, int i);

    @Override // X.C1AJ2, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int itemCount = super.getItemCount();
        if (this.b) {
            return itemCount + 1;
        }
        return itemCount;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC20591115b0(C20591715b6 diffCallback) {
        super(diffCallback);
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.b && i >= getItemCount() - 1) {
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
            ((GridLayoutManager) layoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup(this) { // from class: X.0xcq
                public final /* synthetic */ AbstractC20591115b0<T, VH> LIZ;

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

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(VH holder, int i) {
        int i2;
        C20584315Zu c20584315Zu;
        Intrinsics.checkNotNullParameter(holder, "holder");
        int itemViewType = getItemViewType(i);
        if (itemViewType != Integer.MIN_VALUE) {
            if (itemViewType != Integer.MAX_VALUE) {
                onBindBasicViewHolder(holder, i);
                return;
            }
            View view = holder.itemView;
            if (super.getItemCount() > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            view.setVisibility(i2);
            LiveData<PagingLoadingStatus> liveData = null;
            if (!(holder instanceof C20584315Zu) || (c20584315Zu = (C20584315Zu) holder) == null) {
                return;
            }
            LiveData<PagingLoadingStatus> liveData2 = c20584315Zu.b.d;
            if (liveData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pagingLoadingStatus");
                liveData2 = null;
            }
            c20584315Zu.h2(liveData2.getValue());
            LiveData<PagingLoadingStatus> liveData3 = c20584315Zu.b.d;
            if (liveData3 != null) {
                liveData = liveData3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("pagingLoadingStatus");
            }
            liveData.observe(c20584315Zu.a, new AObjectS179S0100000_42(c20584315Zu, 25));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final VH onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != Integer.MIN_VALUE) {
            if (i != Integer.MAX_VALUE) {
                int i2 = C20591215b1.b;
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                View viewInflate = PluginResourcesKt.inflate(PluginResourcesKt.pluginContext(context, true), R.layout.__res_0x7f0d33f6, parent, false);
                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv3.auction.AuctionOfferRecordItemView");
                return new C20591215b1((AuctionOfferRecordItemView) viewInflate);
            }
            C20591515b4 c20591515b4 = (C20591515b4) this;
            int i3 = C20584315Zu.e;
            LifecycleOwner lifecycleOwner = c20591515b4.c;
            C350590Di2 viewModel = c20591515b4.d;
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Context context2 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C20584315Zu c20584315Zu = new C20584315Zu(PluginResourcesKt.inflate(PluginResourcesKt.pluginContext(context2, true), R.layout.__res_0x7f0d34d9, parent, false), lifecycleOwner, viewModel);
            Intrinsics.checkNotNull(c20584315Zu);
            return c20584315Zu;
        }
        Intrinsics.checkNotNull(null);
        return null;
    }
}
