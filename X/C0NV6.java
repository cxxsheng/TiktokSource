package X;

import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NV6, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NV6 {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;
    public static final boolean LJFF;
    public static final boolean LJI;

    static {
        Object shopSetting;
        Object value;
        boolean z;
        Object value2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Object value3;
        Object value4;
        Object value5;
        Object value6;
        ECShopABSettings.LIZ.getClass();
        boolean z7 = false;
        Object shopSetting2 = 0;
        if (Intrinsics.areEqual("shop_celebrity_kol", "ec_shop_launch_opt_common_2")) {
            if (ECShopABSettings.LIZJ == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value6 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting2, true)) == null) {
                        value6 = shopSetting2;
                    }
                    value5 = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value6, shopSetting2);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 == null || (value5 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting2, true)) == null) {
                        value5 = shopSetting2;
                    }
                }
                ECShopABSettings.LIZJ = (Integer) value5;
            }
            shopSetting = ECShopABSettings.LIZJ;
            if (shopSetting == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("shop_celebrity_kol", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("shop_celebrity_kol", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("shop_celebrity_kol", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ecs", "getsho3fra2sty1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("shop_celebrity_kol", shopSetting2, true)) == null) {
                value = shopSetting2;
            }
            shopSetting = OptSettingManager.getHostSettings("shop_celebrity_kol", value, shopSetting2);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService4 == null || (shopSetting = iShoppingPerfOptService4.getValue("shop_celebrity_kol", shopSetting2, true)) == null) {
                shopSetting = shopSetting2;
            }
        }
        ECShopABSettings.LIZIZ.put("shop_celebrity_kol", shopSetting);
        if (((Number) shopSetting).intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if (Intrinsics.areEqual("ec_shop_type_perf_opt", "ec_shop_launch_opt_common_2")) {
            if (ECShopABSettings.LIZJ == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService5 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService5 == null || (value4 = iShoppingPerfOptService5.getValue("ec_shop_launch_opt_common_2", shopSetting2, true)) == null) {
                        value4 = shopSetting2;
                    }
                    shopSetting2 = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value4, shopSetting2);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService6 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService6 != null && (value3 = iShoppingPerfOptService6.getValue("ec_shop_launch_opt_common_2", shopSetting2, true)) != null) {
                        shopSetting2 = value3;
                    }
                }
                ECShopABSettings.LIZJ = (Integer) shopSetting2;
            }
            shopSetting2 = ECShopABSettings.LIZJ;
            if (shopSetting2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
        } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj2 = ExperimentEntityUtiilKt.setting("ec_shop_type_perf_opt", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_shop_type_perf_opt", obj2, shopSetting2);
                } else {
                    Object value7 = ExperimentEntityUtiilKt.setting("ec_shop_type_perf_opt", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (value7 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = value7;
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.sh.sto.set1.ecs", "getsho3typ5per3opt1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService7 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService7 == null || (value2 = iShoppingPerfOptService7.getValue("ec_shop_type_perf_opt", shopSetting2, true)) == null) {
                value2 = shopSetting2;
            }
            shopSetting2 = OptSettingManager.getHostSettings("ec_shop_type_perf_opt", value2, shopSetting2);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService8 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService8 != null && (value7 = iShoppingPerfOptService8.getValue("ec_shop_type_perf_opt", shopSetting2, true)) != null) {
                shopSetting2 = value7;
            }
        }
        ECShopABSettings.LIZIZ.put("ec_shop_type_perf_opt", shopSetting2);
        if (((Number) shopSetting2).intValue() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZIZ = z2;
        if (ECShopABSettings.LJIIIZ() >= 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        LIZJ = z3;
        if (ECShopABSettings.LJIIIZ() == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        LIZLLL = z4;
        if (ECShopABSettings.LJIIIZ() == 2) {
            z5 = true;
        } else {
            z5 = false;
        }
        LJ = z5;
        if (ECShopABSettings.LJIIIZ() == 3) {
            z6 = true;
        } else {
            z6 = false;
        }
        LJFF = z6;
        if (z3 || LIZ) {
            z7 = true;
        }
        LJI = z7;
    }
}
