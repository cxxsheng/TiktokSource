package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.tokenunion.manager.TokenUnionConfigManager;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0HwQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461430HwQ {
    public static void LIZ(String str, String str2, Map<String, String> map) {
        if (map == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("luckydog_type", str);
            jSONObject.put("luckydog_path", str2);
            jSONObject.put("luckydog_base", map.get("luckydog_base"));
            jSONObject.put("luckydog_data", map.get("luckydog_data"));
            jSONObject.put("luckydog_token", map.get("luckydog_token"));
            C461510HwY.LIZIZ("TokenUnionEventUtils", O.C("luckydog_check_token_params:", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
            TokenUnionConfigManager.getInstance().onAppLogEvent("luckydog_check_token_params", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.tokenunion.ut.TokenUnionEventUtils", "sentCheckTokenParamsEvent", "java/lang/Throwable", ProfileManager.VERSION);
            C461510HwY.LIZIZ("TokenUnionEventUtils", th.getLocalizedMessage());
        }
    }
}
