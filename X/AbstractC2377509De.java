package X;

import com.ss.android.ugc.aweme.kiwi.model.QModel;

/* renamed from: X.09De, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public abstract class AbstractC2377509De extends AbstractC2377409Dd {
    public C2177108Yc a;

    @Override // X.AbstractC2377409Dd, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C2177108Yc c2177108Yc;
        getQContext().setFragment(getFragment());
        if (qModel != null) {
            if (qModel instanceof C2177108Yc) {
                c2177108Yc = (C2177108Yc) qModel;
            } else {
                c2177108Yc = null;
            }
            this.a = c2177108Yc;
        }
        super.onBind(qModel);
    }
}
