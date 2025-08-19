package X;

import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.lifecycle.QLifecyclePresenter;

/* renamed from: X.09Df, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public class C2377609Df extends QLifecyclePresenter {
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.lifecycle.QLifecyclePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        getQContext().setFragment(getQContext().getUiManager().getFragment());
        super.onBind(qModel);
    }
}
