package X;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DE4, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DE4 extends RecyclerView.ItemDecoration {
    public final RecyclerView.Adapter<RecyclerView.ViewHolder> a;
    public Resources b;
    public final C0DE3 c;
    public final InterfaceC339130DBc d;

    public C0DE4(C0D66 adapter, InterfaceC339130DBc render) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(render, "render");
        new SparseArray();
        this.c = new C0DE3(this);
        this.a = adapter;
        this.d = render;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.onDraw(c, parent, state);
        if (this.a.getItemCount() == 0) {
            return;
        }
        int childCount = parent.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = parent.getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            Intrinsics.checkNotNull(childAt.getLayoutParams(), "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            int childAdapterPosition = parent.getChildAdapterPosition(childAt);
            if (childAdapterPosition > this.a.getItemCount() - 1) {
                return;
            }
            this.c.LIZ(childAdapterPosition);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        if (this.a.getItemCount() == 0) {
            return;
        }
        if (this.b == null) {
            this.b = parent.getResources();
        }
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        if (childAdapterPosition != -1 && childAdapterPosition <= this.a.getItemCount() - 1) {
            this.c.LIZ(childAdapterPosition);
            InterfaceC339130DBc interfaceC339130DBc = this.d;
            if (interfaceC339130DBc != null) {
                interfaceC339130DBc.LIZ(outRect, this.c);
            }
        }
    }
}
