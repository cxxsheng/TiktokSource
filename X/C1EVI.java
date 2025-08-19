package X;

import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.hybrid.xelement.ecomdraglist.ECLynxDragListView;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EVI, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EVI extends ItemTouchHelper.Callback {
    public boolean LIZJ;
    public boolean LIZLLL;
    public C1EVJ LJ;
    public final /* synthetic */ ECLynxDragListView LJFF;

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final boolean isLongPressDragEnabled() {
        return false;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
    }

    public final void LIZ() {
        C1EVJ c1evj = this.LJ;
        if (c1evj != null) {
            RecyclerView.Adapter adapter = c1evj.LIZ.getAdapter();
            if (adapter != null) {
                adapter.notifyItemMoved(c1evj.LIZJ, c1evj.LJ);
            }
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ecom-draggable-list");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ECLynxDragListView，notifyItemMoved:fromPos:");
            sb.append(c1evj.LIZJ);
            sb.append(",toPos:");
            sb.append(c1evj.LJ);
            eCLoggerTag.i(StringBuilderCache.release(sb));
            super.onMoved(c1evj.LIZ, c1evj.LIZIZ, c1evj.LIZJ, c1evj.LIZLLL, c1evj.LJ, c1evj.LJFF, c1evj.LJI);
            this.LIZLLL = false;
        }
        this.LJ = null;
    }

    public C1EVI(ECLynxDragListView eCLynxDragListView) {
        this.LJFF = eCLynxDragListView;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        super.clearView(recyclerView, viewHolder);
        this.LJFF.sendDragStateChangeEvent("idle", viewHolder.getAdapterPosition());
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        int i = AnonymousClass1016.LIZ[this.LJFF.dragDirection.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return ItemTouchHelper.Callback.makeMovementFlags(15, 0);
            }
            return ItemTouchHelper.Callback.makeMovementFlags(3, 0);
        }
        return ItemTouchHelper.Callback.makeMovementFlags(12, 0);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i) {
        super.onSelectedChanged(viewHolder, i);
        int adapterPosition = 0;
        if (i != 0) {
            if (i == 2) {
                this.LIZJ = true;
                ECLynxDragListView eCLynxDragListView = this.LJFF;
                if (viewHolder != null) {
                    adapterPosition = viewHolder.getAdapterPosition();
                }
                eCLynxDragListView.sendDragStateChangeEvent("dragging", adapterPosition);
                return;
            }
            return;
        }
        if (!this.LIZJ) {
            return;
        }
        this.LIZJ = false;
        ECLynxDragListView eCLynxDragListView2 = this.LJFF;
        if (viewHolder != null) {
            adapterPosition = viewHolder.getAdapterPosition();
        }
        eCLynxDragListView2.sendDragStateChangeEvent("settling", adapterPosition);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(target, "target");
        if (this.LIZLLL) {
            ECLogService.INSTANCE.tag("ecom-draggable-list").i("ECLynxDragListView, moveProcessing, so return");
            return false;
        }
        if ((!this.LJFF.stoneIndexes.isEmpty()) && (this.LJFF.stoneIndexes.contains(Long.valueOf(viewHolder.getAdapterPosition())) || this.LJFF.stoneIndexes.contains(Long.valueOf(target.getAdapterPosition())))) {
            return false;
        }
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ecom-draggable-list");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECLynxDragListView, sendDragMoveEvent:fromPos:");
        sb.append(viewHolder.getAdapterPosition());
        sb.append(",toPos:");
        sb.append(target.getAdapterPosition());
        eCLoggerTag.i(StringBuilderCache.release(sb));
        this.LJFF.sendDragMoveEvent(viewHolder.getAdapterPosition(), target.getAdapterPosition());
        this.LIZLLL = true;
        return true;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final RecyclerView.ViewHolder chooseDropTarget(RecyclerView.ViewHolder selected, List<RecyclerView.ViewHolder> dropTargets, int i, int i2) {
        int left;
        int iAbs;
        int bottom;
        int iAbs2;
        int iAbs3;
        int iAbs4;
        Intrinsics.checkNotNullParameter(selected, "selected");
        Intrinsics.checkNotNullParameter(dropTargets, "dropTargets");
        int height = (int) (selected.itemView.getHeight() * 0.5f);
        int width = (int) (selected.itemView.getWidth() * 0.5f);
        int i3 = i - width;
        int width2 = i + selected.itemView.getWidth() + width;
        int i4 = i2 - height;
        int height2 = i2 + selected.itemView.getHeight() + height;
        int left2 = i - selected.itemView.getLeft();
        int top = i2 - selected.itemView.getTop();
        int size = dropTargets.size();
        RecyclerView.ViewHolder viewHolder = null;
        int i5 = -1;
        for (int i6 = 0; i6 < size; i6++) {
            RecyclerView.ViewHolder viewHolder2 = dropTargets.get(i6);
            if (left2 > 0) {
                int right = viewHolder2.itemView.getRight() - width2;
                if (right < 0 && viewHolder2.itemView.getRight() > selected.itemView.getRight() && (iAbs4 = Math.abs(right)) > i5) {
                    viewHolder = viewHolder2;
                    i5 = iAbs4;
                }
            } else if (left2 < 0 && (left = viewHolder2.itemView.getLeft() - i3) > 0 && viewHolder2.itemView.getLeft() < selected.itemView.getLeft() && (iAbs = Math.abs(left)) > i5) {
                viewHolder = viewHolder2;
                i5 = iAbs;
            }
            if (top < 0) {
                int top2 = viewHolder2.itemView.getTop() - i4;
                if (top2 > 0 && viewHolder2.itemView.getTop() < selected.itemView.getTop() && (iAbs3 = Math.abs(top2)) > i5) {
                    viewHolder = viewHolder2;
                    i5 = iAbs3;
                }
            } else if (top > 0 && (bottom = viewHolder2.itemView.getBottom() - height2) < 0 && viewHolder2.itemView.getBottom() > selected.itemView.getBottom() && (iAbs2 = Math.abs(bottom)) > i5) {
                viewHolder = viewHolder2;
                i5 = iAbs2;
            }
        }
        return viewHolder;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final int interpolateOutOfBoundsScroll(RecyclerView recyclerView, int i, int i2, int i3, long j) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        int i4 = this.LJFF.dragSlideSpeed;
        if (i4 > 0) {
            return i4 * Integer.signum(i2);
        }
        return super.interpolateOutOfBoundsScroll(recyclerView, i, i2, i3, j);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onMoved(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, int i, RecyclerView.ViewHolder target, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(target, "target");
        if (this.LIZLLL) {
            this.LJ = new C1EVJ(recyclerView, viewHolder, i, target, i2, i3, i4);
        }
    }
}
