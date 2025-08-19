package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JBw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C492210JBw {
    public final int LIZ;
    public final int LIZIZ;

    public final String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("max_count", this.LIZ);
            jSONObject.put("time_unit", this.LIZIZ);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.sub.dat.tem12", "tstr", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable("TemplateMsgLimitInfo", "", e);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public C492210JBw(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.LIZ = jSONObject.optInt("max_count");
            this.LIZIZ = jSONObject.optInt("time_unit");
        }
    }

    public C492210JBw(String str) {
        JSONObject jSONObjectLIZ;
        if (!TextUtils.isEmpty(str) && (jSONObjectLIZ = new C477550IhK(str).LIZ()) != null) {
            this.LIZ = jSONObjectLIZ.optInt("max_count");
            this.LIZIZ = jSONObjectLIZ.optInt("time_unit");
        }
    }
}
