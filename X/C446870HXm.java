package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HXm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446870HXm extends BaseJson {
    public boolean a;
    public String b;
    public boolean c;
    public String d;

    public C446870HXm() {
        this.a = false;
        this.b = null;
        this.c = false;
        this.d = null;
    }

    public final String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "enable_future_depths", this.a);
        add(jSONObject, "target_component", this.b);
        add(jSONObject, "disable_terminate", this.c);
        add(jSONObject, "partner", this.d);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public C446870HXm(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.a = jSONObject.optBoolean("enable_future_depths");
            this.b = jSONObject.optString("target_component");
            this.c = jSONObject.optBoolean("disable_terminate");
            this.d = jSONObject.optString("partner");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.set1.awareness.AwarenessPreLoadDepthsModel", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            C0HTH.LIZJ("AwarenessPreLoadDepthsModel", "error when build AwarenessPreLoadDepthsModel ", th);
            this.a = false;
            this.b = null;
            this.c = false;
            this.d = null;
        }
    }
}
