package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("studio_flash_configs")
/* renamed from: X.0Qw6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C690550Qw6 {

    @Group("默认")
    public static final C1IWO LIZ = new C1IWO();

    public static C1IWO LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1IWO c1iwo = LIZ;
        C1IWO c1iwo2 = (C1IWO) settingsManager.getValueSafely("studio_flash_configs", C1IWO.class, c1iwo);
        if (c1iwo2 != null) {
            return c1iwo2;
        }
        return c1iwo;
    }
}
