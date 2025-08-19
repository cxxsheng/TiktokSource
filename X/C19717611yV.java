package X;

import Y.ARunnableS147S0000000_10;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.11yV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19717611yV {
    public final Activity LIZ;
    public final C828640WVv LIZIZ = new C0WW6() { // from class: X.0WVv
        @Override // X.C0WW6
        public final void LIZ(Activity activity, C0WVT c0wvt, String[] strArr) {
            c0wvt.execute();
        }
    };
    public C0WW6 LIZJ = new C0WVO() { // from class: X.0WVS
    };
    public final ARunnableS147S0000000_10 LIZLLL = new ARunnableS147S0000000_10(11);
    public final ARunnableS147S0000000_10 LJ = new ARunnableS147S0000000_10(11);
    public boolean LJFF = true;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0WVv] */
    public C19717611yV(Activity activity) {
        this.LIZ = activity;
    }

    public final void LIZ(final InterfaceC2273531Ds4 interfaceC2273531Ds4, final Cert cert, final String... strArr) {
        Activity activity = this.LIZ;
        if (activity != null && !activity.isFinishing()) {
            try {
                C1EWE.LIZIZ(6, "LivePermissionsRequest", "start to request permissions");
                FragmentC2273461Drx.LJFF(this.LIZ, interfaceC2273531Ds4, this.LIZLLL, this.LIZIZ, this.LIZJ, this.LJ, cert, strArr);
                C1EWE.LIZIZ(6, "LivePermissionsRequest", "finish to request permissions");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.com.per.per64", "re", "java/lang/Exception", ProfileManager.VERSION);
                C914860Zo1.LIZ(e, "Permission request error");
                if ((e instanceof IllegalStateException) && this.LJFF) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "PermissionsRequest$Builder_request_handler");
                    transmitHandler.post(new Runnable() { // from class: X.11TS
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LIZ(interfaceC2273531Ds4, cert, strArr);
                        }
                    });
                    this.LJFF = false;
                    C1EWE.LIZIZ(6, "LivePermissionsRequest", "try request in handler post");
                }
                C1EWE.LIZLLL("LivePermissionsRequest", e.toString(), new Throwable());
            }
        }
    }
}
