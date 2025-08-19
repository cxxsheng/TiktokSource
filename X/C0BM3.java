package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BM3, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BM3 extends RecyclerView.ItemDecoration {
    public final int a;
    public final int b;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0BM3() {
        int i = 0;
        this(i, i, 3);
    }

    public C0BM3(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public /* synthetic */ C0BM3(int i, int i2, int i3) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        LinearLayoutManager linearLayoutManager;
        boolean z;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        RecyclerView.Adapter adapter = parent.getAdapter();
        if (adapter != null) {
            RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                linearLayoutManager = (LinearLayoutManager) layoutManager;
            } else {
                linearLayoutManager = null;
            }
            if (linearLayoutManager != null && linearLayoutManager.getOrientation() == 0) {
                z = true;
            } else {
                z = false;
            }
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            if (z) {
                if (childAdapterPosition == 0) {
                    outRect.set(this.a, 0, 0, 0);
                    return;
                } else if (childAdapterPosition == adapter.getItemCount() - 1) {
                    outRect.set(0, 0, this.b, 0);
                    return;
                } else {
                    super.getItemOffsets(outRect, view, parent, state);
                    return;
                }
            }
            if (childAdapterPosition == 0) {
                outRect.set(0, this.a, 0, 0);
            } else if (childAdapterPosition == adapter.getItemCount() - 1) {
                outRect.set(0, 0, 0, this.b);
            } else {
                super.getItemOffsets(outRect, view, parent, state);
            }
        }
    }
}
