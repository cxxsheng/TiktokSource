package X;

import androidx.collection.RenamedLongSparseArray;
import androidx.collection.RenamedSimpleArrayMap;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.1EJ1, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EJ1 {
    public final RenamedSimpleArrayMap<RecyclerView.ViewHolder, C1EJ2> LIZ = new RenamedSimpleArrayMap<>();
    public final RenamedLongSparseArray<RecyclerView.ViewHolder> LIZIZ = new RenamedLongSparseArray<>();

    public final void LIZJ(RecyclerView.ViewHolder viewHolder) {
        C1EJ2 c1ej2 = this.LIZ.get(viewHolder);
        if (c1ej2 == null) {
            return;
        }
        c1ej2.LIZ &= -2;
    }

    public final void LIZLLL(RecyclerView.ViewHolder viewHolder) {
        int size = this.LIZIZ.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if (viewHolder == this.LIZIZ.valueAt(size)) {
                this.LIZIZ.removeAt(size);
                break;
            }
        }
        C1EJ2 c1ej2Remove = this.LIZ.remove(viewHolder);
        if (c1ej2Remove != null) {
            c1ej2Remove.LIZ = 0;
            c1ej2Remove.LIZIZ = null;
            c1ej2Remove.LIZJ = null;
            C1EJ2.LIZLLL.release(c1ej2Remove);
        }
    }

    public final void LIZ(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo) {
        C1EJ2 c1ej2LIZ = this.LIZ.get(viewHolder);
        if (c1ej2LIZ == null) {
            c1ej2LIZ = C1EJ2.LIZ();
            this.LIZ.put(viewHolder, c1ej2LIZ);
        }
        c1ej2LIZ.LIZJ = itemHolderInfo;
        c1ej2LIZ.LIZ |= 8;
    }

    public final RecyclerView.ItemAnimator.ItemHolderInfo LIZIZ(int i, RecyclerView.ViewHolder viewHolder) {
        C1EJ2 c1ej2ValueAt;
        RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo;
        int iIndexOfKey = this.LIZ.indexOfKey(viewHolder);
        if (iIndexOfKey >= 0 && (c1ej2ValueAt = this.LIZ.valueAt(iIndexOfKey)) != null) {
            int i2 = c1ej2ValueAt.LIZ;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                c1ej2ValueAt.LIZ = i3;
                if (i == 4) {
                    itemHolderInfo = c1ej2ValueAt.LIZIZ;
                } else if (i == 8) {
                    itemHolderInfo = c1ej2ValueAt.LIZJ;
                } else {
                    throw new IllegalArgumentException("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    this.LIZ.removeAt(iIndexOfKey);
                    c1ej2ValueAt.LIZ = 0;
                    c1ej2ValueAt.LIZIZ = null;
                    c1ej2ValueAt.LIZJ = null;
                    C1EJ2.LIZLLL.release(c1ej2ValueAt);
                }
                return itemHolderInfo;
            }
        }
        return null;
    }
}
