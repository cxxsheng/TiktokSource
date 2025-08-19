package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.account.TTAccountInit;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0GyN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C437160GyN {
    public static C437160GyN LIZIZ;
    public SharedPreferences LIZ;

    public static C437160GyN LIZIZ() {
        if (LIZIZ == null) {
            synchronized (C437160GyN.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C437160GyN();
                }
            }
        }
        return LIZIZ;
    }

    public static String LIZJ(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return new URL(str).getPath();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.ac.ut.CommonRequestCacheHelper", "gpatfur", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return null;
    }

    public static String LIZLLL(String str, Map map) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        if (map != null && !map.isEmpty()) {
            ArrayList arrayList = new ArrayList(map.keySet());
            Collections.sort(arrayList);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str2 = (String) map.get(it.next());
                if (str2 != null) {
                    sb.append(str2);
                }
            }
        }
        return sb.toString();
    }

    public final String LIZ(String str, Map<String, String> map) {
        Context contextLIZIZ;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.LIZ == null && (contextLIZIZ = TTAccountInit.LIZIZ()) != null) {
            this.LIZ = KevaSpAopHook.getSharedPreferences(contextLIZIZ, "com_bytedance_sdk_account_utils_common_request_cache_helper", 0);
        }
        SharedPreferences sharedPreferences = this.LIZ;
        if (sharedPreferences == null) {
            return null;
        }
        String strLIZLLL = LIZLLL(str, map);
        String string = sharedPreferences.getString(strLIZLLL, "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            if (System.currentTimeMillis() < jSONObject.optLong("expire_timing")) {
                return jSONObject.optString("cache_value", "");
            }
            sharedPreferences.edit().putString(strLIZLLL, "").apply();
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.ut.CommonRequestCacheHelper", "gca", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final void LJ(long j, String str, String str2, Map map) throws JSONException {
        Context contextLIZIZ;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                String strLIZLLL = LIZLLL(str, map);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("expire_timing", j);
                jSONObject.put("cache_value", str2);
                if (this.LIZ == null && (contextLIZIZ = TTAccountInit.LIZIZ()) != null) {
                    this.LIZ = KevaSpAopHook.getSharedPreferences(contextLIZIZ, "com_bytedance_sdk_account_utils_common_request_cache_helper", 0);
                }
                SharedPreferences sharedPreferences = this.LIZ;
                if (sharedPreferences != null && System.currentTimeMillis() < j) {
                    sharedPreferences.edit().putString(strLIZLLL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).apply();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.ac.ut.CommonRequestCacheHelper", "puca", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
