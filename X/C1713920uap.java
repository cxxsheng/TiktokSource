package X;

import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.step.callback.PresenterCallbackStep;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;

/* renamed from: X.0uap, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1713920uap extends PresenterCallbackStep {
    @Override // X.AbstractC1714550ubq
    public final boolean LJIIIZ() {
        if (LJII().LIZ.isEmpty() && !LJIILL().isThreadChat()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.step.callback.PresenterCallbackStep, X.AbstractC1714550ubq
    public final C1713620uaL<C1713660uaP> LJIIJ() {
        IMLog2.LIZJ(IMModuleTag.REFRESH, "process EmptyMsgReturnStep when empty list");
        super.LJIIJ();
        return new C1713620uaL<>(null, false, 3);
    }
}
