package X;

import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.11P0, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11P0 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Map map) {
        C11UI c11ui = new C11P8().LIZ;
        C11XF c11xf = new C11PC().LIZ;
        c11xf.LIZ = "game_res";
        c11xf.LIZIZ = "game_res";
        c11xf.LJIIJ = true;
        c11xf.LJIIIZ = false;
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                if (((CharSequence) entry.getKey()).length() > 0 && entry.getValue() != null) {
                    jSONObject.putOpt((String) entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put("biz_type", "douyingame");
            jSONObject.put("product_type", "live_union");
            jSONObject.put("params_for_special", "game_platform");
            AdEventHandler adEventHandler = C19531211Mt.LIZ;
            C11XE c11xe = new C11PB().LIZ;
            adEventHandler.getClass();
            AdEventHandler.LJIIJ("game_res", "pre_download_remove_res", jSONObject, c11ui, c11xf, c11xe);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.gameresource.pre1.GameResEvent", "sengares4reme", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void LIZ(int i, String str, String str2) {
        C11UI c11ui = new C11P8().LIZ;
        C11XF c11xf = new C11PC().LIZ;
        c11xf.LIZ = "game_res";
        c11xf.LIZIZ = "game_res";
        c11xf.LJIIJ = true;
        c11xf.LJIIIZ = false;
        try {
            JSONObject jSONObject = new JSONObject();
            if (str2 != null) {
                JSONObject jSONObject2 = new JSONObject(str2);
                jSONObject.put("game_id", jSONObject2.optString("game_id"));
                jSONObject.put("type", jSONObject2.optInt("type"));
                jSONObject.put("exist_file_path", jSONObject2.optString("exist_file_path"));
            }
            jSONObject.put("fail_reason", i);
            jSONObject.put("biz_type", "douyingame");
            jSONObject.put("product_type", "live_union");
            jSONObject.put("params_for_special", "game_platform");
            AdEventHandler adEventHandler = C19531211Mt.LIZ;
            C11XE c11xe = new C11PB().LIZ;
            adEventHandler.getClass();
            AdEventHandler.LJIIJ("game_res", str, jSONObject, c11ui, c11xf, c11xe);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.gameresource.pre1.GameResEvent", "sengares4dowe", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
