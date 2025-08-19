package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Gz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19516211Gz {
    public JSONObject LIZ;

    public final void LIZ(String str, Object obj) throws JSONException {
        try {
            if (this.LIZ == null) {
                this.LIZ = new JSONObject();
            }
            this.LIZ.put(str, obj);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.in.ut.adl1", "pu", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
