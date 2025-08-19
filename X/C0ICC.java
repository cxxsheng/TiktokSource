package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.LogUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ICC, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0ICC {
    public final SharedPreferences LIZ;

    public C0ICC(Context context) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "device_register_oaid_refine", 0);
        this.LIZ = sharedPreferences;
        try {
            LIZ(context, sharedPreferences);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.ba.OaidSp", "<i", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            LogUtils.e(LogUtils.TAG, "OaidSp#constructor", e);
        }
    }

    public static void LIZ(Context context, SharedPreferences sharedPreferences) {
        if (sharedPreferences.getBoolean("migrated", false)) {
            return;
        }
        LogUtils.e(LogUtils.TAG, "OaidSp#migrateDeprecatedSp");
        sharedPreferences.edit().putBoolean("migrated", true).apply();
        SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(context, "device-register-oaid", 0);
        C0ICB c0icb = null;
        if (sharedPreferences2.contains("lastSuccessQueryOaid")) {
            String string = sharedPreferences2.getString("lastSuccessQueryOaid", null);
            Integer numValueOf = Integer.valueOf(sharedPreferences2.getInt("queryHmsTimes", -1));
            if (!TextUtils.isEmpty(string)) {
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    c0icb = new C0ICB(jSONObject.optString("id"), jSONObject.optString("req_id"), Boolean.valueOf(Boolean.parseBoolean(jSONObject.optString("is_track_limited"))), Long.valueOf(C0ICE.LIZLLL(jSONObject.optString("take_ms"))), Long.valueOf(C0ICE.LIZLLL(jSONObject.optString("time"))), numValueOf, Long.valueOf(C0ICE.LIZLLL(jSONObject.optString("hw_id_version_code"))));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dev4.ba.OaidSp", "toOaidModelFromSpHw", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            LogUtils.d(LogUtils.TAG, "OaidSp#migrateDeprecatedSp spHw");
            sharedPreferences2.edit().clear().apply();
        } else {
            SharedPreferences sharedPreferences3 = KevaSpAopHook.getSharedPreferences(context, "device-register-oaid-xiaomi", 0);
            if (sharedPreferences3.contains("lastSuccessQueryOaid")) {
                String string2 = sharedPreferences3.getString("lastSuccessQueryOaid", null);
                Integer numValueOf2 = Integer.valueOf(sharedPreferences3.getInt("queryXiaomiTimes", -1));
                if (!TextUtils.isEmpty(string2)) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(string2);
                        c0icb = new C0ICB(jSONObject2.optString("oaid"), jSONObject2.optString("req_id"), null, Long.valueOf(C0ICE.LIZLLL(jSONObject2.optString("take_ms"))), Long.valueOf(C0ICE.LIZLLL(jSONObject2.optString("last_success_query_oaid_time"))), numValueOf2, null);
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.dev4.ba.OaidSp", "toOaidModelFromSpXm", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                }
                LogUtils.d(LogUtils.TAG, "OaidSp#migrateDeprecatedSp spXm");
            }
            sharedPreferences3.edit().clear().apply();
        }
        LogUtils.d(LogUtils.TAG, "OaidSp#migrateDeprecatedSp oaidModel=" + c0icb);
        if (c0icb != null) {
            sharedPreferences.edit().putString("oaid", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c0icb.LIZ())).apply();
        }
    }
}
