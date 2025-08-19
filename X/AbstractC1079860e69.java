package X;

import android.view.View;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;

/* renamed from: X.0e69, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1079860e69 extends C818150VwQ implements InterfaceC816740Vu9 {
    public final C816760VuB delegate = new C816760VuB();
    public QUIManager uiManager;

    public void bind(VideoItemParams videoItemParams) {
    }

    public boolean enableInterceptFirstHandleVisibility() {
        return true;
    }

    @Override // X.InterfaceC816740Vu9
    public boolean handleModuleVisibility(int i) {
        return false;
    }

    @Override // X.InterfaceC816740Vu9
    public C816760VuB getDelegate() {
        return this.delegate;
    }

    public final QUIManager getUiManager() {
        return this.uiManager;
    }

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public void mustUnbind() {
        super.mustUnbind();
        getDelegate().LIZ = true;
        this.uiManager = null;
    }

    @Override // X.InterfaceC816740Vu9
    public void bindModule(InterfaceC816630Vty interfaceC816630Vty) {
        C816770VuC.LIZ(this, interfaceC816630Vty);
    }

    @Override // X.InterfaceC816740Vu9
    public void setModuleVisibility(int i) {
        C816770VuC.LIZJ(this, i);
    }

    public void tryShowModule(VideoItemParams videoItemParams) {
        C816770VuC.LIZLLL(this, videoItemParams);
    }

    public boolean isModuleVisible(View view) {
        return C816770VuC.LIZIZ(view);
    }

    @Override // X.C818150VwQ
    public void onBindSafe(QModel qModel) {
        super.onBindSafe(qModel);
        bind(this.videoItemParams);
    }

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public void mustBind(QModel qModel, QUIManager qUIManager) {
        this.uiManager = qUIManager;
        super.mustBind(qModel, qUIManager);
        if ((qModel instanceof VideoItemParams) && enableInterceptFirstHandleVisibility()) {
            getDelegate().LIZ = shouldShow((VideoItemParams) qModel);
        }
    }
}
