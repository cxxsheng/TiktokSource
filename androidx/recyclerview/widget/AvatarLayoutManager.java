package androidx.recyclerview.widget;

import X.C2184361AUd;
import android.util.Pair;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes42.dex */
public abstract class AvatarLayoutManager extends RecyclerView.LayoutManager {
    public C2184361AUd a;

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void setRecyclerView(RecyclerView recyclerView) {
        if (recyclerView instanceof C2184361AUd) {
            super.setRecyclerView(recyclerView);
            this.a = (C2184361AUd) recyclerView;
            return;
        }
        throw new IllegalArgumentException("AvatarLayoutManager only support AvatarRecyclerView");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            throw new IllegalAccessError("scrollHorizontallyBy not support please use scrollHorAndVerBy");
        } catch (NullPointerException unused) {
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        try {
            throw new IllegalAccessError("scrollVerticallyBy not support please use scrollHorAndVerBy");
        } catch (NullPointerException unused) {
            return 0;
        }
    }

    public Pair LJIILLIIL(RecyclerView.Recycler recycler, RecyclerView.State state, int i, int i2) {
        return new Pair(0, 0);
    }
}
