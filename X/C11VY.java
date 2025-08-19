package X;

import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11VY, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11VY {
    public static volatile C11VY LIZIZ;
    public final ConcurrentHashMap<Long, Runnable> LIZ = new ConcurrentHashMap<>();

    public static void LIZ(long j, boolean z, int i) throws JSONException {
        String str;
        C19531211Mt.LIZ.getClass();
        C11XA c11xaLJFF = C11MF.LIZ.LJFF(j);
        if (c11xaLJFF == null) {
            C1303280juV.LIZ.getClass();
            C19555011Vx.LJ(true, true, "sendQuickAppEvent NativeDownloadModel notValid");
        } else {
            C11UI c11ui = c11xaLJFF.LIZ;
            if (c11ui.LJJII != null) {
                c11ui.LJJJIL = 3;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("download_click_type", Integer.valueOf(i));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.do.ev.AdEventHandler", "sendQuickAppEvent", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (z) {
                    str = "deeplink_quickapp_success";
                } else {
                    str = "deeplink_quickapp_failed";
                }
                AdEventHandler.LJIIJJI(null, str, jSONObject, c11xaLJFF);
            }
        }
        if (z) {
            C19567811aL c19567811aL = C19565611Zz.LIZ;
            InterfaceC19562711Yw interfaceC19562711Yw = (InterfaceC19562711Yw) C19565611Zz.LIZIZ(InterfaceC19562711Yw.class);
            if (interfaceC19562711Yw != null) {
                interfaceC19562711Yw.LIZJ(null, String.valueOf(3));
            }
        }
    }
}
