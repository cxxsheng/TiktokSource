package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0J1I, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J1I {
    public static void LIZ(BdpAppContext bdpAppContext, Context context, String str, String str2) throws JSONException {
        try {
            SharedPreferences sharedPreferencesLIZIZ = C0JRY.LIZIZ(context, "minigame_suffix_meta");
            JSONObject jSONObject = new JSONObject(sharedPreferencesLIZIZ.getString(str, ""));
            jSONObject.remove(str2);
            sharedPreferencesLIZIZ.edit().putString(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).apply();
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.suf.suf1", "rempro1", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.e("SuffixMetaStorage", e);
            String stackTraceString = Log.getStackTraceString(e);
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errorMsg", stackTraceString);
                jSONObject2.put("propertyName", str2);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.mi.me.m.suf.suf2", "remcapro1fa", "org/json/JSONException", ProfileManager.VERSION);
                AppBrandLogger.e("SuffixMetaMonitor", e2);
            }
            C0J1K.LIZ(bdpAppContext, 1002, jSONObject2);
        }
    }

    public static void LIZIZ(BdpAppContext bdpAppContext, Context context, String str, String str2) throws JSONException {
        try {
            SharedPreferences sharedPreferencesLIZIZ = C0JRY.LIZIZ(context, "minigame_suffix_meta");
            if (sharedPreferencesLIZIZ != null) {
                sharedPreferencesLIZIZ.edit().putString(str, str2).apply();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.suf.suf1", "sasufmet1", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("SuffixMetaStorage", e);
            String stackTraceString = Log.getStackTraceString(e);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errorMsg", stackTraceString);
                jSONObject.put("originData", str2);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.mi.me.m.suf.suf2", "sasufmet1fa", "org/json/JSONException", ProfileManager.VERSION);
                AppBrandLogger.e("SuffixMetaMonitor", e2);
            }
            C0J1K.LIZ(bdpAppContext, 1001, jSONObject);
        }
    }
}
