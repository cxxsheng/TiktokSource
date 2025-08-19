package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_jump_outer_settings")
/* renamed from: X.0UQf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776220UQf {

    @Group(isDefault = true, value = "默认值")
    public static final C776210UQe LIZ = new C776210UQe(true);

    public static boolean LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C776210UQe c776210UQe = LIZ;
        C776210UQe c776210UQe2 = (C776210UQe) settingsManager.getValueSafely("search_jump_outer_settings", C776210UQe.class, c776210UQe);
        if (c776210UQe2 != null) {
            c776210UQe = c776210UQe2;
        }
        return c776210UQe.LIZ();
    }
}
