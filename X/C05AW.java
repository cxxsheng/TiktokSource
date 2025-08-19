package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05AW, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05AW extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<C1389305Pc> a = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        C1389205Pb c1389205Pb;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1389305Pc c1389305Pc = (C1389305Pc) CollectionsKt___CollectionsKt.getOrNull(this.a, i);
        View view = holder.itemView;
        if ((view instanceof C1389205Pb) && (c1389205Pb = (C1389205Pb) view) != null) {
            c1389205Pb.setItem(c1389305Pc);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final C1389205Pb c1389205Pb = new C1389205Pb(context);
        return new RecyclerView.ViewHolder(c1389205Pb) { // from class: X.05AX
        };
    }
}
