package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.RecommendSmallCardBlockV2$Factory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Kc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2395509Kc extends RecyclerView.ItemDecoration implements InterfaceC2396809Kp {
    public final Context a;
    public C2396009Kh b;
    public int c;
    public int d;

    @Override // X.InterfaceC2396809Kp
    public final void LIZIZ() {
        C2396009Kh c2396009KhLIZ = C09LF.LIZ(this.a);
        this.b = c2396009KhLIZ;
        this.c = DuxUnitExtensionKt.dp2px(c2396009KhLIZ.LIZJ);
        this.d = DuxUnitExtensionKt.dp2px(this.b.LIZIZ);
    }

    public C2395509Kc(Context context) {
        this.a = context;
        C2396009Kh c2396009KhLIZ = C09LF.LIZ(context);
        this.b = c2396009KhLIZ;
        this.c = DuxUnitExtensionKt.dp2px(c2396009KhLIZ.LIZJ);
        this.d = DuxUnitExtensionKt.dp2px(this.b.LIZIZ);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        C2397409Kv c2397409Kv;
        Class<?> clsLIZJ;
        GridLayoutManager.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        int width = parent.getWidth() / this.b.LIZ;
        int width2 = parent.getWidth() - (this.c * 2);
        int i = this.d;
        int i2 = this.b.LIZ;
        int i3 = (width2 - (i * (i2 - 1))) / i2;
        RecyclerView.Adapter adapter = parent.getAdapter();
        if ((adapter instanceof C2397409Kv) && (c2397409Kv = (C2397409Kv) adapter) != null && (clsLIZJ = c2397409Kv.y.LIZJ(c2397409Kv.getItemViewType(childAdapterPosition))) != null && Intrinsics.areEqual(clsLIZJ, RecommendSmallCardBlockV2$Factory.class)) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if ((layoutParams2 instanceof GridLayoutManager.LayoutParams) && (layoutParams = (GridLayoutManager.LayoutParams) layoutParams2) != null) {
                int spanIndex = layoutParams.getSpanIndex();
                int i4 = this.c;
                int i5 = this.d;
                int i6 = (((i3 + i5) * spanIndex) + i4) - (width * spanIndex);
                if (spanIndex == 0) {
                    outRect.set(i4, 0, (width - i3) - i4, i5);
                } else if (spanIndex + 1 == this.b.LIZ) {
                    outRect.set(i6, 0, i4, i5);
                } else {
                    outRect.set(i6, 0, (width - i3) - i6, i5);
                }
            }
        }
    }
}
