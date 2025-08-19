package X;

import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.abtest.ECSettingsConfig;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Czf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336040Czf {
    public static volatile boolean LIZ;
    public static ECSettingsConfig LIZIZ;
    public static Boolean LIZJ;
    public static final ConcurrentHashMap<String, Object> LIZLLL = new ConcurrentHashMap<>();

    public static boolean LIZ() {
        ECSettingsConfig eCSettingsConfigLIZJ = LIZJ();
        if (eCSettingsConfigLIZJ != null && eCSettingsConfigLIZJ.getCacheEnable()) {
            return true;
        }
        return false;
    }

    public static ECSettingsConfig LIZJ() {
        if (LIZIZ == null && LIZ) {
            LIZIZ = ECSettingKeys.getSHOPPING_SHOP_SETTINGS_OPT_CONFIG();
        }
        return LIZIZ;
    }

    public static boolean LIZIZ() {
        Object value;
        boolean z;
        Object value2;
        if (LIZJ == null) {
            Object hostSettings = 0;
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ecom_host_settings_opt_enable", hostSettings, true)) == null) {
                    value2 = hostSettings;
                }
                hostSettings = OptSettingManager.getHostSettings("ecom_host_settings_opt_enable", value2, hostSettings);
            } else {
                IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ecom_host_settings_opt_enable", hostSettings, true)) != null) {
                    hostSettings = value;
                }
            }
            if (((Number) hostSettings).intValue() == 1) {
                z = true;
            } else {
                z = false;
            }
            LIZJ = Boolean.valueOf(z);
        }
        ECSettingsConfig eCSettingsConfigLIZJ = LIZJ();
        if (eCSettingsConfigLIZJ != null && eCSettingsConfigLIZJ.getPreloadEnable() && Intrinsics.areEqual(LIZJ, Boolean.TRUE)) {
            return true;
        }
        return false;
    }
}
