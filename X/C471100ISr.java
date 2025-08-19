package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.experiment.PartSeeConfig;

@SettingsKey("privacy_part_of_visible_config")
/* renamed from: X.0ISr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471100ISr {
    public static final PartSeeConfig LIZ;

    static {
        PartSeeConfig partSeeConfig = new PartSeeConfig(7, 1);
        PartSeeConfig partSeeConfig2 = (PartSeeConfig) SettingsManager.getInstance().getValueSafely("privacy_part_of_visible_config", PartSeeConfig.class, partSeeConfig);
        if (partSeeConfig2 != null) {
            partSeeConfig = partSeeConfig2;
        }
        LIZ = partSeeConfig;
    }
}
