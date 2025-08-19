package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("poi_btm_checker_config")
/* renamed from: X.0cPO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1014910cPO {
    public static boolean LIZ() {
        C1014920cPP c1014920cPPLIZIZ = LIZIZ();
        if (c1014920cPPLIZIZ != null) {
            return c1014920cPPLIZIZ.LIZLLL();
        }
        return true;
    }

    public static C1014920cPP LIZIZ() {
        return (C1014920cPP) SettingsManager.getInstance().getValueSafely("poi_btm_checker_config", C1014920cPP.class, null);
    }

    public static boolean LIZJ() {
        C1014920cPP c1014920cPPLIZIZ = LIZIZ();
        if (c1014920cPPLIZIZ != null) {
            return c1014920cPPLIZIZ.LJIILL();
        }
        return true;
    }

    public static boolean LIZLLL() {
        C1014920cPP c1014920cPPLIZIZ = LIZIZ();
        if (c1014920cPPLIZIZ != null) {
            return c1014920cPPLIZIZ.LJIILJJIL();
        }
        return true;
    }
}
