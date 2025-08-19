package X;

import Y.AObjectS152S0100000_14;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;

/* renamed from: X.0NbJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C601220NbJ extends ECShopBasePresenter {
    public View r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public ValueAnimator f1865t;
    public boolean u;

    public final void M0() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view = this.r;
        if (view != null && view.getVisibility() == 8) {
            return;
        }
        View view2 = this.r;
        if (view2 != null) {
            ExtensionsKt.gone(view2);
        }
        View view3 = this.s;
        if (view3 != null) {
            ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
            if (layoutParams != null && (layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.bottomMargin = 0;
            }
            view3.requestLayout();
        }
    }

    public final void Q0() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view = this.r;
        int iX0 = 0;
        if (view != null && view.getVisibility() == 0) {
            return;
        }
        View view2 = this.r;
        if (view2 != null) {
            ExtensionsKt.visible(view2);
        }
        View view3 = this.s;
        if (view3 != null) {
            ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
            if (layoutParams != null && (layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                if (!e0() && !D0()) {
                    iX0 = x0();
                }
                marginLayoutParams.bottomMargin = iX0;
            }
            view3.requestLayout();
        }
    }

    public C601220NbJ(Fragment fragment) {
        super(fragment);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        this.r = C0NMO.LIZ(getQuery().find(R.id.g_x_res_0x7f0a32c6));
        this.s = C0NMO.LIZ(getQuery().find(R.id.g83));
        d0().O4.LIZIZ(i0(), new AObjectS152S0100000_14(this, 167), false);
        d0().N.LIZIZ(i0(), new AObjectS152S0100000_14(this, 168), false);
        d0().p.LIZIZ(i0(), new AObjectS152S0100000_14(this, 169), false);
    }
}
