package X;

import O.O;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0HAs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440950HAs {
    public static void LIZ(Context context, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        try {
            if (jSONObject.optInt("code", -1) == 0 && (jSONArrayOptJSONArray = jSONObject.optJSONArray("actions")) != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null && "show_messge".equals(jSONObjectOptJSONObject.optString("action_type")) && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("messages")) != null) {
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                            try {
                                String strOptString = jSONArrayOptJSONArray2.optString(i2);
                                if (C0HZA.LIZ) {
                                    new StringBuilder();
                                    C0HZA.LIZIZ("handlerSendMonitorResponse", O.C("push msg : ", strOptString));
                                }
                                JSONObject jSONObject2 = new JSONObject(strOptString);
                                jSONObject2.put("is_local_push", 1);
                                Intent intent = new Intent("com.ss.android.message");
                                intent.putExtra("message_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                                intent.setPackage(context.getPackageName());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.ali19.mon.LocalPushHelper", "handlerSendMonitorResponse", "java/lang/Throwable", ProfileManager.VERSION);
                                C0HZA.LJFF("handlerSendMonitorResponse", th.getMessage(), th);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.ali19.mon.LocalPushHelper", "handlerSendMonitorResponse", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            C0HZA.LIZJ("handlerSendMonitorResponse", e.getMessage(), e);
        }
    }
}
