package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Be4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C297170Be4<T> extends RecyclerView.Adapter<AbstractC297150Be2<T>> {
    public final InterfaceC297200Be7<T> a;
    public final ArrayList<T> b;
    public Function2<? super T, ? super Integer, Unit> c;
    public final ArrayList<T> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public C297170Be4(C297180Be5 vhProvider) {
        Intrinsics.checkNotNullParameter(vhProvider, "vhProvider");
        this.a = vhProvider;
        this.b = new ArrayList<>();
        this.d = new ArrayList<>();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return this.a.LIZ(parent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC297150Be2 holder = (AbstractC297150Be2) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        T t2 = this.b.get(i);
        if (t2 != null) {
            holder.LLFFF(i, t2);
            if (!this.d.contains(t2)) {
                this.d.add(t2);
                Function2<? super T, ? super Integer, Unit> function2 = this.c;
                if (function2 != null) {
                    function2.invoke(t2, Integer.valueOf(i));
                }
            }
        }
    }
}
