package X;

import com.ss.android.ugc.route_monitor.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0icJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1253560icJ extends AbstractC1253570icK {
    public static final C1253560icJ LJ = new C1253560icJ();

    @Override // X.AbstractC1253570icK
    public final String LIZLLL() {
        return "route_back_monitor_result";
    }

    @Override // X.AbstractC1253570icK
    public final String LJ() {
        return "route_out_monitor_result_data";
    }

    @Override // X.AbstractC1253570icK
    public final void LJIIJ(Throwable th) {
        Logger.LIZJ.i("RouteOutMonitorDataReporter", "saveDataToLocal() called");
        super.LJIIJ(th);
    }

    @Override // X.AbstractC1253570icK
    public final JSONObject LIZ(JSONObject jSONObject) throws JSONException {
        if (jSONObject.optLong("back_cost_time", -1L) == -1) {
            jSONObject.put("back_cost_time", System.currentTimeMillis() - jSONObject.optLong("invoke_timestamp", 0L));
        }
        JSONObject jSONObjectLIZ = new C1253610icO(jSONObject).LIZ();
        super.LIZ(jSONObjectLIZ);
        AbstractC1253570icK.LJIIIIZZ(jSONObjectLIZ);
        return jSONObjectLIZ;
    }
}
