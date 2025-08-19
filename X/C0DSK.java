package X;

import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;

/* renamed from: X.0DSK, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DSK {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZLLL() {
        if (C359080Dvj.LJ() == 2) {
            return true;
        }
        return false;
    }

    public static boolean LIZ() {
        if (C359080Dvj.LJ() != 1 && !LIZLLL() && !LIZIZ() && !LIZJ()) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_comment_page_data_preload", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ec_comment_page_data_preload", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_comment_page_data_preload", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        if (((Number) hostSettings).intValue() != 1) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_comment_same_first_request_num_opt", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ec_comment_same_first_request_num_opt", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_comment_same_first_request_num_opt", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        if (((Number) hostSettings).intValue() != 1) {
            return false;
        }
        return true;
    }
}
