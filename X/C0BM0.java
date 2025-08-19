package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BM0, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BM0 extends RecyclerView.ItemDecoration {
    public static final C0BM1 g = new Object() { // from class: X.0BM1
    };
    public final Function1<View, Boolean> a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public C0BM0(Function1 needDecoration) {
        Intrinsics.checkNotNullParameter(needDecoration, "needDecoration");
        this.a = needDecoration;
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        this.b = (int) UIUtils.dip2Px(eCAppInfoService.getApplicationContext(), 8.0f);
        this.c = (int) UIUtils.dip2Px(eCAppInfoService.getApplicationContext(), 8.0f);
        this.d = (int) (UIUtils.dip2Px(eCAppInfoService.getApplicationContext(), 7.0f) / 2);
        this.e = (int) UIUtils.dip2Px(eCAppInfoService.getApplicationContext(), 0.0f);
        this.f = (int) UIUtils.dip2Px(eCAppInfoService.getApplicationContext(), 0.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        if (!this.a.invoke(view).booleanValue()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
        if (layoutParams2.isFullSpan()) {
            int i = this.e;
            outRect.left = i;
            outRect.right = i;
            outRect.top = this.f;
            return;
        }
        if (layoutParams2.getSpanIndex() % 2 == 0) {
            outRect.left = this.c;
            outRect.right = this.d;
        } else {
            outRect.left = this.d;
            outRect.right = this.c;
        }
        outRect.top = this.b;
    }
}
