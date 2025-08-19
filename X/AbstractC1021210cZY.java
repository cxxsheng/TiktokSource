package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cZY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC1021210cZY extends AbstractC1021180cZV {
    public final RecyclerView.Adapter<RecyclerView.ViewHolder> a;
    public final boolean b;
    public boolean c;

    public abstract RecyclerView.ViewHolder LLJLLL(ViewGroup viewGroup);

    public abstract void LLLLL(RecyclerView.ViewHolder viewHolder);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.getItemCount() + LLLLJI();
    }

    public final int LLLLJI() {
        int itemCount = this.a.getItemCount();
        if ((!this.b || itemCount != 0) && this.c) {
            return 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.c && i == 0) {
            return -2147483646;
        }
        return this.a.getItemViewType(i - LLLLJI());
    }

    public AbstractC1021210cZY(RecyclerView.Adapter<RecyclerView.ViewHolder> delegate, boolean z) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.a = delegate;
        this.b = z;
        delegate.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0cZZ
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                this.LIZ.notifyDataSetChanged();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                AbstractC1021210cZY abstractC1021210cZY = this.LIZ;
                abstractC1021210cZY.notifyItemRangeChanged(i + abstractC1021210cZY.LLLLJI(), i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                AbstractC1021210cZY abstractC1021210cZY = this.LIZ;
                abstractC1021210cZY.notifyItemRangeInserted(i + abstractC1021210cZY.LLLLJI(), i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                AbstractC1021210cZY abstractC1021210cZY = this.LIZ;
                abstractC1021210cZY.notifyItemRangeRemoved(i + abstractC1021210cZY.LLLLJI(), i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2, Object obj) {
                AbstractC1021210cZY abstractC1021210cZY = this.LIZ;
                abstractC1021210cZY.notifyItemRangeChanged(i + abstractC1021210cZY.LLLLJI(), i2, obj);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                AbstractC1021210cZY abstractC1021210cZY = this.LIZ;
                abstractC1021210cZY.notifyItemMoved(i + abstractC1021210cZY.LLLLJI(), i2 + this.LIZ.LLLLJI());
            }
        });
        this.c = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (getItemViewType(i) == -2147483646) {
            LLLLL(holder);
        } else {
            this.a.onBindViewHolder(holder, i - LLLLJI());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (-2147483646 == i) {
            return LLJLLL(parent);
        }
        RecyclerView.ViewHolder viewHolderOnCreateViewHolder = this.a.onCreateViewHolder(parent, i);
        Intrinsics.checkNotNull(viewHolderOnCreateViewHolder);
        return viewHolderOnCreateViewHolder;
    }

    @Override // X.AbstractC1021180cZV
    public int LLLLIL(int i, GridLayoutManager gridLayoutManager) {
        Intrinsics.checkNotNullParameter(gridLayoutManager, "gridLayoutManager");
        if (getItemViewType(i) == -2147483646) {
            return gridLayoutManager.getSpanCount();
        }
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.a;
        if (adapter instanceof AbstractC1021180cZV) {
            return ((AbstractC1021180cZV) adapter).LLLLIL(i - LLLLJI(), gridLayoutManager);
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (getItemViewType(i) == -2147483646) {
            onBindViewHolder(holder, i);
        } else {
            this.a.onBindViewHolder(holder, i - LLLLJI(), payloads);
        }
    }
}
