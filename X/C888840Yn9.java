package X;

import android.util.SparseArray;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yn9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C888840Yn9 extends RecyclerView.RecycledViewPool {
    public final SparseArray<C888850YnA> LIZ = new SparseArray<>();

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final synchronized void clear() {
        super.clear();
        int size = this.LIZ.size();
        for (int i = 0; i < size; i++) {
            Iterator<RecyclerView.ViewHolder> it = this.LIZ.valueAt(i).LIZIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                RecyclerView.ViewHolder next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                LJIIIIZZ(next);
                it.remove();
            }
        }
    }

    public final C888850YnA LJII(int i) {
        C888850YnA c888850YnA = this.LIZ.get(i);
        if (c888850YnA == null) {
            C888850YnA c888850YnA2 = new C888850YnA(null);
            this.LIZ.put(i, c888850YnA2);
            return c888850YnA2;
        }
        return c888850YnA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LJIIIIZZ(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (C885150YhC.LIZ && (viewHolder instanceof InterfaceC888830Yn8)) {
            ((InterfaceC888830Yn8) viewHolder).P1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final synchronized RecyclerView.ViewHolder getRecycledView(int i) {
        C888850YnA c888850YnA = this.LIZ.get(i);
        if (c888850YnA != null && (!c888850YnA.LIZIZ.isEmpty())) {
            c888850YnA.LIZIZ.remove(r1.size() - 1);
            return super.getRecycledView(i);
        }
        return super.getRecycledView(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final synchronized void putRecycledView(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder == null) {
            return;
        }
        super.putRecycledView(viewHolder);
        int itemViewType = viewHolder.getItemViewType();
        ArrayList<RecyclerView.ViewHolder> arrayList = LJII(itemViewType).LIZIZ;
        if (this.LIZ.get(itemViewType).LIZ <= arrayList.size()) {
            LJIIIIZZ(viewHolder);
        } else {
            arrayList.add(viewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final synchronized void setMaxRecycledViews(int i, int i2) {
        super.setMaxRecycledViews(i, i2);
        C888850YnA c888850YnALJII = LJII(i);
        c888850YnALJII.LIZ = i2;
        ArrayList<RecyclerView.ViewHolder> arrayList = c888850YnALJII.LIZIZ;
        while (arrayList.size() > i2) {
            arrayList.remove(arrayList.size() - 1);
        }
    }
}
