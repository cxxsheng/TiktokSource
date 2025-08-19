package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.rifle.settings.RifleSettingManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0pT0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1516870pT0 extends JSONObject {
    public abstract String LIZ();

    public void LIZIZ() {
        C453280HjH c453280HjH = RifleSettingManager.LIZJ;
        C1541010q5w c1541010q5wLIZ = C453280HjH.LIZ().LIZ();
        if (c1541010q5wLIZ != null && c1541010q5wLIZ.LJI()) {
            try {
                String strLIZ = LIZ();
                put("params_for_special", "rifle_hybrid");
                IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
                if (iHostContextDepend != null && iHostContextDepend.isDebuggable()) {
                    String.valueOf(this);
                    C0KZV.LIZ("RifleMonitor");
                }
                IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
                if (iAppLogDepend != null) {
                    iAppLogDepend.onEventV3Json(O.C("rifle_hybrid_", strLIZ), this);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.mon.AbsRifleMonitorModel", "sentappl", "java/lang/Throwable", ProfileManager.VERSION);
                th.getMessage();
                C0KZV.LIZ("RifleMonitor");
            }
        }
    }
}
