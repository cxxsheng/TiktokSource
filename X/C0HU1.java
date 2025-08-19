package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("hamlet_world_screenshot_config")
/* renamed from: X.0HU1, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HU1 {

    @Group(isDefault = true, value = "默认")
    public static final C0HU2 LIZ = new C0HU2();

    public static C0HU2 LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C0HU2 c0hu2 = LIZ;
        C0HU2 c0hu22 = (C0HU2) settingsManager.getValueSafely("hamlet_world_screenshot_config", C0HU2.class, c0hu2);
        if (c0hu22 != null) {
            return c0hu22;
        }
        return c0hu2;
    }
}
