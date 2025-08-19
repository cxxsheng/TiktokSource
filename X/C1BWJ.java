package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.main.screenburn.v3.ScreenInBurnV3Config;

@SettingsKey("setting_screen_in_burn_strategy_v3")
/* renamed from: X.1BWJ, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BWJ {

    @Group(isDefault = true, value = "默认不开启")
    public static final ScreenInBurnV3Config LIZ = new ScreenInBurnV3Config(false, 3, false, false, false, 3, 2, 3, 10, 2, false);
    public static ScreenInBurnV3Config LIZIZ;

    public static ScreenInBurnV3Config LIZ() {
        if (LIZIZ == null) {
            SettingsManager settingsManager = SettingsManager.getInstance();
            ScreenInBurnV3Config screenInBurnV3Config = LIZ;
            ScreenInBurnV3Config screenInBurnV3Config2 = (ScreenInBurnV3Config) settingsManager.getValueSafely("setting_screen_in_burn_strategy_v3", ScreenInBurnV3Config.class, screenInBurnV3Config);
            if (screenInBurnV3Config2 != null) {
                screenInBurnV3Config = screenInBurnV3Config2;
            }
            LIZIZ = screenInBurnV3Config;
        }
        ScreenInBurnV3Config screenInBurnV3Config3 = LIZIZ;
        if (screenInBurnV3Config3 == null) {
            return LIZ;
        }
        return screenInBurnV3Config3;
    }
}
