package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.flashmob.FlashMobRedPocketSettingsModel;

@SettingsKey("studio_flash_red_pocket_configs")
/* renamed from: X.0kp3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338340kp3 {

    @Group("默认")
    public static final FlashMobRedPocketSettingsModel LIZ = new FlashMobRedPocketSettingsModel();

    public static FlashMobRedPocketSettingsModel LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        FlashMobRedPocketSettingsModel flashMobRedPocketSettingsModel = LIZ;
        FlashMobRedPocketSettingsModel flashMobRedPocketSettingsModel2 = (FlashMobRedPocketSettingsModel) settingsManager.getValueSafely("studio_flash_red_pocket_configs", FlashMobRedPocketSettingsModel.class, flashMobRedPocketSettingsModel);
        if (flashMobRedPocketSettingsModel2 != null) {
            return flashMobRedPocketSettingsModel2;
        }
        return flashMobRedPocketSettingsModel;
    }
}
