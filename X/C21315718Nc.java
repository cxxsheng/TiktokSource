package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.compliance_protection_business_api.common.settings.TeenNotLoginPersonalRecommendConfig;

@SettingsKey("need_not_login_recommend_params")
/* renamed from: X.18Nc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21315718Nc {

    @Group
    public static final TeenNotLoginPersonalRecommendConfig LIZ = new TeenNotLoginPersonalRecommendConfig();

    public static TeenNotLoginPersonalRecommendConfig LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        TeenNotLoginPersonalRecommendConfig teenNotLoginPersonalRecommendConfig = LIZ;
        TeenNotLoginPersonalRecommendConfig teenNotLoginPersonalRecommendConfig2 = (TeenNotLoginPersonalRecommendConfig) settingsManager.getValueSafely("need_not_login_recommend_params", TeenNotLoginPersonalRecommendConfig.class, teenNotLoginPersonalRecommendConfig);
        if (teenNotLoginPersonalRecommendConfig2 != null) {
            return teenNotLoginPersonalRecommendConfig2;
        }
        return teenNotLoginPersonalRecommendConfig;
    }
}
