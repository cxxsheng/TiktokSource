package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HXp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446900HXp extends BaseJson {
    public boolean a;
    public boolean b;
    public long c;
    public long d;

    public C446900HXp() {
        this.a = false;
        this.b = false;
        this.c = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.d = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    }

    public final String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "enable_send_alive_time", this.a);
        add(jSONObject, "enable_monitor", this.b);
        add(jSONObject, "alive_record_interval", this.c);
        add(jSONObject, "alive_interval_for_monitor", this.d);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public C446900HXp(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.a = jSONObject.optBoolean("enable_send_alive_time");
            this.b = jSONObject.optBoolean("enable_monitor");
            this.c = jSONObject.optLong("alive_record_interval", Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
            this.d = jSONObject.optLong("alive_interval_for_monitor", Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.all.set1.instrumentation.InstrumentationMonitorSettingsModel", "<i", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            this.a = false;
            this.b = false;
            this.c = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
            this.d = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        }
    }
}
