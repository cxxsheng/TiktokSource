package X;

import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;

/* renamed from: X.02YP, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02YP {
    public static boolean LIZ() {
        Object value;
        Object value2;
        Object hostSettings = 1;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_comment_list_refresh_way_fallback", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ec_comment_list_refresh_way_fallback", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_comment_list_refresh_way_fallback", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        if (((Number) hostSettings).intValue() == 1) {
            return true;
        }
        return false;
    }
}
