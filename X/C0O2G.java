package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O2G, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O2G extends RecyclerView.ItemDecoration {
    public final Context a;
    public final float b;

    public C0O2G(float f, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        if (parent.getChildAdapterPosition(view) > 0) {
            outRect.left = DimensUtilKt.dp2Px(this.a, this.b);
        }
    }
}
