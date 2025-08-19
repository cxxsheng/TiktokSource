package X;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DXD, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DXD<T extends RecyclerView.Adapter<?>> implements InterfaceC1843760xyF {
    public final T a;
    public final Function1<Integer, Integer> b;

    @Override // X.InterfaceC1843760xyF
    public final void notifyDataSetChanged() {
        this.a.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0DXD(T adapter, Function1<? super Integer, Integer> positionMapper) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(positionMapper, "positionMapper");
        this.a = adapter;
        this.b = positionMapper;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onInserted(int i, int i2) {
        if (i2 == 0) {
            return;
        }
        this.a.notifyItemRangeInserted(this.b.invoke(Integer.valueOf(i)).intValue(), i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onMoved(int i, int i2) {
        this.a.notifyItemMoved(this.b.invoke(Integer.valueOf(i)).intValue(), this.b.invoke(Integer.valueOf(i2)).intValue());
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onRemoved(int i, int i2) {
        if (i2 == 0) {
            return;
        }
        if (i == 0 && i2 == this.a.getItemCount()) {
            this.a.notifyDataSetChanged();
        }
        this.a.notifyItemRangeRemoved(this.b.invoke(Integer.valueOf(i)).intValue(), i2);
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onChanged(int i, int i2, Object obj) {
        this.a.notifyItemRangeChanged(this.b.invoke(Integer.valueOf(i)).intValue(), i2, obj);
    }
}
