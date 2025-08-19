package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0INk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C469730INk implements InterfaceC469210ILk {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final long LJI;

    @Override // X.InterfaceC469210ILk
    public final String toString() throws JSONException {
        JSONObject json = toJson();
        if (json.has("url") && json.has("language_id") && json.has("format") && json.has("sub_id")) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json);
        }
        return null;
    }

    @Override // X.InterfaceC469210ILk
    public final JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", this.LIZIZ);
            jSONObject.put("language_id", this.LIZ);
            jSONObject.put("format", this.LIZJ);
            jSONObject.put("language", this.LJ);
            jSONObject.put("id", this.LJFF);
            jSONObject.put("expire", this.LJI);
            jSONObject.put("sub_id", this.LIZLLL);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.sub29", "tj", "org/json/JSONException", ProfileManager.VERSION);
            TTVideoEngineLog.d(e);
            return jSONObject;
        }
    }

    public C469730INk(JSONObject jSONObject) {
        this.LIZIZ = jSONObject.optString("url");
        this.LIZ = jSONObject.optInt("language_id");
        this.LIZJ = jSONObject.optString("format");
        this.LJ = jSONObject.optString("language");
        this.LJFF = jSONObject.optInt("id");
        this.LJI = jSONObject.optLong("expire");
        this.LIZLLL = jSONObject.optInt("sub_id");
    }
}
