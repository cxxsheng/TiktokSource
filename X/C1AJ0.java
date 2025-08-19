package X;

import Y.ARunnableS95S0300000_46;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.paging.PagedList;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* renamed from: X.1AJ0, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AJ0<T> {
    public final ListUpdateCallback LIZ;
    public final AsyncDifferConfig<T> LIZIZ;
    public boolean LJ;
    public PagedList<T> LJFF;
    public PagedList<T> LJI;
    public int LJII;
    public final Executor LIZJ = ArchTaskExecutor.getMainThreadExecutor();
    public final List<InterfaceC2181461AIz<T>> LIZLLL = new CopyOnWriteArrayList();
    public final C1AJ1 LJIIIIZZ = new C1AJX() { // from class: X.1AJ1
        @Override // X.C1AJX
        public final void LIZIZ(int i, int i2) {
            this.LIZ.LIZ.onInserted(i, i2);
        }

        @Override // X.C1AJX
        public final void LIZ(int i, int i2) {
            this.LIZ.LIZ.onChanged(i, i2, null);
        }
    };

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1AJ1] */
    public C1AJ0(C1AG8 c1ag8, AsyncDifferConfig asyncDifferConfig) {
        this.LIZ = c1ag8;
        this.LIZIZ = asyncDifferConfig;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1AJ1] */
    public C1AJ0(RecyclerView.Adapter adapter, DiffUtil.ItemCallback<T> itemCallback) {
        this.LIZ = new AdapterListUpdateCallback(adapter);
        this.LIZIZ = new AsyncDifferConfig.Builder(itemCallback).build();
    }

    public final void LIZIZ(PagedList pagedList, ARunnableS95S0300000_46 aRunnableS95S0300000_46) {
        PagedList<T> pagedList2;
        int size;
        if (pagedList != null) {
            if (this.LJFF == null && this.LJI == null) {
                this.LJ = pagedList.LJIIIZ();
            } else if (pagedList.LJIIIZ() != this.LJ) {
                throw new IllegalArgumentException("AsyncPagedListDiffer cannot handle both contiguous and non-contiguous lists.");
            }
        }
        int i = this.LJII + 1;
        this.LJII = i;
        PagedList<T> pagedList3 = this.LJFF;
        if (pagedList == pagedList3) {
            if (aRunnableS95S0300000_46 != null) {
                aRunnableS95S0300000_46.run();
                return;
            }
            return;
        }
        PagedList<T> pagedList4 = this.LJI;
        if (pagedList4 != null) {
            pagedList2 = pagedList4;
        } else {
            pagedList2 = pagedList3;
        }
        if (pagedList == null) {
            if (pagedList3 != null) {
                size = pagedList3.size();
            } else if (pagedList4 == null) {
                size = 0;
            } else {
                size = pagedList4.size();
            }
            PagedList<T> pagedList5 = this.LJFF;
            if (pagedList5 != null) {
                pagedList5.LJIJ(this.LJIIIIZZ);
                this.LJFF = null;
            } else if (this.LJI != null) {
                this.LJI = null;
            }
            this.LIZ.onRemoved(0, size);
            LIZ(pagedList2, null, aRunnableS95S0300000_46);
            return;
        }
        if (pagedList3 == null) {
            if (pagedList4 == null) {
                this.LJFF = pagedList;
                pagedList.LIZ(null, this.LJIIIIZZ);
                this.LIZ.onInserted(0, pagedList.size());
                LIZ(null, pagedList, aRunnableS95S0300000_46);
                return;
            }
        } else {
            pagedList3.LJIJ(this.LJIIIIZZ);
            this.LJI = this.LJFF.LJIJI();
            this.LJFF = null;
        }
        PagedList<T> pagedList6 = this.LJI;
        if (pagedList6 != null && this.LJFF == null) {
            this.LIZIZ.getBackgroundThreadExecutor().execute(new C1AJ6(this, pagedList6, pagedList.LJIJI(), i, pagedList, aRunnableS95S0300000_46));
            return;
        }
        throw new IllegalStateException("must be in snapshot state to diff");
    }

    public final void LIZ(PagedList<T> pagedList, PagedList<T> pagedList2, Runnable runnable) {
        Iterator it = ((CopyOnWriteArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            ((InterfaceC2181461AIz) it.next()).LIZ(pagedList, pagedList2);
        }
        if (runnable != null) {
            runnable.run();
        }
    }
}
