package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05bQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1426505bQ extends RecyclerView.ItemDecoration {
    public final float a;

    public C1426505bQ(float f) {
        this.a = f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        outRect.left = (int) Math.max(0.0f, this.a);
        outRect.right = (int) Math.max(0.0f, this.a);
    }
}
