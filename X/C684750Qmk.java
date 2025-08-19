package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("aweme_luna_session_install_config")
/* renamed from: X.0Qmk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C684750Qmk {
    public static final C12PA LIZ;

    @Group(isDefault = true)
    public static final C12PA LIZIZ;

    static {
        C12PA c12pa = new C12PA();
        LIZ = c12pa;
        LIZIZ = c12pa;
    }

    public static C12PA LIZ() {
        C12PA c12pa = (C12PA) SettingsManager.getInstance().getValueSafely("aweme_luna_session_install_config", C12PA.class, LIZIZ);
        if (c12pa == null) {
            return LIZ;
        }
        return c12pa;
    }
}
