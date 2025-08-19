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

/* renamed from: X.0BNa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C291270BNa extends RecyclerView.ItemDecoration {
    public static final C0D26 g = new C0D26();
    public final Function1<View, Boolean> a;
    public final int b;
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

    /* JADX WARN: Multi-variable type inference failed */
    public C291270BNa(float f, float f2, float f3, float f4, float f5, Function1<? super View, Boolean> needDecoration) {
        Intrinsics.checkNotNullParameter(needDecoration, "needDecoration");
        this.a = needDecoration;
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        this.b = (int) UIUtils.dip2Px(eCAppInfoService.getApplicationContext(), f5);
        this.c = (int) UIUtils.dip2Px(eCAppInfoService.getApplicationContext(), f3);
        this.d = (int) (UIUtils.dip2Px(eCAppInfoService.getApplicationContext(), f4) / 2);
        this.e = (int) UIUtils.dip2Px(eCAppInfoService.getApplicationContext(), f);
        this.f = (int) UIUtils.dip2Px(eCAppInfoService.getApplicationContext(), f2);
    }
}
