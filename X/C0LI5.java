package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("openplatform_timeline_config")
/* renamed from: X.0LI5, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LI5 {

    @Group(isDefault = true, value = "默认配置")
    public static final C0LI4 LIZ = new C0LI4();

    public static C0LI4 LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C0LI4 c0li4 = LIZ;
        C0LI4 c0li42 = (C0LI4) settingsManager.getValueSafely("openplatform_timeline_config", C0LI4.class, c0li4);
        if (c0li42 != null) {
            return c0li42;
        }
        return c0li4;
    }
}
