package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* renamed from: X.0DwX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C359580DwX extends RecyclerView.ItemDecoration {
    public int a;
    public int b;

    public C359580DwX(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        if (this.a == 0 && this.b == 0) {
            super.getItemOffsets(rect, view, recyclerView, state);
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        ViewGroup.LayoutParams layoutParams = null;
        if (layoutManager instanceof GridLayoutManager) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 instanceof GridLayoutManager.LayoutParams) {
                layoutParams = layoutParams2;
            }
            GridLayoutManager.LayoutParams layoutParams3 = (GridLayoutManager.LayoutParams) layoutParams;
            if (layoutParams3 != null) {
                GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                LIZLLL(gridLayoutManager.getOrientation(), layoutParams3.getSpanIndex(), gridLayoutManager.getSpanCount(), recyclerView.getChildLayoutPosition(view), rect);
                return;
            }
            rect.set(0, 0, 0, 0);
            return;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            if (((LinearLayoutManager) layoutManager).getOrientation() == 0) {
                if (this.a <= 0) {
                    return;
                }
                if (recyclerView.getChildLayoutPosition(view) > 0) {
                    rect.set(this.a, 0, 0, 0);
                    return;
                } else {
                    rect.set(0, 0, 0, 0);
                    return;
                }
            }
            if (this.b <= 0) {
                return;
            }
            if (recyclerView.getChildLayoutPosition(view) > 0) {
                rect.set(0, this.b, 0, 0);
                return;
            } else {
                rect.set(0, 0, 0, 0);
                return;
            }
        }
        if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
            return;
        }
        ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
        if (layoutParams4 instanceof StaggeredGridLayoutManager.LayoutParams) {
            layoutParams = layoutParams4;
        }
        StaggeredGridLayoutManager.LayoutParams layoutParams5 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
        if (layoutParams5 != null) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            LIZLLL(staggeredGridLayoutManager.getOrientation(), layoutParams5.getSpanIndex(), staggeredGridLayoutManager.getSpanCount(), recyclerView.getChildLayoutPosition(view), rect);
            return;
        }
        rect.set(0, 0, 0, 0);
    }

    public final void LIZLLL(int i, int i2, int i3, int i4, Rect rect) {
        int i5;
        int i6;
        int i7;
        int i8;
        if (i == 0) {
            int i9 = this.b / 2;
            if (i4 < i3) {
                i7 = 0;
            } else {
                i7 = this.a;
            }
            if (i2 == 0) {
                i8 = 0;
            } else {
                i8 = i9;
            }
            if (i2 == i3 - 1) {
                i9 = 0;
            }
            rect.set(i7, i8, 0, i9);
            return;
        }
        int i10 = this.a / 2;
        if (i2 == 0) {
            i5 = 0;
        } else {
            i5 = i10;
        }
        if (i4 < i3) {
            i6 = 0;
        } else {
            i6 = this.b;
        }
        if (i2 == i3 - 1) {
            i10 = 0;
        }
        rect.set(i5, i6, i10, 0);
    }
}
