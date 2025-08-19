package X;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k2Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1308270k2Y<DATA, VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {
    public boolean a;
    public List<? extends DATA> b;

    public void LLLLIL(Object obj, RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int size;
        List<? extends DATA> list = this.b;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (this.a) {
            return size * 3;
        }
        return size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(VH holder, int i) {
        int size;
        Object orNull;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<? extends DATA> list = this.b;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (this.a) {
            i %= size;
        }
        List<? extends DATA> list2 = this.b;
        if (list2 != null) {
            orNull = CollectionsKt___CollectionsKt.getOrNull(list2, i);
        } else {
            orNull = null;
        }
        LLLLIL(orNull, holder, i);
    }
}
