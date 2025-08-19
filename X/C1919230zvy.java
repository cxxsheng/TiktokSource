package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("openplatform_auth_opt_config")
/* renamed from: X.0zvy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919230zvy {

    @Group(isDefault = true, value = "默认配置")
    public static final C1919240zvz LIZ = new C1919240zvz();

    public static C1919240zvz LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1919240zvz c1919240zvz = LIZ;
        C1919240zvz c1919240zvz2 = (C1919240zvz) settingsManager.getValueSafely("openplatform_auth_opt_config", C1919240zvz.class, c1919240zvz);
        if (c1919240zvz2 != null) {
            return c1919240zvz2;
        }
        return c1919240zvz;
    }
}
