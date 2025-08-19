package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05WK, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05WK extends RecyclerView.ItemDecoration {
    public final int a = 4;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        outRect.left = DuxUnitExtensionKt.dp2px(12);
        outRect.right = DuxUnitExtensionKt.dp2px(12);
        if (childAdapterPosition >= this.a) {
            outRect.top = DuxUnitExtensionKt.dp2px(24);
        }
    }
}
