package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0cfI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024770cfI extends C1025260cg5 {
    @Override // X.C1025260cg5
    public final void LJFF() {
        View view = this.LIZJ;
        if (view != null) {
            TimonTransmit.android_view_View_postOnAnimationDelayed(view, new Runnable() { // from class: X.0cfJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1025260cg5.LIZLLL(this.a);
                }
            }, 3 * 1000);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_familiar_update", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.familiar.innerview.toptip.LandingTip", "com.ss.android.ugc.aweme.familiar.innerview.toptip.LandingTip", "mobShow", "()V", "0");
    }

    public C1024770cfI(ViewStub viewStub) {
        super(viewStub);
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 1999);
        View view = this.LIZJ;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, aCListenerS40S0100000_2);
        }
    }
}
