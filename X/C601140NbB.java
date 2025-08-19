package X;

import Y.AObjectS152S0100000_14;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;

/* renamed from: X.0NbB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C601140NbB extends ECShopBasePresenter {
    public View r;
    public View s;

    public C601140NbB(Fragment fragment) {
        super(fragment);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        View viewLIZ = C0NMO.LIZ(getQuery().find(R.id.g3u));
        if (viewLIZ == null) {
            return;
        }
        this.r = viewLIZ;
        View viewLIZ2 = C0NMO.LIZ(getQuery().find(R.id.g6c));
        if (viewLIZ2 == null) {
            return;
        }
        this.s = viewLIZ2;
        d0().p4.LIZIZ(i0(), new AObjectS152S0100000_14(this, 159), false);
    }

    public final void M0(boolean z) {
        if (z) {
            Integer value = d0().G3.getValue();
            if (value != null && value.intValue() == 1) {
                View view = this.s;
                if (view != null) {
                    ExtensionsKt.visible(view);
                }
                View view2 = this.r;
                if (view2 != null) {
                    ExtensionsKt.gone(view2);
                    return;
                }
                return;
            }
            View view3 = this.s;
            if (view3 != null) {
                ExtensionsKt.gone(view3);
            }
            View view4 = this.r;
            if (view4 == null) {
                return;
            }
            ExtensionsKt.visible(view4);
            return;
        }
        View view5 = this.s;
        if (view5 != null) {
            ExtensionsKt.gone(view5);
        }
        View view6 = this.r;
        if (view6 == null) {
            return;
        }
        ExtensionsKt.visible(view6);
    }
}
