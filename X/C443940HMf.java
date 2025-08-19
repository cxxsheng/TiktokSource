package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HMf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443940HMf {
    public String LIZIZ;
    public long LJI;
    public String LIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public int LJ = -1;
    public String LJFF = "";

    public final String toString() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZ());
    }

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tk", this.LIZ).put("vd", this.LIZLLL).put("cr", this.LIZJ).put("err", this.LIZIZ).put("sl", this.LJ).put("pr", this.LJFF);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ad.com.uaid.identity.UAIDResult", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public C443940HMf(String str) {
        this.LIZIZ = str;
    }
}
