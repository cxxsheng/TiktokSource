package X;

import androidx.paging.PagedList;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AG3, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1AG3 implements C1AG6 {
    public C1AG1<?> LIZ;
    public boolean LIZIZ = true;
    public C1AJX LIZJ;

    public final C1AG1<?> LJIIJ() {
        C1AG1<?> c1ag1 = this.LIZ;
        if (c1ag1 != null) {
            return c1ag1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("manager");
        return null;
    }

    public final boolean LJIIIZ() {
        if (LJIIJ().LJFF != null || LJIIJ().LIZLLL != null) {
            return true;
        }
        return false;
    }

    @Override // X.C1AG6
    public final void LJI(C1AG2 adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        if (!this.LIZIZ) {
            adapter.notifyItemRangeChanged(0, 1, null);
        }
    }

    @Override // X.C1AG6
    public final void LJII(C1AG2 adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        if (this.LIZIZ) {
            adapter.notifyItemRangeChanged(0, 1, null);
        }
    }

    @Override // X.C1AG6
    public final int LIZIZ(int i) {
        if (this.LIZIZ) {
            if (LJIIJ().LJ != null) {
                return i + 1;
            }
            return i;
        }
        if (LJIIIZ()) {
            return i + 1;
        }
        return i;
    }

    @Override // X.C1AG6
    public final int LIZJ(int i) {
        if (this.LIZIZ) {
            if (LJIIJ().LJ != null) {
                return i - 1;
            }
            return i;
        }
        if (LJIIIZ()) {
            return i - 1;
        }
        return i;
    }

    @Override // X.C1AG6
    public final void LJ(C1AG1<?> manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.LIZ = manager;
        if (manager.LJFF != null && manager.LIZLLL != null) {
            throw new IllegalStateException("header provider and prepend provider are incompatible");
        }
    }

    @Override // X.C1AG6
    public final int LIZLLL(List<?> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        int size = items.size();
        if (this.LIZIZ) {
            if (LJIIJ().LJ != null) {
                return size + 1;
            }
            return size;
        }
        if (LJIIIZ()) {
            size++;
        }
        if (LJIIJ().LJI != null) {
            return size + 1;
        }
        return size;
    }

    @Override // X.C1AG6
    public final void LJIIIIZZ(int i, C1AG2 adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        if (!this.LIZIZ) {
            adapter.notifyItemRangeChanged(i - 1, 1, null);
        }
    }

    @Override // X.C1AG6
    public Integer LIZ(int i, List items) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (this.LIZIZ) {
            if (i != 0 || LJIIJ().LJ == null) {
                return null;
            }
            return -2;
        }
        if (i == 0) {
            if (LJIIJ().LJFF != null) {
                return -3;
            }
            if (LJIIJ().LIZLLL != null) {
                return -1;
            }
        }
        if (LJIIJ().LJI == null || i != LIZLLL(items) - 1) {
            return null;
        }
        return -4;
    }

    @Override // X.C1AG6
    public final void LJFF(final PagedList<?> pagedList, final RecyclerView.Adapter<?> adapter) {
        boolean z;
        int i;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        if (pagedList != null && !pagedList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (this.LIZIZ == z) {
            if (pagedList != null && pagedList.isEmpty()) {
                C1AJX c1ajx = new C1AJX() { // from class: X.1AG7
                    public final void LIZJ() {
                        if (this.LIZ.LIZJ != null && (!pagedList.isEmpty())) {
                            this.LIZ.LJFF(pagedList, adapter);
                            PagedList<?> pagedList2 = pagedList;
                            C1AJX c1ajx2 = this.LIZ.LIZJ;
                            Intrinsics.checkNotNull(c1ajx2);
                            pagedList2.LJIJ(c1ajx2);
                            this.LIZ.LIZJ = null;
                        }
                    }

                    @Override // X.C1AJX
                    public final void LIZ(int i2, int i3) {
                        LIZJ();
                    }

                    @Override // X.C1AJX
                    public final void LIZIZ(int i2, int i3) {
                        LIZJ();
                    }
                };
                this.LIZJ = c1ajx;
                Intrinsics.checkNotNull(c1ajx);
                pagedList.LIZ(null, c1ajx);
                return;
            }
            return;
        }
        this.LIZIZ = z;
        if (z) {
            if (LJIIJ().LJI != null && LJIIIZ()) {
                adapter.notifyItemRangeRemoved(0, 2);
            } else if (LJIIJ().LJI != null || LJIIIZ()) {
                adapter.notifyItemRangeRemoved(0, 1);
            }
            if (LJIIJ().LJ != null) {
                adapter.notifyItemRangeInserted(0, 1);
                return;
            }
            return;
        }
        if (LJIIJ().LJ != null) {
            adapter.notifyItemRangeRemoved(0, 1);
        }
        if (LJIIIZ()) {
            adapter.notifyItemRangeInserted(0, 1);
            i = 1;
        } else {
            i = 0;
        }
        if (LJIIJ().LJI == null) {
            return;
        }
        Intrinsics.checkNotNull(pagedList);
        adapter.notifyItemRangeInserted(i + pagedList.size(), 1);
    }
}
