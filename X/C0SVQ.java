package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SVQ, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SVQ extends RecyclerView.ItemDecoration {
    public final int a;

    public C0SVQ(int i) {
        this.a = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        float f = 2;
        outRect.left = C0SW2.LIZ(this.a / f);
        outRect.right = C0SW2.LIZ(this.a / f);
    }
}
