package X;

import Y.AObjectS152S0100000_14;
import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;

/* renamed from: X.0NYm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C600010NYm extends ECShopBasePresenter {
    public final void M0() {
        if (getView().getAlpha() < 0.3d) {
            ExtensionsKt.gone(getView());
        } else {
            getView().setVisibility(0);
        }
    }

    public C600010NYm(Fragment fragment) {
        super(fragment);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        d0().f7288m.LIZIZ(i0(), new AObjectS152S0100000_14(this, 188), false);
    }
}
