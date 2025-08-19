package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Iqt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C483480Iqt {
    public static void LIZ(Context context, String str, String str2, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("session", str2);
            jSONObject.put("expiredTime", j);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.uti.StorageUtil", "saveSession", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.e("StorageUtil", e);
        }
        C0JRY.LIZIZ(context, "TmaExpansionSession").edit().putString(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).commit();
    }
}
