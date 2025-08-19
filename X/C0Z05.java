package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("ec_search_delete_card_config")
/* renamed from: X.0Z05, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z05 {

    @Group(isDefault = true)
    public static final C0Z06 LIZ;

    static {
        C0Z06 c0z06 = new C0Z06(true, true, true);
        LIZ = c0z06;
        SettingsManager.getInstance().getValueSafely("ec_search_delete_card_config", C0Z06.class, c0z06);
    }

    @JvmStatic
    public static final C0Z06 LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C0Z06 c0z06 = LIZ;
        C0Z06 c0z062 = (C0Z06) settingsManager.getValueSafely("ec_search_delete_card_config", C0Z06.class, c0z06);
        if (c0z062 != null) {
            return c0z062;
        }
        return c0z06;
    }
}
