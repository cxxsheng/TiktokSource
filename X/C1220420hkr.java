package X;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0hkr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1220420hkr extends RecyclerView.ItemDecoration {
    public RecyclerView a;
    public RecyclerView.ItemDecoration b;

    public final void LJ() {
        RecyclerView recyclerView = this.a;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("host");
            recyclerView = null;
        }
        if (!recyclerView.isComputingLayout()) {
            RecyclerView recyclerView3 = this.a;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("host");
                recyclerView3 = null;
            }
            if (recyclerView3.getScrollState() == 0) {
                RecyclerView recyclerView4 = this.a;
                if (recyclerView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("host");
                } else {
                    recyclerView2 = recyclerView4;
                }
                recyclerView2.invalidateItemDecorations();
                return;
            }
        }
        RecyclerView recyclerView5 = this.a;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("host");
        } else {
            recyclerView2 = recyclerView5;
        }
        TimonTransmit.android_view_View_post(recyclerView2, new Runnable() { // from class: X.0hks
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJ();
            }
        });
    }

    public final void LIZLLL(RecyclerView view, RecyclerView.ItemDecoration target) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(target, "target");
        this.b = target;
        if (this.a == null) {
            this.a = view;
            view.addItemDecoration(this);
        }
        LJ();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas c, RecyclerView parent) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        RecyclerView.ItemDecoration itemDecoration = this.b;
        if (itemDecoration != null) {
            itemDecoration.onDraw(c, parent);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDrawOver(Canvas c, RecyclerView parent) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        RecyclerView.ItemDecoration itemDecoration = this.b;
        if (itemDecoration != null) {
            itemDecoration.onDrawOver(c, parent);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, int i, RecyclerView parent) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(parent, "parent");
        RecyclerView.ItemDecoration itemDecoration = this.b;
        if (itemDecoration != null) {
            itemDecoration.getItemOffsets(outRect, i, parent);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        RecyclerView.ItemDecoration itemDecoration = this.b;
        if (itemDecoration != null) {
            itemDecoration.onDraw(c, parent, state);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDrawOver(Canvas c, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        RecyclerView.ItemDecoration itemDecoration = this.b;
        if (itemDecoration != null) {
            itemDecoration.onDrawOver(c, parent, state);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        RecyclerView.ItemDecoration itemDecoration = this.b;
        if (itemDecoration != null) {
            itemDecoration.getItemOffsets(outRect, view, parent, state);
        }
    }
}
