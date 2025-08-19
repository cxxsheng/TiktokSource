package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.poi.common.optimization.libra.EnableGeckoRequestVersionExperiment;
import java.util.ArrayList;
import java.util.List;

@SettingsKey("local_service_read_custom_version_setting")
/* renamed from: X.087H, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C087H {
    public static final C087H LIZ = new C087H();

    public static boolean LIZ() {
        Boolean boolLIZIZ;
        Boolean boolLIZIZ2;
        C087G c087g = (C087G) EnableGeckoRequestVersionExperiment.LIZIZ.getValue();
        if (c087g != null && (boolLIZIZ2 = c087g.LIZIZ()) != null && boolLIZIZ2.booleanValue()) {
            return true;
        }
        C087G c087g2 = (C087G) SettingsManager.getInstance().getValueSafely("local_service_read_custom_version_setting", C087G.class, null);
        if (c087g2 == null || (boolLIZIZ = c087g2.LIZIZ()) == null) {
            return false;
        }
        return boolLIZIZ.booleanValue();
    }

    public static List LIZIZ() {
        C087G c087g;
        C087I[] c087iArrLIZ;
        ArrayList arrayList = new ArrayList();
        C087G c087g2 = (C087G) EnableGeckoRequestVersionExperiment.LIZIZ.getValue();
        if (((c087g2 != null && (c087iArrLIZ = c087g2.LIZ()) != null) || ((c087g = (C087G) SettingsManager.getInstance().getValueSafely("local_service_read_custom_version_setting", C087G.class, null)) != null && (c087iArrLIZ = c087g.LIZ()) != null)) && c087iArrLIZ.length != 0) {
            for (C087I c087i : c087iArrLIZ) {
                if (c087i != null && c087i.LIZIZ().length() > 0) {
                    arrayList.add(c087i);
                }
            }
        }
        return arrayList;
    }
}
