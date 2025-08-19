package X;

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QWX, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QWX extends ItemTouchHelper.Callback {
    public final VideoImageMixedBaseAdapter LIZJ;
    public boolean LIZLLL;

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onSwiped(RecyclerView.ViewHolder p0, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
    }

    public C0QWX(VideoImageMixedBaseAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.LIZJ = adapter;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final int getMovementFlags(RecyclerView p0, RecyclerView.ViewHolder p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        return ItemTouchHelper.Callback.makeMovementFlags(15, 0);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        C0QO0 c0qo0;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        VideoImageMixedBaseAdapter videoImageMixedBaseAdapter = this.LIZJ;
        videoImageMixedBaseAdapter.getClass();
        if (videoImageMixedBaseAdapter.a != -1) {
            VideoImageMixedBaseAdapter.VideoImageMixedBaseViewHolder videoImageMixedBaseViewHolder = (VideoImageMixedBaseAdapter.VideoImageMixedBaseViewHolder) viewHolder;
            RelativeLayout relativeLayout = videoImageMixedBaseViewHolder.i;
            if (relativeLayout != null) {
                relativeLayout.setScaleY(1.0f);
                videoImageMixedBaseViewHolder.i.setScaleX(1.0f);
            }
            int adapterPosition = viewHolder.getAdapterPosition();
            if (adapterPosition != videoImageMixedBaseAdapter.a && (c0qo0 = videoImageMixedBaseAdapter.c) != null) {
                Intrinsics.checkNotNull(c0qo0);
                c0qo0.LIZ(videoImageMixedBaseAdapter.a, adapterPosition);
            }
            videoImageMixedBaseAdapter.a = -1;
        }
        super.clearView(recyclerView, viewHolder);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i) {
        if (i != 0 && viewHolder != null) {
            C2182331AMi.LIZLLL(100, C0QWZ.LIZ());
            VideoImageMixedBaseAdapter videoImageMixedBaseAdapter = this.LIZJ;
            videoImageMixedBaseAdapter.getClass();
            VideoImageMixedBaseAdapter.VideoImageMixedBaseViewHolder videoImageMixedBaseViewHolder = (VideoImageMixedBaseAdapter.VideoImageMixedBaseViewHolder) viewHolder;
            RelativeLayout relativeLayout = videoImageMixedBaseViewHolder.i;
            if (relativeLayout != null) {
                relativeLayout.setScaleX(1.0f);
                videoImageMixedBaseViewHolder.i.setScaleY(1.0f);
            }
            videoImageMixedBaseAdapter.a = viewHolder.getAdapterPosition();
        }
        super.onSelectedChanged(viewHolder, i);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final boolean onMove(RecyclerView p0, RecyclerView.ViewHolder p1, RecyclerView.ViewHolder p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        C2182331AMi.LIZLLL(50, C0QWZ.LIZ());
        this.LIZJ.LJJLIIIJJI(p1, p2);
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
                this.LIZJ.getClass();
                ViewPropertyAnimator viewPropertyAnimatorScaleY = viewHolder.itemView.animate().scaleX(1.0f).scaleY(1.0f);
                Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorScaleY, "scaleY(...)");
                viewPropertyAnimatorScaleY.translationX(0.0f).translationY(0.0f).setDuration(getAnimationDuration(recyclerView, 8, f, bottom)).start();
                return;
            }
            return;
        }
        super.onChildDraw(c, recyclerView, viewHolder, f, bottom, i, z);
        this.LIZLLL = true;
    }
}
