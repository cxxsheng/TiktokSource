package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0H1Z, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H1Z {
    public static volatile C0H1Z LIZJ;
    public long LIZ;
    public String LIZIZ;

    public C0H1Z() {
        this.LIZIZ = "https://developer.open-douyin.com/";
        String string = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "com.tt.miniapp.shared_prefs_prefix_new_sandbox_ext_net", 4).getString("sandbox_apk_url_data", "");
        if (!TextUtils.isEmpty(string)) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                this.LIZIZ = jSONObject.optString("url_for_android", "https://developer.open-douyin.com/");
                this.LIZ = jSONObject.optLong("update_time", System.currentTimeMillis());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.san1.ne.dat.san5", "<i", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
