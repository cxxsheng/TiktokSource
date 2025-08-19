package X;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qb9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C677560Qb9 extends ItemTouchHelper.Callback {
    public final InterfaceC677580QbB LIZJ;
    public boolean LIZLLL;
    public boolean LJ;

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onSwiped(RecyclerView.ViewHolder p0, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
    }

    public C677560Qb9(C2181861AKn adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.LIZJ = adapter;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.LIZJ.LLLIIIIL(viewHolder, this.LIZLLL);
        super.clearView(recyclerView, viewHolder);
        this.LIZLLL = false;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public int getMovementFlags(RecyclerView p0, RecyclerView.ViewHolder p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        return ItemTouchHelper.Callback.makeMovementFlags(15, 0);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i) {
        if (i != 0 && viewHolder != null) {
            C2182331AMi.LIZLLL(100, C0QWZ.LIZ());
            this.LIZJ.LLIIIJ(viewHolder);
        }
        super.onSelectedChanged(viewHolder, i);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public boolean onMove(RecyclerView p0, RecyclerView.ViewHolder p1, RecyclerView.ViewHolder p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        C2182331AMi.LIZLLL(50, C0QWZ.LIZ());
        this.LIZJ.LJJLIIIJJI(p1, p2);
        this.LIZLLL = true;
        return true;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onChildDraw(Canvas c, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
        float bottom = f2;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        View itemView = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        double height = (itemView.getHeight() * 0.25d) / 2;
        double top = (viewHolder.itemView.getTop() - height) + bottom;
        double height2 = (viewHolder.itemView.getHeight() * 1.25f) + top;
        if (top < 0.0d) {
            bottom = -((float) (viewHolder.itemView.getTop() - height));
        } else if (height2 > recyclerView.getHeight()) {
            bottom = (float) (recyclerView.getBottom() - (itemView.getBottom() + height));
        }
        if (i == 2 && !z) {
            if (this.LJ) {
                this.LJ = false;
                this.LIZJ.LLI(viewHolder).translationX(0.0f).translationY(0.0f).setDuration(getAnimationDuration(recyclerView, 8, f, bottom)).start();
                return;
            }
            return;
        }
        super.onChildDraw(c, recyclerView, viewHolder, f, bottom, i, z);
        this.LJ = true;
    }
}
