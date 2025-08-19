package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FGY, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FGY extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<Integer> a;
    public final Function1<Integer, View> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.a.get(i).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0FGY(List<Integer> types, Function1<? super Integer, ? extends View> itemViewProvider) {
        Intrinsics.checkNotNullParameter(types, "types");
        Intrinsics.checkNotNullParameter(itemViewProvider, "itemViewProvider");
        this.a = types;
        this.b = itemViewProvider;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewInvoke = this.b.invoke(Integer.valueOf(i));
        return new RecyclerView.ViewHolder(viewInvoke) { // from class: X.0FGZ
        };
    }
}
