package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.poi.common.optimization.libra.WPOptimization1Experiment;

@SettingsKey("local_service_opt_settings")
/* renamed from: X.14VF, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14VF {
    public static final C14VF LIZ = new C14VF();

    public static String[] LIZ() {
        String[] strArrLIZIZ;
        C16PF c16pf = (C16PF) WPOptimization1Experiment.LIZIZ.getValue();
        if (c16pf != null && (strArrLIZIZ = c16pf.LIZIZ()) != null) {
            return strArrLIZIZ;
        }
        C16PF c16pf2 = (C16PF) SettingsManager.getInstance().getValueSafely("local_service_opt_settings", C16PF.class, null);
        if (c16pf2 == null) {
            return null;
        }
        return c16pf2.LIZIZ();
    }
}
