package X;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.09Kq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2396909Kq extends RecyclerView.AdapterDataObserver {
    public final /* synthetic */ C2397409Kv LIZ;

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onChanged() {
        super.onChanged();
        C2397409Kv c2397409Kv = this.LIZ;
        c2397409Kv.B.LIZLLL(c2397409Kv.getItemCount());
    }

    public C2396909Kq(C2397409Kv c2397409Kv) {
        this.LIZ = c2397409Kv;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onItemRangeChanged(int i, int i2) {
        C2397409Kv c2397409Kv = this.LIZ;
        c2397409Kv.B.LIZLLL(c2397409Kv.getItemCount());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onItemRangeInserted(int i, int i2) {
        C2397409Kv c2397409Kv = this.LIZ;
        c2397409Kv.B.LIZLLL(c2397409Kv.getItemCount());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onItemRangeRemoved(int i, int i2) {
        C2397409Kv c2397409Kv = this.LIZ;
        c2397409Kv.B.LIZLLL(c2397409Kv.getItemCount());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onItemRangeMoved(int i, int i2, int i3) {
        C2397409Kv c2397409Kv = this.LIZ;
        c2397409Kv.B.LIZLLL(c2397409Kv.getItemCount());
    }
}
