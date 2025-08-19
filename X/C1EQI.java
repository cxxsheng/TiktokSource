package X;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EQI, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EQI {
    public final RecyclerView.Adapter<RecyclerView.ViewHolder> LIZ;
    public final C1EQK LIZIZ;
    public int LIZJ;

    public C1EQI(RecyclerView.Adapter adapter, C1EQH callback) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = adapter;
        this.LIZIZ = callback;
        this.LIZJ = adapter.getItemCount();
        adapter.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.1EQJ
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                C1EQI c1eqi = this.LIZ;
                c1eqi.LIZJ = c1eqi.LIZ.getItemCount();
                C1EQI c1eqi2 = this.LIZ;
                c1eqi2.LIZIZ.LJFF(c1eqi2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                C1EQI c1eqi = this.LIZ;
                c1eqi.LIZIZ.LIZIZ(c1eqi, i, i2, null);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                C1EQI c1eqi = this.LIZ;
                c1eqi.LIZJ = c1eqi.LIZ.getItemCount();
                C1EQI c1eqi2 = this.LIZ;
                c1eqi2.LIZIZ.LIZJ(c1eqi2, i, i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                C1EQI c1eqi = this.LIZ;
                c1eqi.LIZJ = c1eqi.LIZ.getItemCount();
                C1EQI c1eqi2 = this.LIZ;
                c1eqi2.LIZIZ.LIZLLL(c1eqi2, i, i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2, Object obj) {
                C1EQI c1eqi = this.LIZ;
                c1eqi.LIZIZ.LIZIZ(c1eqi, i, i2, obj);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                C1EQI c1eqi = this.LIZ;
                c1eqi.LIZIZ.LIZ(c1eqi, i, i2);
            }
        });
    }
}
