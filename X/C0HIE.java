package X;

import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HIE, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HIE {
    public static C0HIC LIZ;

    public static C0HIC LIZIZ() {
        if (LIZ == null && C447790HaQ.LJJJJIZL.LJJIL) {
            synchronized (C441060HBd.class) {
                if (LIZ == null) {
                    LIZ = C447790HaQ.LJJJJIZL.LJIJ;
                }
            }
        }
        return LIZ;
    }

    public static JSONObject LIZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.mon.PushMonitor", "cop", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static void LIZJ(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        String str2;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("is_new_user", C447790HaQ.LJJJJIZL.LJJIIJZLJL);
            jSONObject.put(Constants.PHONE_BRAND, Build.BRAND);
            jSONObject.put("rom_version", C0HI4.LIZJ);
            if (C0HI4.LJIIIIZZ()) {
                str2 = "harmony";
            } else {
                str2 = "android";
            }
            jSONObject.put("os_detail_type", str2);
            String strLIZ = C0HI4.LIZ();
            if (!TextUtils.isEmpty(strLIZ)) {
                jSONObject.put("extra_rom_version", strLIZ);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.mon.PushMonitor", "moe", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("serviceName=");
        sb.append(str);
        sb.append(", category=");
        sb.append(jSONObject);
        sb.append(", metric=");
        sb.append(jSONObject2);
        sb.append(", extraLog=");
        sb.append(jSONObject3);
        C0HZA.LIZIZ("Monitor", StringBuilderCache.release(sb));
        if (LIZIZ() != null) {
            LIZIZ().getClass();
            MonitorUtils.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("host monitor impl is null when send event = ");
            sb2.append(str);
            sb2.append(" ,it will be report by sdk monitor");
            C0HZA.LJIIIZ("Monitor", StringBuilderCache.release(sb2));
        }
        ((C0HRI) C0HKM.LIZ(C0HRI.class)).monitorEvent(str, LIZ(jSONObject), LIZ(jSONObject2), LIZ(jSONObject3));
    }
}
