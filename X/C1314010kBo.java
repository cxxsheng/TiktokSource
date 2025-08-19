package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("openplatform_auth_annie_config")
/* renamed from: X.0kBo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1314010kBo {

    @Group(isDefault = true, value = "默认配置")
    public static final C1314190kC6 LIZ = new C1314190kC6();

    public static C1314190kC6 LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1314190kC6 c1314190kC6 = LIZ;
        C1314190kC6 c1314190kC62 = (C1314190kC6) settingsManager.getValueSafely("openplatform_auth_annie_config", C1314190kC6.class, c1314190kC6);
        if (c1314190kC62 != null) {
            return c1314190kC62;
        }
        return c1314190kC6;
    }
}
