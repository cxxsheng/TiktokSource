package X;

import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.dataplatform.config.SettingPanel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ckg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326750Ckg {
    @SettingPanel("内流体验优化")
    public static final boolean LIZ() {
        Object value;
        Object value2;
        Object hostSettings = Boolean.FALSE;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("inner_feed_impression_perf_opt", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("inner_feed_impression_perf_opt", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("inner_feed_impression_perf_opt", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Boolean) hostSettings).booleanValue();
    }

    @SettingPanel("主题/活动内流是否禁止热销价")
    public static final boolean LIZIZ() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_theme_inner_disable_hot_sale_price", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("iesec_theme_inner_disable_hot_sale_price", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_theme_inner_disable_hot_sale_price", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ab.inf166", "get106inn1dis7hot6sal3pri8", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }
}
