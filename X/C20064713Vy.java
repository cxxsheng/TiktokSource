package X;

import com.bytedance.unitm.api.IThermalStatusDetailListener;
import com.bytedance.unitm.api.ThermalStatus;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.13Vy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20064713Vy implements IThermalStatusDetailListener {
    public int LIZ = -2;
    public final /* synthetic */ C20064613Vx LIZIZ;

    @Override // com.bytedance.unitm.api.IThermalStatusDetailListener
    public final String getDescription() {
        return "thermal_logger";
    }

    public C20064713Vy(C20064613Vx c20064613Vx) {
        this.LIZIZ = c20064613Vx;
    }

    @Override // com.bytedance.unitm.api.IThermalStatusDetailListener
    public final void onThermalStatusChanged(final ThermalStatus thermalStatus) {
        if (thermalStatus != null) {
            post(new Runnable() { // from class: X.13Vz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ThermalStatus thermalStatus2 = thermalStatus;
                    int i = thermalStatus2.oemStatus;
                    C20064713Vy c20064713Vy = this.b;
                    if (i != c20064713Vy.LIZ) {
                        c20064713Vy.LIZ = i;
                        C20064613Vx c20064613Vx = c20064713Vy.LIZIZ;
                        c20064613Vx.getClass();
                        C1289540jYL c1289540jYL = new C1289540jYL();
                        c1289540jYL.LIZ(Float.valueOf(thermalStatus2.batteryTemp), "battery_temp");
                        c1289540jYL.LIZ(Float.valueOf(thermalStatus2.borderTemp), "border_temp");
                        c1289540jYL.LIZ(Integer.valueOf(thermalStatus2.batteryStatus), "battery_thermal_status");
                        c1289540jYL.LIZ(Integer.valueOf(thermalStatus2.oemStatus), "oem_thermal_status");
                        c1289540jYL.LIZIZ("activity", c20064613Vx.LIZJ);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("prf_thermal_sample_report", c1289540jYL.LIZJ(), "com.ss.android.ugc.aweme.power.applog.ThermalLogger", "com.ss.android.ugc.aweme.power.applog.ThermalLogger", "sendAppLog", "(Lcom/bytedance/unitm/api/ThermalStatus;)V", "0");
                    }
                }
            });
        }
    }
}
