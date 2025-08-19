package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.basic.experiment.setting.Config;

@SettingsKey("offline_card_expiration_time_setting")
/* renamed from: X.0Ueu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781810Ueu {
    public static final Config LIZ;

    static {
        Config config = new Config(1800L);
        Config config2 = (Config) SettingsManager.getInstance().getValueSafely("offline_card_expiration_time_setting", Config.class, config);
        if (config2 != null) {
            config = config2;
        }
        LIZ = config;
    }
}
