package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nwS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1458250nwS extends RecyclerView.ItemDecoration {
    public final int a;

    public C1458250nwS(int i) {
        this.a = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int i = this.a;
        outRect.top = i;
        outRect.bottom = i;
        if (parent.getChildPosition(view) == 0) {
            outRect.top = this.a;
        }
    }
}
