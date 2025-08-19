package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("hamlet_world_common_config")
/* renamed from: X.12QM, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12QM {

    @Group(isDefault = true, value = "默认")
    public static final C12QY LIZ = new C12QY();

    public static C12QY LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C12QY c12qy = LIZ;
        C12QY c12qy2 = (C12QY) settingsManager.getValueSafely("hamlet_world_common_config", C12QY.class, c12qy);
        if (c12qy2 != null) {
            return c12qy2;
        }
        return c12qy;
    }
}
