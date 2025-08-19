package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("shake_share_aweme_config")
/* renamed from: X.0W6H, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W6H {

    @Group
    public static final C1361010lPc LIZ = new C1361010lPc();

    public static String LIZ() {
        String strLJIIZILJ = LIZIZ().LJIIZILJ();
        if (strLJIIZILJ != null && strLJIIZILJ.length() > 0) {
            return strLJIIZILJ;
        }
        return "抖一抖面对面分享视频";
    }

    public static final C1361010lPc LIZIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1361010lPc c1361010lPc = LIZ;
        C1361010lPc c1361010lPc2 = (C1361010lPc) settingsManager.getValueSafely("shake_share_aweme_config", C1361010lPc.class, c1361010lPc);
        if (c1361010lPc2 != null) {
            return c1361010lPc2;
        }
        return c1361010lPc;
    }
}
