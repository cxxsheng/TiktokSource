package X;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1DMx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2258921DMx<T> extends C1D2A {
    public List<T> i;
    public int j;

    public AbstractC2258921DMx() {
        registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.1DMy
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                AbstractC2258921DMx abstractC2258921DMx = this.LIZ;
                abstractC2258921DMx.j = abstractC2258921DMx.getItemCount();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                AbstractC2258921DMx abstractC2258921DMx = this.LIZ;
                abstractC2258921DMx.j = abstractC2258921DMx.getItemCount();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                AbstractC2258921DMx abstractC2258921DMx = this.LIZ;
                abstractC2258921DMx.j = abstractC2258921DMx.getItemCount();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                AbstractC2258921DMx abstractC2258921DMx = this.LIZ;
                abstractC2258921DMx.j = abstractC2258921DMx.getItemCount();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                AbstractC2258921DMx abstractC2258921DMx = this.LIZ;
                abstractC2258921DMx.j = abstractC2258921DMx.getItemCount();
            }
        });
    }

    @Override // X.C1D2B
    public int getBasicItemCount() {
        List<T> list = this.i;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void setData(List<T> list) {
        this.i = list;
        notifyDataSetChanged();
    }

    public final void addData(List<T> list) {
        if (list != null && !list.isEmpty()) {
            if (this.i == null) {
                this.i = new ArrayList();
            }
            this.i.addAll(list);
            notifyDataSetChanged();
        }
    }

    @Override // X.C1D2B
    public final void onShowFooterChanged(boolean z) {
        if (z) {
            notifyItemInserted(getItemCount() - 1);
        } else {
            notifyItemRemoved(getItemCount());
        }
        this.j = getItemCount();
    }

    public final void LLLLLIL(List<T> list) {
        this.i = list;
        int itemCount = getItemCount();
        int i = this.j;
        int i2 = itemCount - i;
        if (i2 < 0) {
            notifyDataSetChanged();
        } else if (this.a) {
            notifyItemRangeInserted(i - 1, i2);
            notifyItemChanged(getItemCount() - 1);
        } else {
            notifyItemRangeInserted(i, i2);
        }
    }
}
