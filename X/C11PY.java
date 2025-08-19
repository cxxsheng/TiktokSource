package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.ttsetting.TTSettingDataManager;
import com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallback;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import org.json.JSONObject;

/* renamed from: X.11PY, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11PY {
    public JSONObject LIZ;
    public JSONObject LIZIZ;

    public C11PY() {
        TTSettingDataManager.INSTANCE.registerTTSettingDataJSONObjectCallback(new TTSettingJSONObjectCallback() { // from class: X.11PZ
            @Override // com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallback
            public final void onFailed(Throwable th) {
            }

            @Override // com.bytedance.ies.ugc.aweme.ttsetting.TTSettingJSONObjectCallback
            public final void onSuccess(JSONObject jSONObject) {
                JSONObject jSONObjectOptJSONObject;
                if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("aweme_game_config")) != null) {
                    C11PY c11py = this.LIZ;
                    c11py.LIZ = jSONObjectOptJSONObject;
                    c11py.getClass();
                    KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "sp_aweme_game_config", 0).edit().putString("aweme_game_config", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)).apply();
                }
            }
        });
    }

    public final JSONObject LIZ() {
        JSONObject jSONObject;
        String string;
        JSONObject jSONObject2 = this.LIZ;
        if (jSONObject2 != null) {
            return jSONObject2;
        }
        JSONObject jSONObject3 = this.LIZIZ;
        if (jSONObject3 != null) {
            return jSONObject3;
        }
        try {
            string = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "sp_aweme_game_config", 0).getString("aweme_game_config", "");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.gam75", "gloccaset1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (!TextUtils.isEmpty(string)) {
            jSONObject = new JSONObject(string);
        } else {
            jSONObject = new JSONObject();
        }
        this.LIZIZ = jSONObject;
        return jSONObject;
    }
}
