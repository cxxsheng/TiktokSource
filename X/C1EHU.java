package X;

import androidx.recyclerview.widget.RecyclerView;
import java.util.LinkedList;

/* renamed from: X.1EHU, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EHU extends RecyclerView.RecycledViewPool {
    public static final C1EHU LIZ = new C1EHU();
    public static final int LIZIZ = 20;
    public static final int LIZJ = 10;
    public static final LinkedList<Integer> LIZLLL = new LinkedList<>();
    public static int LJ;

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final void clear() {
        super.clear();
        LIZLLL.clear();
        LJ = 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final RecyclerView.ViewHolder getRecycledView(int i) {
        RecyclerView.ViewHolder recycledView = super.getRecycledView(i);
        if (recycledView != null) {
            LJ--;
            LinkedList<Integer> linkedList = LIZLLL;
            linkedList.remove(Integer.valueOf(linkedList.indexOf(Integer.valueOf(i))));
            if (getRecycledViewCount(i) > 0) {
                linkedList.addFirst(Integer.valueOf(i));
            }
        }
        return recycledView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final void putRecycledView(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder == null) {
            super.putRecycledView(viewHolder);
            return;
        }
        int itemViewType = viewHolder.getItemViewType();
        if (getRecycledViewCount(itemViewType) < LIZJ) {
            LinkedList<Integer> linkedList = LIZLLL;
            if (linkedList.contains(Integer.valueOf(itemViewType))) {
                linkedList.remove(Integer.valueOf(linkedList.indexOf(Integer.valueOf(itemViewType))));
                linkedList.addFirst(Integer.valueOf(itemViewType));
            } else {
                linkedList.addFirst(Integer.valueOf(itemViewType));
            }
            super.putRecycledView(viewHolder);
            LJ++;
            int i = LIZIZ;
            while (LJ > i) {
                LinkedList<Integer> linkedList2 = LIZLLL;
                Integer numPeekLast = linkedList2.peekLast();
                if (numPeekLast == null) {
                    LJ = 0;
                    return;
                }
                RecyclerView.ViewHolder recycledView = super.getRecycledView(numPeekLast.intValue());
                linkedList2.pollLast();
                if (recycledView != null) {
                    if (getRecycledViewCount(numPeekLast.intValue()) > 0) {
                        linkedList2.addLast(numPeekLast);
                    }
                    LJ--;
                }
            }
        }
    }
}
