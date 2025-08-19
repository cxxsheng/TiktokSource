package X;

import android.util.SparseIntArray;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DY2, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DY2 {
    public final RecyclerView.Adapter<? extends RecyclerView.ViewHolder> LIZ;
    public final SparseIntArray LIZIZ;
    public final C1DYT LIZJ;

    public final void LIZ() {
        this.LIZIZ.clear();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1DYT] */
    public C1DY2(RecyclerView.Adapter<? extends RecyclerView.ViewHolder> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.LIZ = adapter;
        this.LIZIZ = new SparseIntArray(18);
        this.LIZJ = new RecyclerView.AdapterDataObserver() { // from class: X.1DYT
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                this.LIZ.LIZ();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                this.LIZ.LIZ();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                this.LIZ.LIZ();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                this.LIZ.LIZ();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                this.LIZ.LIZ();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2, Object obj) {
                this.LIZ.LIZ();
            }
        };
    }
}
