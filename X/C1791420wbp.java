package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("openplatform_union_bdp_auth_config")
/* renamed from: X.0wbp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1791420wbp {

    @Group
    public static final C1791460wbt LIZ = new C1791460wbt();

    public static C1791460wbt LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1791460wbt c1791460wbt = LIZ;
        C1791460wbt c1791460wbt2 = (C1791460wbt) settingsManager.getValueSafely("openplatform_union_bdp_auth_config", C1791460wbt.class, c1791460wbt);
        if (c1791460wbt2 != null) {
            return c1791460wbt2;
        }
        return c1791460wbt;
    }
}
