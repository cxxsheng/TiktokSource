package X;

import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0BLh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C290820BLh extends RecyclerView.ItemDecoration {
    public int a;
    public int b;
    public int c;

    public C290820BLh(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        int iRoundToInt;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        int i = this.a;
        int i2 = childAdapterPosition % i;
        if (childAdapterPosition / i == 0) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = this.c;
        }
        outRect.top = iRoundToInt;
        int i3 = this.a;
        float f = (((i3 - 1) * r3) * 1.0f) / i3;
        float f2 = i2 * (this.b - f);
        outRect.left = MathKt__MathJVMKt.roundToInt(f2);
        outRect.right = MathKt__MathJVMKt.roundToInt(f - f2);
    }
}
