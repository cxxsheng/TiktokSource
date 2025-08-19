package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.familiar.setting.PrivacyMapConfig;
import com.ss.android.ugc.aweme.service.IABParcelWrapperService;

@SettingsKey("privacy_map_config")
/* renamed from: X.112O, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C112O {
    public static final C112O LIZ = new C112O();

    @Group
    public static final PrivacyMapConfig LIZIZ;
    public static final PrivacyMapConfig LIZJ;

    static {
        PrivacyMapConfig privacyMapConfig = new PrivacyMapConfig(false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
        LIZIZ = privacyMapConfig;
        IABParcelWrapperService.LIZ.getClass();
        PrivacyMapConfig privacyMapConfig2 = (PrivacyMapConfig) C887703Se.LIZ().LIZIZ(true, C112O.class, PrivacyMapConfig.class, privacyMapConfig);
        if (privacyMapConfig2 != null || (privacyMapConfig2 = (PrivacyMapConfig) SettingsManager.getInstance().getValueSafely("privacy_map_config", PrivacyMapConfig.class, privacyMapConfig)) != null) {
            privacyMapConfig = privacyMapConfig2;
        }
        LIZJ = privacyMapConfig;
    }
}
