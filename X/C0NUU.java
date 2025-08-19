package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NUU, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class C0NUU<T, VH extends RecyclerView.ViewHolder> extends C1AJ2<T, VH> {
    public boolean b;

    public boolean LLLLLILLIL(int i) {
        return false;
    }

    public abstract int getBasicItemViewType(int i);

    public abstract void onBindBasicViewHolder(VH vh, int i);

    public abstract void onBindFooterViewHolder(VH vh);

    public abstract VH onCreateBasicViewHolder(ViewGroup viewGroup, int i);

    public abstract VH onCreateFooterViewHolder(ViewGroup viewGroup);

    @Override // X.C1AJ2, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int itemCount = super.getItemCount();
        if (this.b) {
            return itemCount + 1;
        }
        return itemCount;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NUU(DiffUtil.ItemCallback<T> diffCallback) {
        super(diffCallback);
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.b && i >= getItemCount() - 1) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        return getBasicItemViewType(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        final RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            ((GridLayoutManager) layoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup(this) { // from class: X.0NUY
                public final /* synthetic */ C0NUU<T, VH> LIZ;

                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    int itemViewType = this.LIZ.getItemViewType(i);
                    if (itemViewType != Integer.MIN_VALUE && itemViewType != Integer.MAX_VALUE && !this.LIZ.LLLLLILLIL(i)) {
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
        if (itemViewType == Integer.MIN_VALUE || itemViewType == Integer.MAX_VALUE || LLLLLILLIL(holder.getLayoutPosition())) {
            z = true;
        }
        ViewGroup.LayoutParams layoutParams2 = holder.itemView.getLayoutParams();
        if ((layoutParams2 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams2) != null) {
            layoutParams.setFullSpan(z);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final VH onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != Integer.MIN_VALUE) {
            if (i != Integer.MAX_VALUE) {
                return (VH) onCreateBasicViewHolder(parent, i);
            }
            VH vh = (VH) onCreateFooterViewHolder(parent);
            Intrinsics.checkNotNull(vh);
            return vh;
        }
        Intrinsics.checkNotNull(null);
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(VH holder, int i) {
        int i2;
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
            onBindFooterViewHolder(holder);
        }
    }
}
