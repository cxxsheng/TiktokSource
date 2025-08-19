package X;

import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;

/* renamed from: X.02YS, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02YS {
    public static int LIZ() {
        Object value;
        Object value2;
        Object hostSettings = 10;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ies_comment_survey_v2", hostSettings, false)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ies_comment_survey_v2", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ies_comment_survey_v2", hostSettings, false)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }
}
