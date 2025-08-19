package X;

import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OC6, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OC6 extends RecyclerView.ItemDecoration {
    public float a;
    public float b;
    public final Paint c;

    public C0OC6() {
        Paint paint = new Paint();
        this.c = paint;
        paint.setAntiAlias(true);
        paint.setColor(0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        GridLayoutManager.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if ((layoutParams2 instanceof GridLayoutManager.LayoutParams) && (layoutParams = (GridLayoutManager.LayoutParams) layoutParams2) != null) {
            if (layoutParams.getSpanIndex() % 2 == 0) {
                outRect.right = UnitUtils.dp2px(this.a / 2);
            } else {
                outRect.left = UnitUtils.dp2px(this.a / 2);
            }
            outRect.bottom = UnitUtils.dp2px(this.b);
        }
    }
}
