package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("skylight_bubble_width_config")
/* renamed from: X.0yDC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853030yDC {

    @Group
    public static final C1853000yD9 LIZ = new C1853000yD9(true, 76, 3);

    public static C1853000yD9 LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1853000yD9 c1853000yD9 = LIZ;
        C1853000yD9 c1853000yD92 = (C1853000yD9) settingsManager.getValueSafely("skylight_bubble_width_config", C1853000yD9.class, c1853000yD9);
        if (c1853000yD92 != null) {
            return c1853000yD92;
        }
        return c1853000yD9;
    }
}
