package X;

import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;

/* renamed from: X.1Deo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2265311Deo extends QFragmentPresenter {
    public abstract void LLJJL(int i, boolean z);

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        C533500KpN.LIZIZ.removeObserver(null);
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        getQContext().vmOfFragment(AbstractC1161500gDp.class).getClass();
        throw null;
    }
}
