package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("life_service_biz_code")
/* renamed from: X.0olk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1490050olk {

    @Group(isDefault = true)
    public static final C1490520omV LIZ;

    static {
        C1490520omV c1490520omV = new C1490520omV("");
        c1490520omV.LIZJ(Boolean.FALSE);
        LIZ = c1490520omV;
    }

    public static boolean LIZ() {
        C1490520omV c1490520omV = (C1490520omV) SettingsManager.getInstance().getValueSafely("life_service_biz_code", C1490520omV.class, LIZ);
        if (c1490520omV == null) {
            c1490520omV = new C1490520omV("");
        }
        Boolean boolLIZ = c1490520omV.LIZ();
        if (boolLIZ != null) {
            return boolLIZ.booleanValue();
        }
        return false;
    }

    public static long LIZIZ() {
        C1490520omV c1490520omV = (C1490520omV) SettingsManager.getInstance().getValueSafely("life_service_biz_code", C1490520omV.class, LIZ);
        if (c1490520omV == null) {
            c1490520omV = new C1490520omV("");
        }
        Long lLIZIZ = c1490520omV.LIZIZ();
        if (lLIZIZ != null) {
            return lLIZIZ.longValue();
        }
        return 500L;
    }
}
