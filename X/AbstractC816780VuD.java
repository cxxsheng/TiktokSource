package X;

import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VuD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC816780VuD extends C818380Vwn implements InterfaceC816740Vu9 {

    /* renamed from: m, reason: collision with root package name */
    public final C816760VuB f2351m = new C816760VuB();

    public boolean enableInterceptFirstHandleVisibility() {
        return true;
    }

    @Override // X.InterfaceC816740Vu9
    public boolean handleModuleVisibility(int i) {
        return false;
    }

    @Override // X.InterfaceC816740Vu9
    public final C816760VuB getDelegate() {
        return this.f2351m;
    }

    @Override // X.C818380Vwn, X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public void mustUnbind() {
        super.mustUnbind();
        this.f2351m.LIZ = false;
    }

    @Override // X.InterfaceC816740Vu9
    public final void bindModule(InterfaceC816630Vty interfaceC816630Vty) {
        C816770VuC.LIZ(this, interfaceC816630Vty);
    }

    @Override // X.InterfaceC816740Vu9
    public void setModuleVisibility(int i) {
        C816770VuC.LIZJ(this, 0);
    }

    @Override // X.C818380Vwn, X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public void mustBind(QModel qModel, QUIManager qUIManager) {
        super.mustBind(qModel, qUIManager);
        if ((qModel instanceof VideoItemParams) && enableInterceptFirstHandleVisibility()) {
            C816760VuB c816760VuB = this.f2351m;
            VideoItemParams videoItemParams = this.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
            c816760VuB.LIZ = shouldShow(videoItemParams);
        }
    }
}
