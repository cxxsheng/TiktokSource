package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jNv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1283080jNv implements InterfaceC1283950jPK {
    public JSONObject LIZ;

    public abstract JSONObject LIZIZ();

    public abstract JSONObject LIZJ();

    public abstract JSONObject LIZLLL();

    public abstract String LJ();

    @Override // X.InterfaceC1283950jPK
    public final String getLogType() {
        return "performance_monitor";
    }

    public JSONObject LIZ() {
        return new JSONObject();
    }

    @Override // X.InterfaceC1283950jPK
    public final JSONObject toJsonObject() throws JSONException {
        try {
            if (this.LIZ == null) {
                this.LIZ = LIZ();
            }
            this.LIZ.put("log_type", "performance_monitor");
            this.LIZ.put("service", LJ());
            JSONObject jSONObjectLIZJ = LIZJ();
            if (!C1267400iyd.LIZJ(jSONObjectLIZJ)) {
                this.LIZ.put("extra_values", jSONObjectLIZJ);
            }
            JSONObject jSONObjectLIZIZ = LIZIZ();
            if (!C1267400iyd.LIZJ(jSONObjectLIZIZ)) {
                this.LIZ.put("extra_status", jSONObjectLIZIZ);
            }
            JSONObject jSONObjectLIZLLL = LIZLLL();
            if (!C1267400iyd.LIZJ(jSONObjectLIZLLL)) {
                this.LIZ.put("filters", jSONObjectLIZLLL);
            }
            return this.LIZ;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.per1.ba.mo.PerfBaseEvent", "tjob", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }
}
