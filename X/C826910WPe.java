package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WPe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826910WPe {
    public final JSONObject LIZ;
    public JSONObject LIZIZ;

    public C826910WPe() {
        String value = new SettingKey<String>() { // from class: X.0WS2
        }.getValue();
        if (!TextUtils.isEmpty(value)) {
            try {
                JSONObject jSONObject = new JSONObject(value);
                this.LIZ = jSONObject;
                KevaSpAopHook.getSharedPreferences(HostProxy.getHostService().getHostContext().getAppContext(), "sp_gamecp_game_config", 0).edit().putString("gamecp_game_config", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).apply();
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.com.do.gam75", "<i", "org/json/JSONException", ProfileManager.VERSION);
                GameCPLogger.LIZIZ("GameCenterSettings", e.getMessage());
            }
        }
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
            string = KevaSpAopHook.getSharedPreferences(HostProxy.getHostService().getHostContext().getAppContext(), "sp_gamecp_game_config", 0).getString("gamecp_game_config", "");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.com.do.gam75", "gloccaset1", "java/lang/Throwable", ProfileManager.VERSION);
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
