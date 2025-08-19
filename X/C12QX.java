package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("hamlet_world_lod_config")
/* renamed from: X.12QX, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12QX {

    @Group(isDefault = true, value = "默认")
    public static final C12R0 LIZ = new C12R0();

    public static C12R0 LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C12R0 c12r0 = LIZ;
        C12R0 c12r02 = (C12R0) settingsManager.getValueSafely("hamlet_world_lod_config", C12R0.class, c12r0);
        if (c12r02 != null) {
            return c12r02;
        }
        return c12r0;
    }
}
