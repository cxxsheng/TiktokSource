package X;

import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;

/* renamed from: X.0e0E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1076190e0E extends FeedKtAsyncPresenter implements InterfaceC816740Vu9 {
    public final C816760VuB q = new C816760VuB();

    @Override // X.InterfaceC816740Vu9
    public boolean handleModuleVisibility(int i) {
        return false;
    }

    @Override // X.InterfaceC816740Vu9
    public final C816760VuB getDelegate() {
        return this.q;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public void mustUnbind() {
        this.q.LIZ = true;
    }

    @Override // X.InterfaceC816740Vu9
    public final void bindModule(InterfaceC816630Vty interfaceC816630Vty) {
        C816770VuC.LIZ(this, interfaceC816630Vty);
    }

    @Override // X.InterfaceC816740Vu9
    public final void setModuleVisibility(int i) {
        C816770VuC.LIZJ(this, 0);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public void mustBind(QModel qModel, QUIManager qUIManager) {
        super.mustBind(qModel, qUIManager);
        if (qModel instanceof VideoItemParams) {
            this.q.LIZ = shouldShow((VideoItemParams) qModel);
        }
    }
}
