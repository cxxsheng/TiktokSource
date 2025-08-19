package X;

import Y.AObjectS495S0100000_13;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.feed.panel.ab.AppForegroundTriggerTimeOptAB;
import com.ss.android.ugc.aweme.main.manager.AppForegroundTrigger;
import com.ss.android.ugc.aweme.main.manager.EnterHomeTrigger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0i4R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1232560i4R implements InterfaceC1277160jEN {
    public final /* synthetic */ C1232540i4P a;

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterBackGround() {
    }

    @Override // X.InterfaceC1277160jEN
    public final void onMainActivityResumed() {
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterForeground() {
        TimonTransmit.android_view_View_postDelayed(this.a.LIZ.getView(), new Runnable() { // from class: X.0i4Q
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!AppMonitor.INSTANCE.isAppBackground()) {
                    C1232540i4P c1232540i4P = this.a.a;
                    if (c1232540i4P.LIZ() != null && !c1232540i4P.LIZIZ()) {
                        EnterHomeTrigger enterHomeTrigger = EnterHomeTrigger.LIZ;
                        if (PopViewManager.LJI(enterHomeTrigger).isEmpty() && !PopViewManager.LJIIIZ(enterHomeTrigger)) {
                            Bundle bundle = new Bundle();
                            bundle.putBoolean("isColdBoot", true);
                            Fragment fragment = c1232540i4P.LIZ;
                            AppForegroundTrigger appForegroundTrigger = AppForegroundTrigger.LIZ;
                            appForegroundTrigger.getClass();
                            PopViewManager.LJIIIIZZ(fragment, new String[]{C0LNW.LIZ(appForegroundTrigger)}, new AObjectS495S0100000_13(bundle, 4));
                            PopViewManager.LJIIJJI(C112J.LIZIZ(c1232540i4P.LIZ(), c1232540i4P.LIZ), appForegroundTrigger);
                        }
                    }
                }
            }
        }, ((Number) AppForegroundTriggerTimeOptAB.LIZ.getValue()).intValue());
    }

    public C1232560i4R(C1232540i4P c1232540i4P) {
        this.a = c1232540i4P;
    }
}
