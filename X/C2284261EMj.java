package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* renamed from: X.1EMj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2284261EMj {
    public C1ENQ LIZ;
    public RecyclerView LIZIZ;
    public C2284431ENa LIZJ;
    public RecyclerView.LayoutManager LIZLLL;
    public int LJ = 2;
    public RecyclerView.ItemDecoration LJFF;
    public LifecycleOwner LJI;
    public boolean LJII;
    public C1ENZ LJIIIIZZ;
    public C0B8Y LJIIIZ;
    public String LJIIJ;

    public C2284261EMj() {
        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(2, 1);
        staggeredGridLayoutManager.setGapStrategy(0);
        this.LIZLLL = staggeredGridLayoutManager;
    }

    public final C1ENR LIZ() {
        RecyclerView recyclerView = this.LIZIZ;
        if (recyclerView != null) {
            recyclerView.setItemAnimator(null);
            C1ENQ c1enq = this.LIZ;
            if (c1enq != null) {
                C2284431ENa c2284431ENa = this.LIZJ;
                if (c2284431ENa != null) {
                    LifecycleOwner lifecycleOwner = this.LJI;
                    if (lifecycleOwner != null) {
                        C1ENR c1enr = new C1ENR(lifecycleOwner, c1enq, this.LIZIZ, c2284431ENa);
                        RecyclerView.LayoutManager layoutManager = this.LIZLLL;
                        c1enr.LIZLLL = layoutManager;
                        if (layoutManager instanceof StaggeredGridLayoutManager) {
                            ((StaggeredGridLayoutManager) layoutManager).setSpanCount(this.LJ);
                        }
                        c1enr.LJII = this.LJIIIIZZ;
                        c1enr.LJ = this.LJFF;
                        c1enr.LJI = this.LJII;
                        c1enr.LJIIIIZZ = this.LJIIIZ;
                        c1enr.LJIIIZ = this.LJIIJ;
                        return c1enr;
                    }
                    throw new IllegalStateException("lifecycleOwner must not be null");
                }
                throw new IllegalStateException("viewModel must not be null");
            }
            throw new IllegalStateException("adapter must not be null");
        }
        throw new IllegalStateException("recyclerView must not be null");
    }
}
