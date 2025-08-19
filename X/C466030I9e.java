package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I9e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C466030I9e implements Cloneable {
    public String a = "";
    public String b = "";
    public String c;
    public String d;
    public String e;
    public String f;

    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final C466030I9e clone() {
        try {
            return (C466030I9e) super.clone();
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.InstallInfo", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            C0I9Q.LIZJ("clone error", e);
            return null;
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{d='");
        sb.append(this.a);
        sb.append('\'');
        sb.append(", i='");
        sb.append(this.b);
        sb.append('\'');
        sb.append(", o='");
        sb.append(this.c);
        sb.append('\'');
        sb.append(", c='");
        sb.append(this.d);
        sb.append('\'');
        sb.append(", s='");
        sb.append(this.e);
        sb.append('\'');
        sb.append(", eDid='");
        sb.append((String) null);
        sb.append('\'');
        sb.append(", eIid='");
        sb.append((String) null);
        sb.append('\'');
        sb.append(", e='");
        sb.append(this.f);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static C466030I9e LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            C466030I9e c466030I9e = new C466030I9e();
            c466030I9e.a = jSONObject.optString("did", "");
            c466030I9e.b = jSONObject.optString("iid", "");
            c466030I9e.c = jSONObject.optString("openudid", "");
            c466030I9e.d = jSONObject.optString("cliend_udid", "");
            c466030I9e.e = jSONObject.optString("ssid", "");
            c466030I9e.e = jSONObject.optString("eDid", "");
            c466030I9e.e = jSONObject.optString("eIid", "");
            c466030I9e.f = jSONObject.optString("egdi", "");
            C0I9Q.LIZ("aaa# parse install info " + c466030I9e);
            return c466030I9e;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.InstallInfo", "pa", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
