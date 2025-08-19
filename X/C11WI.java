package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11WI, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11WI {
    public static final /* synthetic */ int LJII = 0;
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("downloadId", Long.valueOf(this.LIZ));
            jSONObject.putOpt("adId", Long.valueOf(this.LIZIZ));
            jSONObject.putOpt("extValue", Long.valueOf(this.LIZJ));
            jSONObject.putOpt("packageName", this.LIZLLL);
            jSONObject.putOpt("appName", this.LJ);
            jSONObject.putOpt("logExtra", this.LJFF);
            jSONObject.putOpt("fileName", this.LJI);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.api.mo.DelayInstallModel", "tj", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public C11WI(C11WK c11wk) {
        this.LIZ = c11wk.LIZ;
        this.LIZIZ = c11wk.LIZIZ;
        this.LIZJ = c11wk.LIZJ;
        this.LIZLLL = c11wk.LIZLLL;
        this.LJ = c11wk.LJ;
        this.LJFF = c11wk.LJFF;
        this.LJI = c11wk.LJI;
    }
}
