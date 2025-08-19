package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.window.shop.home.tab.presenter.ECWindowProductSharePresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NOS, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NOS extends C0NOU<C608730NnQ> {
    @Override // X.C0NOU
    public final QIPresenter q2(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return new ECWindowProductSharePresenter(fragment);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0NOS(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        super(fragment, IAsyncInflater.DefaultImpls.getView$default(companion.get(contextRequireContext), R.layout.__res_0x7f0d0e7e, null, false, 4, null));
    }

    @Override // X.C0NL6
    public final Rect m2(int i) {
        int iLIZ;
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
        int spanIndex = ((StaggeredGridLayoutManager.LayoutParams) layoutParams).getSpanIndex();
        if (i != 0 && i != 1) {
            iLIZ = 0;
        } else {
            iLIZ = C596250NKa.LIZ(8);
        }
        if (spanIndex % 2 == 1) {
            return new Rect(C596250NKa.LIZ(Double.valueOf(4.5d)), iLIZ, C596250NKa.LIZ(12), C596250NKa.LIZ(9));
        }
        return new Rect(C596250NKa.LIZ(12), iLIZ, C596250NKa.LIZ(Double.valueOf(4.5d)), C596250NKa.LIZ(9));
    }
}
