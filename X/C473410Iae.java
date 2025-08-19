package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Iae, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C473410Iae {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", this.LIZ);
            jSONObject.put("startTime", this.LIZIZ);
            if (!TextUtils.isEmpty(this.LIZJ)) {
                jSONObject.put("root", this.LIZJ);
            }
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.deb.per57", "tjson", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("PerformanceService", e);
            return null;
        }
    }

    public C473410Iae(String str, long j, String str2) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = str2;
    }
}
