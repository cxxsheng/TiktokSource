package X;

import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.opt.ab.BusinessSample;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cwt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C334320Cwt {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final int LJ;
    public static final int LJFF;
    public static final boolean LJI;
    public static final boolean LJII;
    public static final boolean LJIIIIZZ;

    static {
        boolean zLIZIZ;
        boolean zLIZJ;
        int i;
        int i2;
        boolean z;
        boolean z2;
        Object shopSetting;
        Object shopSetting2;
        Object shopSetting3;
        if (ECAppInfoService.INSTANCE.isAweme()) {
            Object shopSetting4 = Boolean.TRUE;
            if (!C336040Czf.LIZ()) {
                try {
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "getEC_PDP_CONTAINER_REFACTOR_REVERSE", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_container_refactor_reverse", Boolean.class, shopSetting4, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting4 = OptSettingManager.getShopSetting("ec_pdp_container_refactor_reverse", obj, shopSetting4);
                    zLIZIZ = ((Boolean) shopSetting4).booleanValue();
                } else {
                    shopSetting3 = ExperimentEntityUtiilKt.setting("ec_pdp_container_refactor_reverse", Boolean.class, shopSetting4, Setting.INSTANCE.isSticky());
                    if (shopSetting3 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting4 = shopSetting3;
                    zLIZIZ = ((Boolean) shopSetting4).booleanValue();
                }
            } else {
                try {
                    shopSetting3 = C336040Czf.LIZLLL.get("ec_pdp_container_refactor_reverse");
                    if (shopSetting3 == null || !(shopSetting3 instanceof Boolean)) {
                        try {
                            if (OptSettingManager.autoAnalysisChangedConfig()) {
                                Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_container_refactor_reverse", Boolean.class, shopSetting4, Setting.INSTANCE.isSticky());
                                if (obj2 == null) {
                                    Intrinsics.throwNpe();
                                }
                                shopSetting3 = OptSettingManager.getShopSetting("ec_pdp_container_refactor_reverse", obj2, shopSetting4);
                            } else {
                                shopSetting3 = ExperimentEntityUtiilKt.setting("ec_pdp_container_refactor_reverse", Boolean.class, shopSetting4, Setting.INSTANCE.isSticky());
                                if (shopSetting3 == null) {
                                    Intrinsics.throwNpe();
                                }
                            }
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "getEC_PDP_CONTAINER_REFACTOR_REVERSE", "java/lang/Throwable", ProfileManager.VERSION);
                            shopSetting3 = shopSetting4;
                        }
                        C336040Czf.LIZLLL.put("ec_pdp_container_refactor_reverse", shopSetting3);
                    }
                    shopSetting4 = shopSetting3;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "getEC_PDP_CONTAINER_REFACTOR_REVERSE", "java/lang/Exception", ProfileManager.VERSION);
                }
                zLIZIZ = ((Boolean) shopSetting4).booleanValue();
            }
        } else {
            zLIZIZ = ECExperiments.LIZIZ();
        }
        LIZ = zLIZIZ;
        if (ECAppInfoService.INSTANCE.isAweme()) {
            Object shopSetting5 = Boolean.TRUE;
            if (!C336040Czf.LIZ()) {
                try {
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.b.a.e.co.ab.ece", "getEC_PDP_CONTAINER_REFACTOR_NET_OPT_REVERSE", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj3 = ExperimentEntityUtiilKt.setting("ec_pdp_refactor_net_opt_reverse", Boolean.class, shopSetting5, Setting.INSTANCE.isSticky());
                    if (obj3 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting5 = OptSettingManager.getShopSetting("ec_pdp_refactor_net_opt_reverse", obj3, shopSetting5);
                    zLIZJ = ((Boolean) shopSetting5).booleanValue();
                } else {
                    shopSetting2 = ExperimentEntityUtiilKt.setting("ec_pdp_refactor_net_opt_reverse", Boolean.class, shopSetting5, Setting.INSTANCE.isSticky());
                    if (shopSetting2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting5 = shopSetting2;
                    zLIZJ = ((Boolean) shopSetting5).booleanValue();
                }
            } else {
                try {
                    shopSetting2 = C336040Czf.LIZLLL.get("ec_pdp_refactor_net_opt_reverse");
                    if (shopSetting2 == null || !(shopSetting2 instanceof Boolean)) {
                        try {
                            if (OptSettingManager.autoAnalysisChangedConfig()) {
                                Object obj4 = ExperimentEntityUtiilKt.setting("ec_pdp_refactor_net_opt_reverse", Boolean.class, shopSetting5, Setting.INSTANCE.isSticky());
                                if (obj4 == null) {
                                    Intrinsics.throwNpe();
                                }
                                shopSetting2 = OptSettingManager.getShopSetting("ec_pdp_refactor_net_opt_reverse", obj4, shopSetting5);
                            } else {
                                shopSetting2 = ExperimentEntityUtiilKt.setting("ec_pdp_refactor_net_opt_reverse", Boolean.class, shopSetting5, Setting.INSTANCE.isSticky());
                                if (shopSetting2 == null) {
                                    Intrinsics.throwNpe();
                                }
                            }
                        } catch (Throwable th4) {
                            CatcherTrace.reportThrowable(th4, "c.b.a.e.co.ab.ece", "getEC_PDP_CONTAINER_REFACTOR_NET_OPT_REVERSE", "java/lang/Throwable", ProfileManager.VERSION);
                            shopSetting2 = shopSetting5;
                        }
                        C336040Czf.LIZLLL.put("ec_pdp_refactor_net_opt_reverse", shopSetting2);
                    }
                    shopSetting5 = shopSetting2;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.e.co.ab.ece", "getEC_PDP_CONTAINER_REFACTOR_NET_OPT_REVERSE", "java/lang/Exception", ProfileManager.VERSION);
                }
                zLIZJ = ((Boolean) shopSetting5).booleanValue();
            }
        } else {
            zLIZJ = ECExperiments.LIZJ();
        }
        LIZIZ = zLIZJ;
        LIZJ = ECExperiments.LJJIII();
        LIZLLL = BusinessSample.LJIIL();
        boolean z3 = false;
        if (ECExperiments.LJI() == 1 && C335350CyY.LIZIZ == 1) {
            i = 1;
        } else {
            i = 0;
        }
        LJ = i;
        if (ECExperiments.LJIILLIIL() == 1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        LJFF = i2;
        if (ECExperiments.LIZLLL() && LIZ) {
            z = true;
        } else {
            z = false;
        }
        LJI = z;
        int iLJ = BusinessSample.LJ();
        if (iLJ < 0 ? ECExperiments.LJ() > 0 : iLJ > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        LJII = z2;
        Object shopSetting6 = 0;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj5 = ExperimentEntityUtiilKt.setting("ec_php_screen_shot_style", Integer.class, shopSetting6, Setting.INSTANCE.isSticky());
                    if (obj5 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting6 = OptSettingManager.getShopSetting("ec_php_screen_shot_style", obj5, shopSetting6);
                } else {
                    Object obj6 = ExperimentEntityUtiilKt.setting("ec_php_screen_shot_style", Integer.class, shopSetting6, Setting.INSTANCE.isSticky());
                    if (obj6 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting6 = obj6;
                }
            } catch (Throwable th5) {
                CatcherTrace.reportThrowable(th5, "c.b.a.e.co.ab.ece", "getEC_PDP_SCREEN_SHOT_STYLE", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                Object obj7 = C336040Czf.LIZLLL.get("ec_php_screen_shot_style");
                if (obj7 != null && (obj7 instanceof Integer)) {
                    shopSetting6 = obj7;
                } else {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj8 = ExperimentEntityUtiilKt.setting("ec_php_screen_shot_style", Integer.class, shopSetting6, Setting.INSTANCE.isSticky());
                            if (obj8 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_php_screen_shot_style", obj8, shopSetting6);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_php_screen_shot_style", Integer.class, shopSetting6, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th6) {
                        CatcherTrace.reportThrowable(th6, "c.b.a.e.co.ab.ece", "getEC_PDP_SCREEN_SHOT_STYLE", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting6;
                    }
                    C336040Czf.LIZLLL.put("ec_php_screen_shot_style", shopSetting);
                    shopSetting6 = shopSetting;
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.e.co.ab.ece", "getEC_PDP_SCREEN_SHOT_STYLE", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (((Number) shopSetting6).intValue() > 0) {
            z3 = true;
        }
        LJIIIIZZ = z3;
    }
}
