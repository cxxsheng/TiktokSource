package com.bytedance.android.ec.core.abtest;

import X.C336040Czf;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.model.pdp.ab.WireframeAbValue;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.dataplatform.config.SettingPanel;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECExperiments {
    public static final ECExperiments LIZ = new ECExperiments();

    public static final boolean LJIILIIL() {
        Object obj = ExperimentEntityUtiilKt.setting("iesec_sku_preview", Boolean.class, Boolean.FALSE, Setting.INSTANCE.isSticky());
        if (obj == null) {
            Intrinsics.throwNpe();
        }
        return ((Boolean) obj).booleanValue();
    }

    public static final boolean LJIILL() {
        Object obj = ExperimentEntityUtiilKt.setting("ec_use_typed_output", Boolean.class, Boolean.TRUE, Setting.INSTANCE.isSticky());
        if (obj == null) {
            Intrinsics.throwNpe();
        }
        return ((Boolean) obj).booleanValue();
    }

    @SettingPanel("不出重试按钮的code名单，比如限流Code 7180")
    public static final List<Double> LJJI() {
        Object obj = ExperimentEntityUtiilKt.setting("iesec_pdp_not_retry_status_code_list", List.class, new ArrayList(), Setting.INSTANCE.isSticky());
        if (obj == null) {
            Intrinsics.throwNpe();
        }
        return (List) obj;
    }

    @SettingPanel("商详无效刷新治理")
    public static final boolean LJJIIJ() {
        Object obj = ExperimentEntityUtiilKt.setting("detail_return_pdp_refresh_opt", Boolean.class, Boolean.FALSE, Setting.INSTANCE.isSticky());
        if (obj == null) {
            Intrinsics.throwNpe();
        }
        return ((Boolean) obj).booleanValue();
    }

    @SettingPanel("sku面板选择规格时商详刷新优化")
    public static final boolean LJJIJIL() {
        Object obj = ExperimentEntityUtiilKt.setting("detail_sku_refresh_opt", Boolean.class, Boolean.FALSE, Setting.INSTANCE.isSticky());
        if (obj == null) {
            Intrinsics.throwNpe();
        }
        return ((Boolean) obj).booleanValue();
    }

    @SettingPanel("SKU数量加减 最小值支持为0")
    public static final boolean LJJIJL() {
        Object obj = ExperimentEntityUtiilKt.setting("iesec_sku_count_lower_to_zero", Boolean.class, Boolean.FALSE, Setting.INSTANCE.isSticky());
        if (obj == null) {
            Intrinsics.throwNpe();
        }
        return ((Boolean) obj).booleanValue();
    }

    @SettingPanel("SKU面板改版一期实验")
    public static final int LJJIJLIJ() {
        Object obj = ExperimentEntityUtiilKt.setting("iesec_sku_optimize", Integer.class, 0, Setting.INSTANCE.isSticky());
        if (obj == null) {
            Intrinsics.throwNpe();
        }
        return ((Number) obj).intValue();
    }

    @SettingPanel("西头直播间讲解卡展示时长优化开关")
    public static final boolean getIESEC_XT_LIVE_CARD_DURATION_ENABLE() {
        Object obj = ExperimentEntityUtiilKt.setting("iesec_live_card_duration_enable_ab", Integer.class, 0, Setting.INSTANCE.isSticky());
        if (obj == null) {
            Intrinsics.throwNpe();
        }
        if (((Number) obj).intValue() != 1) {
            return false;
        }
        return true;
    }

    @SettingPanel("西头直播间讲解卡展示时长优化具体时长")
    public static final long getIESEC_XT_LIVE_CARD_SHOW_DURATION() {
        Object obj = ExperimentEntityUtiilKt.setting("iesec_saas_live_card_show_duration", Long.class, Long.valueOf(ImSdkSlowDbOpCostLimitSettings.DEFAULT), Setting.INSTANCE.isSticky());
        if (obj == null) {
            Intrinsics.throwNpe();
        }
        long jLongValue = ((Number) obj).longValue();
        if (jLongValue >= 0) {
            if (jLongValue >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                return jLongValue / 1000;
            }
            return 10L;
        }
        return jLongValue;
    }

    @SettingPanel("商详过期缓存数据清理优化")
    public static final boolean LIZ() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("detail_overdue_cache_clear", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("detail_overdue_cache_clear", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("detail_overdue_cache_clear", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "getove2cac1cle4", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("detail_overdue_cache_clear");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("detail_overdue_cache_clear", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("detail_overdue_cache_clear", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("detail_overdue_cache_clear", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "getove2cac1cle4", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("detail_overdue_cache_clear", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "getove2cac1cle4", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详容器重构")
    public static final boolean LIZIZ() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_container_refactor", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_pdp_container_refactor", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_container_refactor", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "getpdcon33ref2", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_pdp_container_refactor");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_container_refactor", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_pdp_container_refactor", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_container_refactor", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "getpdcon33ref2", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_pdp_container_refactor", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "getpdcon33ref2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详容器重构-网络逻辑优化")
    public static final boolean LIZJ() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_refactor_net_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_pdp_refactor_net_opt", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_refactor_net_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "getpdcon33ref2net2opt1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_pdp_refactor_net_opt");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_refactor_net_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_pdp_refactor_net_opt", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_refactor_net_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "getpdcon33ref2net2opt1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_pdp_refactor_net_opt", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "getpdcon33ref2net2opt1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详容器滚动优化")
    public static final boolean LIZLLL() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_container_scroll_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_pdp_container_scroll_opt", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_container_scroll_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "getEC_PDP_CONTAINER_SCROLL_OPT", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_pdp_container_scroll_opt");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_container_scroll_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_pdp_container_scroll_opt", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_container_scroll_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "getEC_PDP_CONTAINER_SCROLL_OPT", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_pdp_container_scroll_opt", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "getEC_PDP_CONTAINER_SCROLL_OPT", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详预加载开关")
    public static final int LJ() {
        Object shopSetting;
        Object shopSetting2 = 0;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_pdp_enable_preload", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_pdp_enable_preload", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_pdp_enable_preload", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "getEC_PDP_ENABLE_PRELOAD", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_pdp_enable_preload");
                if (shopSetting == null || !(shopSetting instanceof Integer)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_pdp_enable_preload", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_pdp_enable_preload", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_pdp_enable_preload", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "getEC_PDP_ENABLE_PRELOAD", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("iesec_pdp_enable_preload", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "getEC_PDP_ENABLE_PRELOAD", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Number) shopSetting2).intValue();
    }

    @SettingPanel("商详头图高斯模糊优化")
    public static final boolean LJFF() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_head_blur_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_pdp_head_blur_opt", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_head_blur_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "getEC_PDP_HEAD_BLUR_OPT", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_pdp_head_blur_opt");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_head_blur_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_pdp_head_blur_opt", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_head_blur_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "getEC_PDP_HEAD_BLUR_OPT", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_pdp_head_blur_opt", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "getEC_PDP_HEAD_BLUR_OPT", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("头图异步动效")
    public static final int LJI() {
        Object shopSetting;
        Object shopSetting2 = 1;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_head_view_async_scroll", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_pdp_head_view_async_scroll", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_head_view_async_scroll", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "getpdhea5vie1asyscr9", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_pdp_head_view_async_scroll");
                if (shopSetting == null || !(shopSetting instanceof Integer)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_head_view_async_scroll", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_pdp_head_view_async_scroll", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_head_view_async_scroll", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "getpdhea5vie1asyscr9", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_pdp_head_view_async_scroll", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "getpdhea5vie1asyscr9", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Number) shopSetting2).intValue();
    }

    @SettingPanel("商详滚动 FPS 优化")
    public static final boolean LJII() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_perf_opt_scroll_fps", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_pdp_perf_opt_scroll_fps", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_perf_opt_scroll_fps", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "getEC_PDP_PERF_OPT_SCROLL_FPS", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_pdp_perf_opt_scroll_fps");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_perf_opt_scroll_fps", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_pdp_perf_opt_scroll_fps", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_perf_opt_scroll_fps", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "getEC_PDP_PERF_OPT_SCROLL_FPS", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_pdp_perf_opt_scroll_fps", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "getEC_PDP_PERF_OPT_SCROLL_FPS", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详预加载配置")
    public static final String LJIIIIZZ() {
        Object shopSetting;
        Object shopSetting2;
        Object obj = "";
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj2 = ExperimentEntityUtiilKt.setting("iesec_pdp_preload_config", String.class, "", Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_pdp_preload_config", obj2, "");
                } else {
                    Object obj3 = ExperimentEntityUtiilKt.setting("iesec_pdp_preload_config", String.class, "", Setting.INSTANCE.isSticky());
                    shopSetting2 = obj3;
                    if (obj3 == null) {
                        Intrinsics.throwNpe();
                        shopSetting2 = obj3;
                    }
                }
                obj = shopSetting2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "getEC_PDP_PRELOAD_CONFIG", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                Object obj4 = C336040Czf.LIZLLL.get("iesec_pdp_preload_config");
                if (obj4 == null || !(obj4 instanceof String)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj5 = ExperimentEntityUtiilKt.setting("iesec_pdp_preload_config", String.class, "", Setting.INSTANCE.isSticky());
                            if (obj5 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_pdp_preload_config", obj5, "");
                        } else {
                            Object obj6 = ExperimentEntityUtiilKt.setting("iesec_pdp_preload_config", String.class, "", Setting.INSTANCE.isSticky());
                            shopSetting = obj6;
                            if (obj6 == null) {
                                Intrinsics.throwNpe();
                                shopSetting = obj6;
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "getEC_PDP_PRELOAD_CONFIG", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = "";
                    }
                    C336040Czf.LIZLLL.put("iesec_pdp_preload_config", shopSetting);
                    shopSetting2 = shopSetting;
                } else {
                    shopSetting2 = obj4;
                }
                obj = shopSetting2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "getEC_PDP_PRELOAD_CONFIG", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (String) obj;
    }

    public static final boolean LJIIIZ() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_retry", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_pdp_retry", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_retry", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "getpdret5", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_pdp_retry");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_retry", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_pdp_retry", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_retry", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "getpdret5", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_pdp_retry", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "getpdret5", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详 SKU 预览条优化")
    public static final boolean LJIIJ() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_sku_preview_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_pdp_sku_preview_opt", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_sku_preview_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "getEC_PDP_SKU_PREVIEW_OPT", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_pdp_sku_preview_opt");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_sku_preview_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_pdp_sku_preview_opt", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_sku_preview_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "getEC_PDP_SKU_PREVIEW_OPT", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_pdp_sku_preview_opt", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "getEC_PDP_SKU_PREVIEW_OPT", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    public static final boolean LJIIJJI() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_pdp_use_new_check_valid", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_pdp_use_new_check_valid", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_use_new_check_valid", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "getpduse1newcheact6val6", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_pdp_use_new_check_valid");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_pdp_use_new_check_valid", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_pdp_use_new_check_valid", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_pdp_use_new_check_valid", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "getpduse1newcheact6val6", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_pdp_use_new_check_valid", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "getpduse1newcheact6val6", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("骨架屏优化实验V2")
    public static final WireframeAbValue LJIIL() {
        Object shopSetting;
        Object wireframeAbValue = new WireframeAbValue(0, null, null, null, 0);
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_detail_header_size_ab_v2", WireframeAbValue.class, wireframeAbValue, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    wireframeAbValue = OptSettingManager.getShopSetting("iesec_detail_header_size_ab_v2", obj, wireframeAbValue);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_detail_header_size_ab_v2", WireframeAbValue.class, wireframeAbValue, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    wireframeAbValue = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "getpdwir1sizabv2", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_detail_header_size_ab_v2");
                if (shopSetting == null || !(shopSetting instanceof WireframeAbValue)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_detail_header_size_ab_v2", WireframeAbValue.class, wireframeAbValue, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_detail_header_size_ab_v2", obj2, wireframeAbValue);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_detail_header_size_ab_v2", WireframeAbValue.class, wireframeAbValue, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "getpdwir1sizabv2", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = wireframeAbValue;
                    }
                    C336040Czf.LIZLLL.put("iesec_detail_header_size_ab_v2", shopSetting);
                }
                wireframeAbValue = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "getpdwir1sizabv2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (WireframeAbValue) wireframeAbValue;
    }

    @SettingPanel("商详上行传输entrance_info优化")
    public static final boolean LJIILJJIL() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("detail_first_render_upload_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("detail_first_render_upload_opt", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("detail_first_render_upload_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "getupl1ent7inf2opt1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("detail_first_render_upload_opt");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("detail_first_render_upload_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("detail_first_render_upload_opt", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("detail_first_render_upload_opt", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "getupl1ent7inf2opt1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("detail_first_render_upload_opt", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "getupl1ent7inf2opt1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详挂件编排能力")
    public static final int LJIILLIIL() {
        Object shopSetting;
        Object shopSetting2 = 0;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("enable_pdp_pendant_layout_new_style", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("enable_pdp_pendant_layout_new_style", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("enable_pdp_pendant_layout_new_style", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "getENABLE_PDP_PENDANT_LAYOUT_NEW_STYLE", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("enable_pdp_pendant_layout_new_style");
                if (shopSetting == null || !(shopSetting instanceof Integer)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("enable_pdp_pendant_layout_new_style", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("enable_pdp_pendant_layout_new_style", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("enable_pdp_pendant_layout_new_style", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "getENABLE_PDP_PENDANT_LAYOUT_NEW_STYLE", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("enable_pdp_pendant_layout_new_style", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "getENABLE_PDP_PENDANT_LAYOUT_NEW_STYLE", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Number) shopSetting2).intValue();
    }

    @SettingPanel("商详视频直播声音互斥优化")
    public static final boolean LJIIZILJ() {
        Object shopSetting;
        Object shopSetting2 = 0;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_live_pdp_sound_opt_close", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_live_pdp_sound_opt_close", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_live_pdp_sound_opt_close", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "get2liv1vidaud1opt1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_live_pdp_sound_opt_close");
                if (shopSetting == null || !(shopSetting instanceof Integer)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_live_pdp_sound_opt_close", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_live_pdp_sound_opt_close", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_live_pdp_sound_opt_close", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "get2liv1vidaud1opt1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("iesec_live_pdp_sound_opt_close", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "get2liv1vidaud1opt1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (((Number) shopSetting2).intValue() != 0 || !ECAppInfoService.INSTANCE.isAweme()) {
            return false;
        }
        return true;
    }

    @SettingPanel("黑灯页购买决策实验")
    public static final int LJIJ() {
        Object shopSetting;
        Object shopSetting2 = 0;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_pdp_gallery_buy", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_pdp_gallery_buy", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_pdp_gallery_buy", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "get2pdgal1buy1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_pdp_gallery_buy");
                if (shopSetting == null || !(shopSetting instanceof Integer)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_pdp_gallery_buy", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_pdp_gallery_buy", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_pdp_gallery_buy", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "get2pdgal1buy1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("iesec_pdp_gallery_buy", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "get2pdgal1buy1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Number) shopSetting2).intValue();
    }

    @SettingPanel("黑灯页找同款入口动画延时")
    public static final long LJIJI() {
        Object shopSetting;
        Object shopSetting2 = 0L;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("find_same_entry_picture_animation_delay", Long.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("find_same_entry_picture_animation_delay", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("find_same_entry_picture_animation_delay", Long.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "get2pdgal1fin4sam1ent8del5", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("find_same_entry_picture_animation_delay");
                if (shopSetting == null || !(shopSetting instanceof Long)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("find_same_entry_picture_animation_delay", Long.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("find_same_entry_picture_animation_delay", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("find_same_entry_picture_animation_delay", Long.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "get2pdgal1fin4sam1ent8del5", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("find_same_entry_picture_animation_delay", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "get2pdgal1fin4sam1ent8del5", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Number) shopSetting2).longValue();
    }

    @SettingPanel("黑灯页找同款入口气泡频控")
    public static final long LJIJJ() {
        Object shopSetting;
        Object shopSetting2 = 0L;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("find_same_button_bubble_show_interval", Long.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("find_same_button_bubble_show_interval", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("find_same_button_bubble_show_interval", Long.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "get2pdgal1fin4sam1ent8int13", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("find_same_button_bubble_show_interval");
                if (shopSetting == null || !(shopSetting instanceof Long)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("find_same_button_bubble_show_interval", Long.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("find_same_button_bubble_show_interval", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("find_same_button_bubble_show_interval", Long.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "get2pdgal1fin4sam1ent8int13", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("find_same_button_bubble_show_interval", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "get2pdgal1fin4sam1ent8int13", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Number) shopSetting2).longValue();
    }

    @SettingPanel("黑灯页右上找同款入口气泡频控")
    public static final long LJIJJLI() {
        Object shopSetting;
        Object shopSetting2 = 0L;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("top_right_find_same_button_bubble_show_interval", Long.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("top_right_find_same_button_bubble_show_interval", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("top_right_find_same_button_bubble_show_interval", Long.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "getIESEC_PDP_GALLERY_FIND_TOP_RIGHT_SAME_ENTRY_INTERVAL", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("top_right_find_same_button_bubble_show_interval");
                if (shopSetting == null || !(shopSetting instanceof Long)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("top_right_find_same_button_bubble_show_interval", Long.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("top_right_find_same_button_bubble_show_interval", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("top_right_find_same_button_bubble_show_interval", Long.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "getIESEC_PDP_GALLERY_FIND_TOP_RIGHT_SAME_ENTRY_INTERVAL", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("top_right_find_same_button_bubble_show_interval", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "getIESEC_PDP_GALLERY_FIND_TOP_RIGHT_SAME_ENTRY_INTERVAL", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Number) shopSetting2).longValue();
    }

    @SettingPanel("商详头图测评视频预加载")
    public static final int LJIL() {
        Object shopSetting;
        Object shopSetting2 = 0;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_ecom_pdp_kol_preload", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_ecom_pdp_kol_preload", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_ecom_pdp_kol_preload", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "get2pdkovidpre5", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_ecom_pdp_kol_preload");
                if (shopSetting == null || !(shopSetting instanceof Integer)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_ecom_pdp_kol_preload", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_ecom_pdp_kol_preload", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_ecom_pdp_kol_preload", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "get2pdkovidpre5", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("iesec_ecom_pdp_kol_preload", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "get2pdkovidpre5", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Number) shopSetting2).intValue();
    }

    @SettingPanel("若为true，则直播路径下白名单里的商品不展示1:1.5的样式")
    public static final boolean LJJ() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_pdp_live_scene_header_reverse", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_pdp_live_scene_header_reverse", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_pdp_live_scene_header_reverse", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "getIESEC_PDP_LIVE_SCENE_HEADER_REVERSE", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_pdp_live_scene_header_reverse");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_pdp_live_scene_header_reverse", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_pdp_live_scene_header_reverse", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_pdp_live_scene_header_reverse", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "getIESEC_PDP_LIVE_SCENE_HEADER_REVERSE", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("iesec_pdp_live_scene_header_reverse", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "getIESEC_PDP_LIVE_SCENE_HEADER_REVERSE", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详新增商品列表")
    public static final int LJJIFFI() {
        Object shopSetting;
        Object shopSetting2 = 0;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_pdp_product_list", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_pdp_product_list", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_pdp_product_list", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "get2pdpro9lis1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_pdp_product_list");
                if (shopSetting == null || !(shopSetting instanceof Integer)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_pdp_product_list", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_pdp_product_list", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_pdp_product_list", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "get2pdpro9lis1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("iesec_pdp_product_list", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "get2pdpro9lis1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Number) shopSetting2).intValue();
    }

    @SettingPanel("商详适配商品列表是否使用 Activity")
    public static final boolean LJJII() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_pdp_product_list_use_activity", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_pdp_product_list_use_activity", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_pdp_product_list_use_activity", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "get2pdpro9lis1use1act6", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_pdp_product_list_use_activity");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_pdp_product_list_use_activity", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_pdp_product_list_use_activity", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_pdp_product_list_use_activity", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "get2pdpro9lis1use1act6", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("iesec_pdp_product_list_use_activity", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "get2pdpro9lis1use1act6", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详刷新全量使用chunk接口")
    public static final boolean LJJIII() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("detail_refresh_use_chunk", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("detail_refresh_use_chunk", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("detail_refresh_use_chunk", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "get2pdref5all4chu1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("detail_refresh_use_chunk");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("detail_refresh_use_chunk", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("detail_refresh_use_chunk", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("detail_refresh_use_chunk", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "get2pdref5all4chu1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("detail_refresh_use_chunk", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "get2pdref5all4chu1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("视频小窗UI优化")
    public static final int LJJIIJZLJL() {
        Object shopSetting;
        Object shopSetting2 = 0;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_pdp_replay_ui_opt", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_pdp_replay_ui_opt", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_pdp_replay_ui_opt", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "get2pdrep3uiopt1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_pdp_replay_ui_opt");
                if (shopSetting == null || !(shopSetting instanceof Integer)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_pdp_replay_ui_opt", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_pdp_replay_ui_opt", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_pdp_replay_ui_opt", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "get2pdrep3uiopt1", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("iesec_pdp_replay_ui_opt", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "get2pdrep3uiopt1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Number) shopSetting2).intValue();
    }

    public static final boolean LJJIIZ() {
        Object shopSetting;
        Object shopSetting2 = Boolean.FALSE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_pdp_first_enter_use_chunk", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_pdp_first_enter_use_chunk", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_pdp_first_enter_use_chunk", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "get2pduse1chu1fir1ent3", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_pdp_first_enter_use_chunk");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_pdp_first_enter_use_chunk", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_pdp_first_enter_use_chunk", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_pdp_first_enter_use_chunk", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "get2pduse1chu1fir1ent3", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("iesec_pdp_first_enter_use_chunk", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "get2pduse1chu1fir1ent3", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }

    @SettingPanel("商详闪动优化实验")
    public static final int LJJIIZI() {
        Object shopSetting;
        Object shopSetting2 = 0;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_product_detail_lynx_slice_optimize", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_product_detail_lynx_slice_optimize", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_product_detail_lynx_slice_optimize", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "get2pro9det3lynsliopt6", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_product_detail_lynx_slice_optimize");
                if (shopSetting == null || !(shopSetting instanceof Integer)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_product_detail_lynx_slice_optimize", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_product_detail_lynx_slice_optimize", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_product_detail_lynx_slice_optimize", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "get2pro9det3lynsliopt6", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("iesec_product_detail_lynx_slice_optimize", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "get2pro9det3lynsliopt6", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Number) shopSetting2).intValue();
    }

    @SettingPanel("SaaS余额兑券")
    public static final int LJJIJ() {
        Object shopSetting;
        Object shopSetting2 = 0;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_saas_balance_exchange", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_saas_balance_exchange", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_saas_balance_exchange", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "get2saa1bal1exc7", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_saas_balance_exchange");
                if (shopSetting == null || !(shopSetting instanceof Integer)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_saas_balance_exchange", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_saas_balance_exchange", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_saas_balance_exchange", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "get2saa1bal1exc7", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("iesec_saas_balance_exchange", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "get2saa1bal1exc7", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Number) shopSetting2).intValue();
    }

    @SettingPanel("SaaS支持讲解回放")
    public static final int LJJIJIIJI() {
        Object shopSetting;
        Object shopSetting2 = 0;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_saas_live_replay", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_saas_live_replay", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_saas_live_replay", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "get2saa1liv1rep3", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_saas_live_replay");
                if (shopSetting == null || !(shopSetting instanceof Integer)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_saas_live_replay", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_saas_live_replay", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_saas_live_replay", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "get2saa1liv1rep3", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("iesec_saas_live_replay", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "get2saa1liv1rep3", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Number) shopSetting2).intValue();
    }

    @SettingPanel("SaaS店铺推荐")
    public static final int LJJIJIIJIL() {
        Object shopSetting;
        Object shopSetting2 = 0;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_saas_shop_recommend", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("iesec_saas_shop_recommend", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_saas_shop_recommend", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "get2saa1sho3rec11", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_saas_shop_recommend");
                if (shopSetting == null || !(shopSetting instanceof Integer)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_saas_shop_recommend", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_saas_shop_recommend", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_saas_shop_recommend", Integer.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "get2saa1sho3rec11", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("iesec_saas_shop_recommend", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "get2saa1sho3rec11", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Number) shopSetting2).intValue();
    }
}
