package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hao, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C448030Hao extends BaseJson {
    public boolean a;
    public boolean b;

    public C448030Hao() {
        this.a = false;
        this.b = false;
    }

    public final String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "callback_msg_arrive", this.a);
        add(jSONObject, "callback_msg_click", this.b);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public C448030Hao(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.a = jSONObject.optBoolean("callback_msg_arrive", false);
            this.b = jSONObject.optBoolean("callback_msg_click", false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.set1.ms.cal1.MsgCallbackSettingsModel", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            this.a = false;
            this.b = false;
        }
    }
}
