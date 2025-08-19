package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("bdp_subscribe_message_config")
/* renamed from: X.05ie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1471305ie {

    @Group(isDefault = true, value = "默认配置")
    public static final C1471405if LIZ = new C1471405if();

    public static C1471405if LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1471405if c1471405if = LIZ;
        C1471405if c1471405if2 = (C1471405if) settingsManager.getValueSafely("bdp_subscribe_message_config", C1471405if.class, c1471405if);
        if (c1471405if2 != null) {
            return c1471405if2;
        }
        return c1471405if;
    }
}
