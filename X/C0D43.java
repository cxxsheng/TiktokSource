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

/* renamed from: X.0D43, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D43 {
    public static final /* synthetic */ int LIZ = 0;

    @SettingPanel("ECImage Slice适配")
    public static final boolean LIZJ() {
        Object value;
        Object value2;
        Object hostSettings = Boolean.FALSE;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_image_slc_loader_hooker_enable", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ec_image_slc_loader_hooker_enable", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_image_slc_loader_hooker_enable", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Boolean) hostSettings).booleanValue();
    }

    @SettingPanel("Android电商业务监控开关")
    public static final int LIZ() {
        Object shopSetting = 1;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_business_monitor_switch", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_business_monitor_switch", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_business_monitor_switch", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.op.ab.set3", "get26monswi", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Number) shopSetting).intValue();
    }

    @SettingPanel("Slice 接管无障碍分发流程")
    public static final boolean LIZIZ() {
        Object shopSetting = Boolean.FALSE;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("enable_custom_a11y_process", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("enable_custom_a11y_process", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("enable_custom_a11y_process", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.op.ab.set3", "getSLICE_CUSTOM_A11Y_PROCESS", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return ((Boolean) shopSetting).booleanValue();
    }
}
