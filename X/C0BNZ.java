package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BNZ, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BNZ extends RecyclerView.ItemDecoration {
    public static final C875470YFy g = new C875470YFy();
    public final Integer a;
    public final Function1<View, Boolean> b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        g.getClass();
        if (Intrinsics.areEqual("need_decoration_for_single_lynx_card", view.getTag())) {
            Integer num = this.a;
            if (num != null) {
                outRect.bottom = num.intValue();
                return;
            }
            return;
        }
        if (!this.b.invoke(view).booleanValue()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        if (((StaggeredGridLayoutManager.LayoutParams) layoutParams).getSpanIndex() % 2 == 0) {
            outRect.left = this.e;
            outRect.right = this.f;
        } else {
            outRect.left = this.f;
            outRect.right = this.e;
        }
        outRect.top = this.c;
        outRect.bottom = this.d;
    }

    public C0BNZ(float f, float f2, float f3, Integer num, Function1 needDecoration) {
        Intrinsics.checkNotNullParameter(needDecoration, "needDecoration");
        this.a = num;
        this.b = needDecoration;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        this.c = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 0.0f);
        this.d = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), f3);
        this.e = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), f);
        this.f = (int) (UIUtils.dip2Px(appContextManager.getApplicationContext(), f2) / 2);
    }
}
