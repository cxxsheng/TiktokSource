package X;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.RenamedSparseArrayCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* renamed from: X.1EKQ, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EKQ extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final RecyclerView.Adapter c;
    public final RenamedSparseArrayCompat<View> a = new RenamedSparseArrayCompat<>();
    public final RenamedSparseArrayCompat<View> b = new RenamedSparseArrayCompat<>();
    public final C1078270e3a d = new RecyclerView.AdapterDataObserver() { // from class: X.0e3a
        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onChanged() {
            this.LIZ.notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int i, int i2) {
            C1EKQ c1ekq = this.LIZ;
            c1ekq.notifyItemRangeInserted(c1ekq.LLLLIL() + i, i2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeRemoved(int i, int i2) {
            C1EKQ c1ekq = this.LIZ;
            c1ekq.notifyItemRangeRemoved(c1ekq.LLLLIL() + i, i2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i, int i2) {
            C1EKQ c1ekq = this.LIZ;
            c1ekq.notifyItemRangeChanged(c1ekq.LLLLIL() + i, i2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeChanged(int i, int i2, Object obj) {
            C1EKQ c1ekq = this.LIZ;
            c1ekq.notifyItemRangeChanged(c1ekq.LLLLIL() + i, i2, obj);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeMoved(int i, int i2, int i3) {
            C1EKQ c1ekq = this.LIZ;
            c1ekq.notifyItemMoved(c1ekq.LLLLIL() + i, this.LIZ.LLLLIL() + i2);
        }
    };

    public final int LLLLIL() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return LLLLIL() + this.b.size() + this.c.getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void registerAdapterDataObserver(RecyclerView.AdapterDataObserver adapterDataObserver) {
        super.registerAdapterDataObserver(adapterDataObserver);
        this.c.registerAdapterDataObserver(this.d);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void unregisterAdapterDataObserver(RecyclerView.AdapterDataObserver adapterDataObserver) {
        super.unregisterAdapterDataObserver(adapterDataObserver);
        this.c.unregisterAdapterDataObserver(this.d);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0e3a] */
    public C1EKQ(RecyclerView.Adapter adapter) {
        this.c = adapter;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i < LLLLIL()) {
            return this.a.keyAt(i);
        }
        if (i >= LLLLIL() + this.c.getItemCount()) {
            return this.b.keyAt((i - LLLLIL()) - this.c.getItemCount());
        }
        return this.c.getItemViewType(i - LLLLIL());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        this.c.onAttachedToRecyclerView(recyclerView);
        final C1EKS c1eks = new C1EKS(this);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            final GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            final GridLayoutManager.SpanSizeLookup spanSizeLookup = gridLayoutManager.getSpanSizeLookup();
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.1EKR
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    C1EKT c1ekt = c1eks;
                    GridLayoutManager gridLayoutManager2 = gridLayoutManager;
                    GridLayoutManager.SpanSizeLookup spanSizeLookup2 = spanSizeLookup;
                    C1EKS c1eks2 = (C1EKS) c1ekt;
                    int itemViewType = c1eks2.LIZ.getItemViewType(i);
                    if (c1eks2.LIZ.a.get(itemViewType) != null) {
                        return gridLayoutManager2.getSpanCount();
                    }
                    if (c1eks2.LIZ.b.get(itemViewType) != null) {
                        return gridLayoutManager2.getSpanCount();
                    }
                    if (spanSizeLookup2 != null) {
                        return spanSizeLookup2.getSpanSize(i - c1eks2.LIZ.LLLLIL());
                    }
                    return 1;
                }
            });
            gridLayoutManager.setSpanCount(gridLayoutManager.getSpanCount());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        ViewGroup.LayoutParams layoutParams;
        this.c.onViewAttachedToWindow(viewHolder);
        int layoutPosition = viewHolder.getLayoutPosition();
        if ((layoutPosition < LLLLIL() || layoutPosition >= LLLLIL() + this.c.getItemCount()) && (layoutParams = viewHolder.itemView.getLayoutParams()) != null && (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (i < LLLLIL() || i >= LLLLIL() + this.c.getItemCount()) {
            return;
        }
        this.c.onBindViewHolder(viewHolder, i - LLLLIL());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (this.a.get(i) != null) {
            viewGroup.getContext();
            final View view = this.a.get(i);
            RecyclerView.ViewHolder viewHolder = new RecyclerView.ViewHolder(view) { // from class: X.1Bnr
                public final View a;

                {
                    super(view);
                    this.a = view;
                    new SparseArray();
                }
            };
            viewHolder.setIsRecyclable(false);
            return viewHolder;
        }
        if (this.b.get(i) != null) {
            viewGroup.getContext();
            final View view2 = this.b.get(i);
            RecyclerView.ViewHolder viewHolder2 = new RecyclerView.ViewHolder(view2) { // from class: X.1Bnr
                public final View a;

                {
                    super(view2);
                    this.a = view2;
                    new SparseArray();
                }
            };
            viewHolder2.setIsRecyclable(false);
            return viewHolder2;
        }
        return this.c.onCreateViewHolder(viewGroup, i);
    }
}
