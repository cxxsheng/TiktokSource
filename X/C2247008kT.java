package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08kT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2247008kT extends RecyclerView.ItemDecoration {
    public final float a;
    public final boolean b = true;
    public final boolean c;

    public C2247008kT(float f, boolean z) {
        this.a = f;
        this.c = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iDip2Px = (int) UIUtils.dip2Px(context, this.a);
        if (!this.b) {
            outRect.bottom = iDip2Px;
        } else if (this.c) {
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            iDip2Px = (int) UIUtils.dip2Px(context2, 8.0f);
        }
        int i = iDip2Px / 2;
        outRect.left = i;
        outRect.right = i;
    }
}
