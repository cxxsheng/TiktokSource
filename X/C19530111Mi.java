package X;

import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Mi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19530111Mi {
    public static final /* synthetic */ int LIZ = 0;

    static {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "AppLinkOptimiseHelper_<clinit>_sUIHandler");
    }

    public static void LIZ(final C11XA c11xa, final int i) {
        if (i <= 0) {
            return;
        }
        C11L7.LIZ.LJ(new Runnable() { // from class: X.11Ms
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                int i2 = 1;
                if (C11ZL.LJIL(c11xa.LIZ.LJFF)) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        if (!c11xa.LJJJLIIL) {
                            i2 = 2;
                        }
                        jSONObject.putOpt("deeplink_source", Integer.valueOf(i2));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.g.do.applink.AppLinkOptimiseHelper$2", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    AdEventHandler adEventHandler = C19531211Mt.LIZ;
                    C11XA c11xa2 = c11xa;
                    adEventHandler.getClass();
                    AdEventHandler.LJIILJJIL(0, c11xa2, "deeplink_success_2", jSONObject);
                    return;
                }
                C19530111Mi.LIZ(c11xa, i - 1);
            }
        }, C11X4.LJIILIIL(c11xa).optInt("app_link_check_delay", 1) * 1000);
    }
}
