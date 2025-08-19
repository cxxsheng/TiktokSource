package X;

import com.ss.android.ugc.route_monitor.api.RouteResult;
import com.ss.android.ugc.route_monitor.utils.Logger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ibG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252910ibG extends AbstractC1253570icK {
    public static final C1252910ibG LJ = new C1252910ibG();

    @Override // X.AbstractC1253570icK
    public final String LIZLLL() {
        return "route_monitor_result";
    }

    @Override // X.AbstractC1253570icK
    public final String LJ() {
        return "route_monitor_result_data";
    }

    @Override // X.AbstractC1253570icK
    public final JSONObject LIZ(JSONObject jSONObject) throws JSONException {
        super.LIZ(jSONObject);
        AbstractC1253570icK.LJIIIIZZ(jSONObject);
        return jSONObject;
    }

    @Override // X.AbstractC1253570icK
    public final void LJIIJ(Throwable th) {
        Logger.LIZJ.i("RouteMonitorDataReporter", "saveDataToLocal() called");
        super.LJIIJ(th);
    }

    @Override // X.AbstractC1253570icK
    public final boolean LIZIZ(JSONObject jSONObject) {
        boolean z;
        int iOptInt = jSONObject.optInt("route_result_code", -1);
        RouteResult.Companion.getClass();
        if (10001 <= iOptInt && 10009 >= iOptInt) {
            z = true;
        } else {
            z = false;
        }
        if (!Intrinsics.areEqual(jSONObject.optString("route_monitor_mode"), "PendingMonitorMode") || !z) {
            return true;
        }
        return false;
    }
}
