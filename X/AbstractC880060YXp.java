package X;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YXp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC880060YXp<T> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<? extends T> a;

    public abstract void LLLLIL(Object obj, RecyclerView.ViewHolder viewHolder, int i);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<? extends T> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final void setData(List<? extends T> list) {
        this.a = list;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        T t2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<? extends T> list = this.a;
        if (list != null) {
            t2 = list.get(i);
        } else {
            t2 = null;
        }
        LLLLIL(t2, holder, i);
    }
}
