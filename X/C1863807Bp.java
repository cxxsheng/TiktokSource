package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Bp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1863807Bp extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<? extends Model> a;
    public final /* synthetic */ C1864307Bu<Model> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List list = this.a;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            list = null;
        }
        return list.size();
    }

    public C1863807Bp(C1864307Bu c1864307Bu) {
        this.b = c1864307Bu;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup rv, int i) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        final View viewCreateItemView = this.b.LIZJ.createItemView(rv, 4.5f, null);
        return new RecyclerView.ViewHolder(viewCreateItemView) { // from class: X.07CM
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder vh, int i) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        InterfaceC1824506yW<Model> interfaceC1824506yW = this.b.LIZJ;
        List list = this.a;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            list = null;
        }
        Object obj = list.get(i);
        View itemView = vh.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        interfaceC1824506yW.bindData(null, obj, itemView, i);
    }
}
