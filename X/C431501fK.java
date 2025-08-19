package X;

import com.bytedance.android.marketing.sdk.impl.data.ECMarketingConfigData;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("ec_marketing_config")
/* renamed from: X.01fK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C431501fK {
    public static ECMarketingConfigData LIZ() {
        return (ECMarketingConfigData) SettingsManager.getInstance().getValueSafely("ec_marketing_config", ECMarketingConfigData.class, null);
    }
}
