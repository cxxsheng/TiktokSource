package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.commerce.service.models.MallTabIconConfig;
import com.ss.android.ugc.aweme.service.IABParcelWrapperService;

@SettingsKey("ecom_mall_icon_config")
/* renamed from: X.0zz1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1921120zz1 {
    public static final C1921120zz1 LIZ = new C1921120zz1();
    public static final MallTabIconConfig LIZIZ;

    static {
        IABParcelWrapperService.LIZ.getClass();
        MallTabIconConfig mallTabIconConfig = (MallTabIconConfig) C887703Se.LIZ().LIZIZ(true, C1921120zz1.class, MallTabIconConfig.class, null);
        if (mallTabIconConfig == null) {
            mallTabIconConfig = (MallTabIconConfig) SettingsManager.getInstance().getValueSafely("ecom_mall_icon_config", MallTabIconConfig.class, null);
        }
        LIZIZ = mallTabIconConfig;
    }
}
