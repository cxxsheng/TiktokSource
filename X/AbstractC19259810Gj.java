package X;

import Y.ASListenerS26S0100000_38;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Gj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public abstract class AbstractC19259810Gj<T, VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {
    public List<T> a;
    public final int b;
    public boolean c;
    public Function1<? super Integer, Unit> d;
    public int e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.a.size();
    }

    public AbstractC19259810Gj(List<T> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = data;
        this.b = 2;
        this.e = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        recyclerView.addOnScrollListener(new ASListenerS26S0100000_38(this, 1));
    }

    public void LLLLIL(List<? extends T> remoteData, boolean z) {
        Intrinsics.checkNotNullParameter(remoteData, "remoteData");
        if (z) {
            this.a = CollectionsKt___CollectionsKt.toMutableList((Collection) remoteData);
            notifyDataSetChanged();
        } else {
            int size = this.a.size();
            this.a.addAll(remoteData);
            notifyItemRangeInserted(size, remoteData.size());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(VH holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!this.c && this.d != null && this.e != 0 && i == Math.max(0, (getItemCount() - 1) - this.b)) {
            this.c = true;
            Function1<? super Integer, Unit> function1 = this.d;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(i));
            }
        }
    }
}
