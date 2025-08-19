package X;

import android.util.SparseArray;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;

/* renamed from: X.0hkX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1220220hkX extends RecyclerView.RecycledViewPool {
    public final SparseArray<C1220200hkV> LIZ = new SparseArray<>();

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final synchronized void clear() {
        super.clear();
        int size = this.LIZ.size();
        for (int i = 0; i < size; i++) {
            this.LIZ.valueAt(i).LIZIZ.clear();
        }
    }

    public final C1220200hkV LJII(int i) {
        C1220200hkV c1220200hkV = this.LIZ.get(i);
        if (c1220200hkV == null) {
            C1220200hkV c1220200hkV2 = new C1220200hkV(null);
            this.LIZ.put(i, c1220200hkV2);
            return c1220200hkV2;
        }
        return c1220200hkV;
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
            return;
        }
        arrayList.add(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final synchronized RecyclerView.ViewHolder getRecycledView(int i) {
        int size;
        ArrayList<RecyclerView.ViewHolder> arrayList;
        C1220200hkV c1220200hkV = this.LIZ.get(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRecycledView: ");
        sb.append(i);
        sb.append(", scrapData: ");
        if (c1220200hkV == null || (arrayList = c1220200hkV.LIZIZ) == null) {
            size = 0;
        } else {
            size = arrayList.size();
        }
        sb.append(size);
        StringBuilderCache.release(sb);
        if (c1220200hkV != null && (!c1220200hkV.LIZIZ.isEmpty())) {
            c1220200hkV.LIZIZ.remove(r1.size() - 1);
            return super.getRecycledView(i);
        }
        return super.getRecycledView(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final synchronized void setMaxRecycledViews(int i, int i2) {
        super.setMaxRecycledViews(i, i2);
        C1220200hkV c1220200hkVLJII = LJII(i);
        c1220200hkVLJII.LIZ = i2;
        ArrayList<RecyclerView.ViewHolder> arrayList = c1220200hkVLJII.LIZIZ;
        while (arrayList.size() > i2) {
            arrayList.remove(arrayList.size() - 1);
        }
    }
}
