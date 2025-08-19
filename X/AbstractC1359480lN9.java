package X;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0lN9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1359480lN9<T> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<T> a = new ArrayList();

    public final List<T> getData() {
        return CollectionsKt___CollectionsKt.toMutableList((Collection) this.a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    public final void setData(List<? extends T> list) {
        LLLLIL(list);
        notifyDataSetChanged();
    }

    public final T LJFF(int i) {
        return (T) ((ArrayList) this.a).get(i);
    }

    public final void LLLLIL(List<? extends T> list) {
        ((ArrayList) this.a).clear();
        if (list != null) {
            ((ArrayList) this.a).addAll(list);
        }
    }
}
