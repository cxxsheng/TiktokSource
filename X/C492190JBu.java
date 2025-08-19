package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JBu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C492190JBu {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final long LJI;
    public final C492210JBw LJII;

    public final String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MiPushMessage.KEY_TITLE, this.LIZIZ);
            jSONObject.put(MiPushMessage.KEY_CONTENT, this.LIZJ);
            jSONObject.put("status", this.LIZLLL);
            jSONObject.put("type", this.LJ);
            jSONObject.put("times_type", this.LJFF);
            jSONObject.put("lastUpdateTime", this.LJI);
            C492210JBw c492210JBw = this.LJII;
            if (c492210JBw != null) {
                jSONObject.put("limit", c492210JBw.toString());
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.sub.dat.tem10", "tstr", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable("TemplateMsgInfo", "", e);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public C492190JBu(String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            this.LIZ = str;
            this.LIZIZ = jSONObject.optString(MiPushMessage.KEY_TITLE);
            this.LIZJ = jSONObject.optString(MiPushMessage.KEY_CONTENT);
            this.LIZLLL = jSONObject.optInt("status");
            this.LJ = jSONObject.optInt("type");
            this.LJFF = jSONObject.optInt("times_type");
            this.LJI = jSONObject.optLong("lastUpdateTime", System.currentTimeMillis());
            this.LJII = new C492210JBw(jSONObject.optString("limit"));
        }
    }
}
