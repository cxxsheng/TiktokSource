package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.flashmob.FlashMobSettingsModel;

@SettingsKey("studio_flash_configs_feed")
/* renamed from: X.0Sxv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C742640Sxv {

    @Group("默认")
    public static final FlashMobSettingsModel LIZ = new FlashMobSettingsModel();

    public static FlashMobSettingsModel LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        FlashMobSettingsModel flashMobSettingsModel = LIZ;
        FlashMobSettingsModel flashMobSettingsModel2 = (FlashMobSettingsModel) settingsManager.getValueSafely("studio_flash_configs_feed", FlashMobSettingsModel.class, flashMobSettingsModel);
        if (flashMobSettingsModel2 != null) {
            return flashMobSettingsModel2;
        }
        return flashMobSettingsModel;
    }
}
