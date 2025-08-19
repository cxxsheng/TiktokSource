package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0g0b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1153300g0b {
    public static void onShakeBridgeEvent(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("luckydog_business_name", str);
            jSONObject.put("luckydog_shake_bridge_name", str2);
            jSONObject.put("luckydog_shake_bridge_type", str3);
            LuckyDogLogger.i("ShakeBridgeManager", O.C("onShakeEvent() EventName = luckydog_shake_bridge; params = ", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.bu.br.br.ShakeBridgeUtils", "onShakeBridgeEvent", "org/json/JSONException", ProfileManager.VERSION);
            LuckyDogLogger.e("ShakeBridgeManager", e.getLocalizedMessage());
        }
        LuckyDogAppLog.onAppLogEvent("luckydog_shake_bridge", jSONObject);
    }

    public static void onShakeEvent(String str, String str2, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("activity_name", str);
            jSONObject.put("location_result", str2);
            jSONObject.put("location_time_spend", j);
            LuckyDogLogger.i("ShakeBridgeManager", O.C("onShakeEvent() EventName = shake_action_trigger; params = ", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.bu.br.br.ShakeBridgeUtils", "onShakeEvent", "org/json/JSONException", ProfileManager.VERSION);
            LuckyDogLogger.e("ShakeBridgeManager", e.getLocalizedMessage());
        }
        LuckyDogAppLog.onAppLogEvent("shake_action_trigger", jSONObject);
    }
}
