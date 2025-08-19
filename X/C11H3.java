package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11H3, reason: invalid class name */
/* loaded from: classes35.dex */
public class C11H3 {
    public JSONObject LIZ;

    public final JSONObject LIZ() {
        if (this.LIZ == null) {
            this.LIZ = new JSONObject();
        }
        return this.LIZ;
    }

    public final void LIZIZ(String str, Object obj) throws JSONException {
        try {
            LIZ().put(str, obj);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.adl1", "pu", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
