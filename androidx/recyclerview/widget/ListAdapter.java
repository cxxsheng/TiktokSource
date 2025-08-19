package androidx.recyclerview.widget;

import X.C09JX;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes14.dex */
public abstract class ListAdapter<T, VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {
    public final AsyncListDiffer<T> a;

    public void onCurrentListChanged(List<T> list, List<T> list2) {
    }

    public List<T> getCurrentList() {
        return this.a.getCurrentList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.a.getCurrentList().size();
    }

    public void submitList(List<T> list) {
        this.a.submitList(list);
    }

    public T getItem(int i) {
        return this.a.getCurrentList().get(i);
    }

    public ListAdapter(AsyncDifferConfig<T> asyncDifferConfig) {
        C09JX<T> c09jx = new C09JX<T>() { // from class: X.09LU
            @Override // X.C09JX
            public final void LIZ(List<T> list, List<T> list2) {
                this.LIZ.onCurrentListChanged(list, list2);
            }
        };
        AsyncListDiffer<T> asyncListDiffer = new AsyncListDiffer<>(new AdapterListUpdateCallback(this), asyncDifferConfig);
        this.a = asyncListDiffer;
        ((CopyOnWriteArrayList) asyncListDiffer.LIZLLL).add(c09jx);
    }

    public ListAdapter(DiffUtil.ItemCallback<T> itemCallback) {
        C09JX<T> c09jx = new C09JX<T>() { // from class: X.09LU
            @Override // X.C09JX
            public final void LIZ(List<T> list, List<T> list2) {
                this.LIZ.onCurrentListChanged(list, list2);
            }
        };
        AsyncListDiffer<T> asyncListDiffer = new AsyncListDiffer<>(new AdapterListUpdateCallback(this), new AsyncDifferConfig.Builder(itemCallback).build());
        this.a = asyncListDiffer;
        ((CopyOnWriteArrayList) asyncListDiffer.LIZLLL).add(c09jx);
    }

    public void submitList(List<T> list, Runnable runnable) {
        this.a.submitList(list, runnable);
    }
}
