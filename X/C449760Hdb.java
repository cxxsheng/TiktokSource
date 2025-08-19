package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hdb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C449760Hdb extends BaseJson {
    public final boolean a;
    public final boolean b;
    public final int c;
    public final int d;
    public final int e;
    public final String f;

    public C449760Hdb() {
    }

    public C449760Hdb(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.a = jSONObject.optBoolean("is_in_background");
            this.b = jSONObject.optBoolean("is_first_process");
            this.c = jSONObject.optInt("battery_available_ratio");
            this.d = jSONObject.optInt("battery_status");
            this.e = jSONObject.optInt("heap_available_ratio");
            this.f = jSONObject.optString("notification_cnt");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.a.sta1.supporter.mo.DeviceFeatureModel", "<i", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final JSONObject LJJ(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("is_in_background");
        add(jSONObject, StringBuilderCache.release(sb), this.a);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("is_first_process");
        add(jSONObject, StringBuilderCache.release(sb2), this.b);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append("battery_available_ratio");
        add(jSONObject, StringBuilderCache.release(sb3), this.c);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(str);
        sb4.append("battery_status");
        add(jSONObject, StringBuilderCache.release(sb4), this.d);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(str);
        sb5.append("heap_available_ratio");
        add(jSONObject, StringBuilderCache.release(sb5), this.e);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(str);
        sb6.append("notification_cnt");
        add(jSONObject, StringBuilderCache.release(sb6), this.f);
        return jSONObject;
    }

    public C449760Hdb(String str, int i, boolean z, int i2, int i3, boolean z2) {
        this.a = z;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = str;
        this.b = z2;
    }
}
