package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o3n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1462800o3n extends RecyclerView.Adapter<AbstractC1462760o3j<Object>> {
    public List<C1462500o3J> a;
    public final Long b;
    public final C1462780o3l c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public final void setData(List<C1462500o3J> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = data;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1462780o3l c1462780o3l = this.c;
        C1462500o3J data = this.a.get(i);
        c1462780o3l.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        c1462780o3l.LIZ(data).LIZIZ(holder, data);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        C1462780o3l c1462780o3l = this.c;
        C1462500o3J data = this.a.get(i);
        c1462780o3l.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC1462790o3m<Object, AbstractC1462760o3j<Object>> interfaceC1462790o3mLIZ = c1462780o3l.LIZ(data);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(container.getContext());
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        return interfaceC1462790o3mLIZ.LIZ(layoutInflaterFrom, container);
    }

    public C1462800o3n(Long l, List iconList, List delegate) {
        Intrinsics.checkNotNullParameter(iconList, "iconList");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.a = iconList;
        this.b = l;
        this.c = new C1462780o3l(delegate);
    }
}
