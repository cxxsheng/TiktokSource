package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17cX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21110217cX extends RecyclerView.ItemDecoration {
    public boolean a;
    public boolean b = true;
    public int c = 3;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        if (childAdapterPosition >= 0 && childAdapterPosition <= this.c && this.b) {
            outRect.top = (int) UtilityKotlinExtentionsKt.LJIIIZ(58);
        } else {
            outRect.top = 0;
        }
    }
}
