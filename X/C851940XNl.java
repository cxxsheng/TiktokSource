package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedHashSet;

/* renamed from: X.0XNl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C851940XNl {
    public static volatile boolean LIZ;
    public static volatile C851930XNk LIZIZ;
    public static final TransmitHandler LIZJ;
    public static RunnableC851950XNm LIZLLL;
    public static final C851940XNl LJ = new C851940XNl();

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OppoBroadcastHelper_<clinit>_mainHandler");
        LIZJ = transmitHandler;
    }

    public final void LIZ() {
        synchronized (this) {
            if (LIZ) {
                LIZ = false;
                RunnableC851950XNm runnableC851950XNm = LIZLLL;
                if (runnableC851950XNm != null) {
                    QmiHandler.removeCallbacks2(LIZJ, runnableC851950XNm);
                    LIZLLL = null;
                }
                C851880XNf.LIZJ.LIZIZ(new C0KUW() { // from class: X.0XNo
                    @Override // X.C0KUW
                    public final String getTypeName() {
                        return "oppo_upload";
                    }
                }, C851960XNn.LIZ, new LinkedHashSet(), ProfileManager.VERSION);
            }
        }
    }
}
