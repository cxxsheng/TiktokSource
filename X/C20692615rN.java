package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("share_profile_link_snack_bar_config")
/* renamed from: X.15rN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20692615rN {

    @Group(isDefault = true, value = "默认值")
    public static final C20692715rO LIZ = new C20692715rO("快捷分享主页链接给朋友", "复制链接", 5000);

    public static C20692715rO LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C20692715rO c20692715rO = LIZ;
        C20692715rO c20692715rO2 = (C20692715rO) settingsManager.getValueSafely("share_profile_link_snack_bar_config", C20692715rO.class, c20692715rO);
        if (c20692715rO2 != null) {
            return c20692715rO2;
        }
        return c20692715rO;
    }
}
