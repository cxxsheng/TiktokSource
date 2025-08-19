package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_ai_double_panel_config")
/* renamed from: X.18C9, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18C9 {

    @Group(isDefault = true, value = "默认打开")
    public static final C18C8 LIZ = new C18C8(1, 1, 1, 1);

    public static boolean LIZ() {
        C18C8 c18c8 = (C18C8) SettingsManager.getInstance().getValueSafely("im_ai_double_panel_config", C18C8.class, LIZ);
        if (c18c8 != null && c18c8.LIZJ() == 1) {
            return true;
        }
        return false;
    }
}
