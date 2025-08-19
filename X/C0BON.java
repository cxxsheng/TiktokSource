package X;

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.model.SelectSource;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BON, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BON extends ItemTouchHelper.Callback {
    public final C0BD5 LIZJ;
    public boolean LIZLLL;

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
    }

    public C0BON(C0BD5 adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.LIZJ = adapter;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        return ItemTouchHelper.Callback.makeMovementFlags(15, 0);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i) {
        if (i != 0 && viewHolder != null) {
            C0BD5 c0bd5 = this.LIZJ;
            c0bd5.getClass();
            int adapterPosition = viewHolder.getAdapterPosition();
            C290550BKg c290550BKg = c0bd5.a;
            SelectSource selectSource = SelectSource.VideoMixedSource;
            c290550BKg.getClass();
            Intrinsics.checkNotNullParameter(selectSource, "selectSource");
            if (adapterPosition >= 0 && adapterPosition < c290550BKg.LIZIZ.size()) {
                Iterator<InterfaceC290560BKh> it = c290550BKg.LIZJ.iterator();
                while (it.hasNext()) {
                    it.next().LJ(selectSource);
                }
            }
        }
        super.onSelectedChanged(viewHolder, i);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        C0BD5 c0bd5 = this.LIZJ;
        c0bd5.getClass();
        int adapterPosition = viewHolder.getAdapterPosition();
        C290550BKg c290550BKg = c0bd5.a;
        SelectSource selectSource = SelectSource.VideoMixedSource;
        c290550BKg.getClass();
        Intrinsics.checkNotNullParameter(selectSource, "selectSource");
        if (adapterPosition >= 0 && adapterPosition < c290550BKg.LIZIZ.size()) {
            Iterator<InterfaceC290560BKh> it = c290550BKg.LIZJ.iterator();
            while (it.hasNext()) {
                it.next().LIZJ(selectSource);
            }
        }
        super.clearView(recyclerView, viewHolder);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(target, "target");
        C0BD5 c0bd5 = this.LIZJ;
        c0bd5.getClass();
        int adapterPosition = viewHolder.getAdapterPosition();
        int adapterPosition2 = target.getAdapterPosition();
        ArrayList<C0BOG> arrayList = c0bd5.a.LIZIZ;
        if (adapterPosition >= 0 && adapterPosition < arrayList.size() && adapterPosition2 >= 0 && adapterPosition2 < arrayList.size()) {
            C290550BKg c290550BKg = c0bd5.a;
            SelectSource selectSource = SelectSource.VideoMixedSource;
            c290550BKg.getClass();
            Intrinsics.checkNotNullParameter(selectSource, "selectSource");
            if (adapterPosition < c290550BKg.LIZIZ.size() && adapterPosition2 < c290550BKg.LIZIZ.size()) {
                C0BOG c0bogRemove = c290550BKg.LIZIZ.remove(adapterPosition);
                Intrinsics.checkNotNullExpressionValue(c0bogRemove, "removeAt(...)");
                c290550BKg.LIZIZ.add(adapterPosition2, c0bogRemove);
                Iterator<C0BOG> it = c290550BKg.LIZIZ.iterator();
                int i = 0;
                while (it.hasNext()) {
                    C0BOG next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    next.LJIIL = i2;
                    i = i2;
                }
                Iterator<InterfaceC290560BKh> it2 = c290550BKg.LIZJ.iterator();
                while (it2.hasNext()) {
                    it2.next().LIZIZ(adapterPosition, adapterPosition2, selectSource);
                }
                return true;
            }
            return true;
        }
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
            if (this.LIZLLL) {
                this.LIZLLL = false;
            }
        } else {
            super.onChildDraw(c, recyclerView, viewHolder, f, bottom, i, z);
            this.LIZLLL = true;
        }
    }
}
