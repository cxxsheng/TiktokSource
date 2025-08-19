package X;

import Y.AObjectS152S0100000_14;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NRj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C598160NRj extends ECShopBasePresenter {
    public ECDraweeView r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public View f1843t;
    public View u;

    public final void M0() {
        C600060NYr c600060NYr;
        Boolean value = d0().N.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            ECDraweeView eCDraweeView = this.r;
            if (eCDraweeView != null) {
                eCDraweeView.setVisibility(0);
            }
            View view = this.f1843t;
            if (view != null) {
                view.setVisibility(8);
            }
            View view2 = this.s;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            View view3 = this.u;
            if (view3 != null) {
                view3.setVisibility(8);
                return;
            }
            return;
        }
        ECDraweeView eCDraweeView2 = this.r;
        if (eCDraweeView2 != null) {
            eCDraweeView2.setVisibility(8);
        }
        if (Intrinsics.areEqual(d0().n.getValue(), bool)) {
            View view4 = this.u;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            View view5 = this.f1843t;
            if (view5 != null) {
                view5.setVisibility(8);
            }
            View view6 = this.s;
            if (view6 == null) {
                return;
            }
            view6.setVisibility(8);
            return;
        }
        C0NXQ value2 = d0().f7288m.getValue();
        if (value2 != null && (c600060NYr = value2.LJ) != null && c600060NYr.LJ) {
            View view7 = this.s;
            if (view7 != null) {
                view7.setVisibility(0);
            }
        } else {
            View view8 = this.s;
            if (view8 != null) {
                view8.setVisibility(8);
            }
        }
        View view9 = this.f1843t;
        if (view9 == null) {
            return;
        }
        view9.setVisibility(0);
    }

    public C598160NRj(Fragment fragment) {
        super(fragment);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        this.r = (ECDraweeView) C0NMO.LIZ(getQuery().find(R.id.g6x));
        this.f1843t = C0NMO.LIZ(getQuery().find(R.id.g_p));
        this.u = C0NMO.LIZ(getQuery().find(R.id.g_y));
        this.s = C0NMO.LIZ(getQuery().find(R.id.g_u));
        d0().N.LIZIZ(i0(), new AObjectS152S0100000_14(this, 155), false);
        d0().M.LIZIZ(i0(), new AObjectS152S0100000_14(this, 156), false);
        d0().n4.LIZIZ(i0(), new AObjectS152S0100000_14(this, 157), false);
    }
}
