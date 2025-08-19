package X;

import Y.AFunctionS475S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS345S0200000_43;
import Y.AObjectS521S0100000_43;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.recharge.panel.aio.PanelProperties;
import com.bytedance.revenue.platform.api.core.rx.BehaviorObservable;
import com.bytedance.revenue.platform.api.core.rx.BehaviorObservableImpl;
import io.reactivex.Single;
import io.reactivex.subjects.SingleSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17kQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21159117kQ implements InterfaceC21159017kP, C07VH, AnonymousClass0782 {
    public final InterfaceC21154317je a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21159017kP
    public final BehaviorObservable<PanelProperties> observePanelProperties() {
        InterfaceC21157517kA interfaceC21157517kALJJIIZ = this.a.LJJIIZ();
        if (interfaceC21157517kALJJIIZ != null) {
            C21158717kM c21158717kMLIZLLL = interfaceC21157517kALJJIIZ.LIZLLL();
            c21158717kMLIZLLL.getClass();
            return new BehaviorObservableImpl(c21158717kMLIZLLL.LIZIZ);
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    @Override // X.InterfaceC21159017kP
    public final Single<PanelProperties> ensureRechargeAgreementAccepted() {
        Single singleSubject;
        InterfaceC21157517kA interfaceC21157517kALJJIIZ = this.a.LJJIIZ();
        if (interfaceC21157517kALJJIIZ != null) {
            Context contextLLLLIIL = interfaceC21157517kALJJIIZ.LLLLIIL();
            if (contextLLLLIIL == null) {
                Single<PanelProperties> singleError = Single.error(new IllegalStateException("current context is null!"));
                Intrinsics.checkNotNullExpressionValue(singleError, "error(throwable)");
                return singleError;
            }
            Boolean boolIsRechargeAgreementAccepted = interfaceC21157517kALJJIIZ.LIZLLL().isRechargeAgreementAccepted();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(boolIsRechargeAgreementAccepted, bool)) {
                singleSubject = Single.just(bool);
                Intrinsics.checkNotNullExpressionValue(singleSubject, "just(...)");
            } else {
                singleSubject = new SingleSubject();
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C21166017lX.LIZLLL(contextLLLLIIL, new AObjectS345S0200000_43(interfaceC21157517kALJJIIZ, singleSubject, 15), new AObjectS521S0100000_43(singleSubject, 119)));
            }
            Single<PanelProperties> map = singleSubject.map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(113), 71));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            return map;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    public C21159117kQ(InterfaceC21154317je panelContextManager) {
        Intrinsics.checkNotNullParameter(panelContextManager, "panelContextManager");
        this.a = panelContextManager;
    }

    @Override // X.InterfaceC21159017kP
    public final void updatePanelProperties(PanelProperties props) {
        Intrinsics.checkNotNullParameter(props, "props");
        InterfaceC21157517kA interfaceC21157517kALJJIIZ = this.a.LJJIIZ();
        if (interfaceC21157517kALJJIIZ != null) {
            C2401691ItI.LIZ(interfaceC21157517kALJJIIZ.LIZLLL(), props);
        } else {
            "Required value was null.".toString();
            throw new IllegalArgumentException("Required value was null.");
        }
    }
}
