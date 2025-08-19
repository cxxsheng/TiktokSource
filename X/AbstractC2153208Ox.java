package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Ox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public abstract class AbstractC2153208Ox extends QAsyncPresenter {
    public C2153308Oy g;
    public Fragment h;
    public C2153008Ov i;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJII(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJIII() {
    }

    public void LJJIJ(C2153308Oy panelParams) {
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final QModel LJJIIJZLJL(QModel qModel) {
        if (!(qModel instanceof C2153308Oy)) {
            return null;
        }
        return qModel;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter
    public final void LJJIIZ(QModel qModel) {
        C2153308Oy c2153308Oy;
        Fragment fragment;
        C2153008Ov c2153008Ov = null;
        if (qModel instanceof C2153308Oy) {
            c2153308Oy = (C2153308Oy) qModel;
        } else {
            c2153308Oy = null;
        }
        this.g = c2153308Oy;
        if (c2153308Oy != null) {
            fragment = c2153308Oy.a;
        } else {
            fragment = null;
        }
        this.h = fragment;
        if (c2153308Oy != null) {
            Fragment fragment2 = c2153308Oy.a;
            if (fragment2 != null && fragment2.getActivity() != null) {
                c2153008Ov = (C2153008Ov) ViewModelProviders.of(fragment2).get(C2153008Ov.class);
            }
            this.i = c2153008Ov;
            LJJIJ(c2153308Oy);
        }
    }
}
