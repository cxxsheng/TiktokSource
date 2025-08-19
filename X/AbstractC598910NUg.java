package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NUg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC598910NUg<VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {
    public boolean a;

    public boolean LLLLIL(VH holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        return false;
    }

    public abstract int getBasicItemCount();

    public abstract int getBasicItemViewType(int i);

    public abstract void onBindBasicViewHolder(VH vh, int i);

    public void onBindFooterViewHolder(VH holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    public abstract VH onCreateBasicViewHolder(ViewGroup viewGroup, int i);

    public abstract VH onCreateFooterViewHolder(ViewGroup viewGroup);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int basicItemCount = getBasicItemCount();
        if (this.a) {
            return basicItemCount + 1;
        }
        return basicItemCount;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.a && i >= getItemCount() - 1) {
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
            ((GridLayoutManager) layoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup(this) { // from class: X.0NUh
                public final /* synthetic */ AbstractC598910NUg<VH> LIZ;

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

    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewAttachedToWindow(VH r4) {
        /*
            r3 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            super.onViewAttachedToWindow(r4)
            int r0 = r4.getLayoutPosition()
            int r1 = r3.getItemViewType(r0)
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = 0
            if (r1 == r0) goto L23
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r1 == r0) goto L23
            r4.getLayoutPosition()
            boolean r0 = r3.LLLLIL(r4)
            if (r0 == 0) goto L24
        L23:
            r2 = 1
        L24:
            android.view.View r0 = r4.itemView
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            boolean r0 = r1 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams
            if (r0 == 0) goto L35
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LayoutParams r1 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams) r1
            if (r1 == 0) goto L35
            r1.setFullSpan(r2)
        L35:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC598910NUg.onViewAttachedToWindow(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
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
            if (getBasicItemCount() > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            view.setVisibility(i2);
            onBindFooterViewHolder(holder);
        }
    }
}
