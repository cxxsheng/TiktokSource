package X;

import Y.ARunnableS147S0000000_10;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.List;

/* renamed from: X.17y8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public class C21244117y8 {
    public final Activity LIZ;
    public final C0WW2 LIZIZ = new C0WW4() { // from class: X.0WW2
        @Override // X.C0WW4
        public final void LIZ(Activity activity, InterfaceC1304604wr interfaceC1304604wr, String[] strArr) {
            interfaceC1304604wr.execute();
        }
    };
    public C0WW4 LIZJ = new AbstractC828670WVy() { // from class: X.0WW0
    };
    public Runnable LIZLLL = new ARunnableS147S0000000_10(11);
    public Runnable LJ = new ARunnableS147S0000000_10(11);
    public boolean LJFF = true;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0WW2] */
    public C21244117y8(Activity activity) {
        this.LIZ = activity;
    }

    public final void LIZJ(InterfaceC1774330wAG interfaceC1774330wAG, String... strArr) {
        LIZIZ(interfaceC1774330wAG, null, C0WW3.LIZIZ, strArr);
    }

    public final void LIZ(InterfaceC1774330wAG interfaceC1774330wAG, Cert cert, List<String> list) {
        LIZIZ(interfaceC1774330wAG, null, cert, (String[]) list.toArray(new String[list.size()]));
    }

    public final void LIZIZ(final InterfaceC1774330wAG interfaceC1774330wAG, InterfaceC2273451Drw interfaceC2273451Drw, final Cert cert, final String... strArr) {
        Activity activity = this.LIZ;
        if (activity != null && !activity.isFinishing()) {
            try {
                ALogger.e("LivePermissionsRequest", "start to request permissions");
                FragmentC2273351Drm.LJI(this.LIZ, interfaceC1774330wAG, interfaceC2273451Drw, this.LIZLLL, this.LIZIZ, this.LIZJ, this.LJ, cert, strArr);
                ALogger.e("LivePermissionsRequest", "finish to request permissions");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.per.per64", "re", "java/lang/Exception", ProfileManager.VERSION);
                SafetyGuard.ensureNotReachHere(e, "Permission request error");
                if ((e instanceof IllegalStateException) && this.LJFF) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "PermissionsRequest$Builder_request_handler");
                    transmitHandler.post(new Runnable() { // from class: X.0am2
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LIZIZ(interfaceC1774330wAG, null, cert, strArr);
                        }
                    });
                    this.LJFF = false;
                    ALogger.e("LivePermissionsRequest", "try request in handler post");
                }
                ALogger.e("LivePermissionsRequest", e.toString(), new Throwable());
            }
        }
    }
}
