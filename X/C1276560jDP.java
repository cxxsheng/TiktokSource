package X;

import android.content.Context;
import android.os.PowerManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.sysoptimizer.perflock.PerfLockBooster;
import java.util.HashMap;

/* renamed from: X.0jDP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276560jDP extends AbstractC1268480j0N implements PowerManager.OnThermalStatusChangedListener {
    public final Context a;

    @Override // X.InterfaceC1268310j06
    public final String name() {
        return "ADPFThermalScenario";
    }

    public C1276560jDP(Context context) {
        this.a = context;
    }

    @Override // android.os.PowerManager.OnThermalStatusChangedListener
    public final void onThermalStatusChanged(int i) {
        String str;
        if (this.a == null) {
            return;
        }
        C1276600jDT c1276600jDT = (C1276600jDT) ABManager.getInstance().getValueSafely(true, "douyin_thermal_status_perflock_AB", 31744, C1276600jDT.class, null);
        if (c1276600jDT != null && c1276600jDT.LIZ) {
            if (i <= 1) {
                PerfLockBooster.setsGlobalBoostControlLevel(c1276600jDT.LIZIZ);
            } else if (i < 4) {
                PerfLockBooster.setsGlobalBoostControlLevel(c1276600jDT.LIZJ);
            } else {
                PerfLockBooster.setsGlobalBoostControlLevel(c1276600jDT.LIZLLL);
            }
        }
        HashMap map = new HashMap();
        map.put("thermal_status", Integer.valueOf(i));
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 6) {
                            str = "on_thermal_status_none";
                        } else {
                            str = "on_thermal_status_shutdown";
                        }
                    } else {
                        str = "on_thermal_status_critical";
                    }
                } else {
                    str = "on_thermal_status_severe";
                }
            } else {
                str = "on_thermal_status_moderate";
            }
        } else {
            str = "on_thermal_status_light";
        }
        LJJJIL().LJ(str, map);
        onEvent("ADPFThermalScenario", 0, str, map);
    }
}
