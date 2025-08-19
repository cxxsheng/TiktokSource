package X;

import androidx.paging.PagedList;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.1AJ2, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1AJ2<T, VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {
    public final C1AJ0<T> a;

    public void LLLLJI() {
    }

    public void LLLLL(PagedList<T> pagedList) {
    }

    public final PagedList<T> LLLLIL() {
        C1AJ0<T> c1aj0 = this.a;
        PagedList<T> pagedList = c1aj0.LJI;
        if (pagedList == null) {
            return c1aj0.LJFF;
        }
        return pagedList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        C1AJ0<T> c1aj0 = this.a;
        PagedList<T> pagedList = c1aj0.LJFF;
        if (pagedList != null) {
            return pagedList.size();
        }
        PagedList<T> pagedList2 = c1aj0.LJI;
        if (pagedList2 == null) {
            return 0;
        }
        return pagedList2.size();
    }

    public void LLLLLIL(PagedList<T> pagedList) {
        this.a.LIZIZ(pagedList, null);
    }

    public C1AJ2(DiffUtil.ItemCallback<T> itemCallback) {
        InterfaceC2181461AIz<T> interfaceC2181461AIz = new InterfaceC2181461AIz<T>() { // from class: X.1AJ3
            @Override // X.InterfaceC2181461AIz
            public final void LIZ(PagedList<T> pagedList, PagedList<T> pagedList2) {
                this.LIZ.LLLLL(pagedList2);
                this.LIZ.LLLLJI();
            }
        };
        C1AJ0<T> c1aj0 = new C1AJ0<>(this, itemCallback);
        this.a = c1aj0;
        ((CopyOnWriteArrayList) c1aj0.LIZLLL).add(interfaceC2181461AIz);
    }

    public T getItem(int i) {
        C1AJ0<T> c1aj0 = this.a;
        PagedList<T> pagedList = c1aj0.LJFF;
        if (pagedList == null) {
            PagedList<T> pagedList2 = c1aj0.LJI;
            if (pagedList2 != null) {
                return pagedList2.get(i);
            }
            throw new IndexOutOfBoundsException("Item count is zero, getItem() call is invalid");
        }
        pagedList.LJIIL(i);
        return c1aj0.LJFF.get(i);
    }
}
