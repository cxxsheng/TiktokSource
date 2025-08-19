package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("poi_tempo_settings")
/* renamed from: X.01LP, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01LP {
    public static String[] LIZ() {
        String[] strArrLIZ;
        C01LO c01lo = (C01LO) SettingsManager.getInstance().getValueSafely("poi_tempo_settings", C01LO.class, null);
        if (c01lo != null && (strArrLIZ = c01lo.LIZ()) != null) {
            return strArrLIZ;
        }
        return new String[0];
    }
}
