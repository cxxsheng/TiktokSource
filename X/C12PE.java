package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("aweme_luna_install_config")
/* renamed from: X.12PE, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12PE {
    public static final C12PV LIZ;

    @Group(isDefault = true)
    public static final C12PV LIZIZ;

    static {
        C12PV c12pv = new C12PV();
        LIZ = c12pv;
        LIZIZ = c12pv;
    }

    public static C12PV LIZ() {
        C12PV c12pv = (C12PV) SettingsManager.getInstance().getValueSafely("aweme_luna_install_config", C12PV.class, LIZIZ);
        if (c12pv == null) {
            return LIZ;
        }
        return c12pv;
    }
}
