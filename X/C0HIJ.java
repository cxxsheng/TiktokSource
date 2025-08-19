package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HIJ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HIJ {
    public C0HRI LIZ;

    public static void LIZ(JSONObject jSONObject, String str, long j) {
        try {
            jSONObject.put(str, j);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.fro.FrontierMonitor", "a", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LIZIZ(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        if (this.LIZ == null) {
            this.LIZ = (C0HRI) C0HKM.LIZ(C0HRI.class);
        }
        if (this.LIZ == null) {
            return;
        }
        if (C0HZA.LIZ) {
            try {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("event_name", "update_frontier_setting");
                jSONObject4.put("category", jSONObject);
                jSONObject4.put("metric", jSONObject2);
                jSONObject4.put(MiPushMessage.KEY_EXTRA, jSONObject3);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMonitorEvent：");
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4));
                C0HZA.LJI("FrontierMonitor", StringBuilderCache.release(sb));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.fro.FrontierMonitor", "moe", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        this.LIZ.monitorEvent("update_frontier_setting", jSONObject, jSONObject2, jSONObject3);
    }
}
