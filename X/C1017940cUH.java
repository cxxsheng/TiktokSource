package X;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cUH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1017940cUH extends RecyclerView.OnFlingListener {
    public final RecyclerView LIZ;
    public final InterfaceC1017950cUI LIZIZ;
    public final boolean LIZJ;
    public int[] LIZLLL;
    public int[] LJ;
    public int LJFF;
    public int LJI;

    public C1017940cUH(RecyclerView recyclerView, InterfaceC1017950cUI onHasMoreListener) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(onHasMoreListener, "onHasMoreListener");
        this.LIZ = recyclerView;
        this.LIZIZ = onHasMoreListener;
        this.LIZJ = true;
        this.LJFF = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnFlingListener
    public final boolean onFling(int i, int i2) {
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        View viewFindViewByPosition;
        int height;
        if (!this.LIZJ) {
            return false;
        }
        RecyclerView.LayoutManager layoutManager = this.LIZ.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            iFindFirstVisibleItemPosition = gridLayoutManager.findFirstVisibleItemPosition();
            iFindLastVisibleItemPosition = gridLayoutManager.findLastVisibleItemPosition();
            if (this.LJFF == -1) {
                this.LJFF = gridLayoutManager.getSpanCount();
            }
        } else if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            if (this.LJFF == -1) {
                this.LJFF = staggeredGridLayoutManager.getSpanCount();
            }
            if (this.LIZLLL == null) {
                this.LIZLLL = new int[staggeredGridLayoutManager.getSpanCount()];
            }
            if (this.LJ == null) {
                this.LJ = new int[staggeredGridLayoutManager.getSpanCount()];
            }
            staggeredGridLayoutManager.findFirstVisibleItemPositions(this.LIZLLL);
            staggeredGridLayoutManager.findLastVisibleItemPositions(this.LJ);
            int[] iArr = this.LIZLLL;
            Intrinsics.checkNotNull(iArr);
            iFindFirstVisibleItemPosition = iArr[0];
            int[] iArr2 = this.LJ;
            Intrinsics.checkNotNull(iArr2);
            Intrinsics.checkNotNull(this.LJ);
            iFindLastVisibleItemPosition = iArr2[r0.length - 1];
        } else {
            throw new RuntimeException("Unsupported LayoutManager used. Valid ones are LinearLayoutManager, GridLayoutManager and StaggeredGridLayoutManager");
        }
        int childCount = layoutManager.getChildCount();
        int itemCount = layoutManager.getItemCount();
        if (childCount <= 0 || (viewFindViewByPosition = layoutManager.findViewByPosition(iFindFirstVisibleItemPosition)) == null || (height = viewFindViewByPosition.getHeight()) == 0) {
            return false;
        }
        int i3 = this.LJFF;
        if (i3 == -1) {
            int i4 = this.LJI;
            if (i4 <= 0 || i4 > itemCount) {
                this.LJI = 2;
            }
            if ((i2 / height) + iFindLastVisibleItemPosition >= itemCount - this.LJI) {
                if (this.LIZIZ.hasMore()) {
                    this.LIZIZ.preload();
                } else {
                    this.LIZIZ.handleHasMore(false);
                    return false;
                }
            }
        } else if ((i2 / height) + (iFindLastVisibleItemPosition / i3) + 3 >= itemCount / i3) {
            if (this.LIZIZ.hasMore()) {
                this.LIZIZ.preload();
                return false;
            }
            this.LIZIZ.handleHasMore(false);
            return false;
        }
        return false;
    }
}
