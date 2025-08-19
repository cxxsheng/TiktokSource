package com.bytedance.android.ec.core.imagex;

import X.C336040Czf;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.common.Priority;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ImageSettings {
    public static final ImageSettings INSTANCE = new ImageSettings();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ImageSettings$optEnable$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.imagex.ImageSettings$optEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ImageSettings.LIZIZ());
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ImageSettings$requestedUrlCacheSize$2) new Function0<Integer>() { // from class: com.bytedance.android.ec.core.imagex.ImageSettings$requestedUrlCacheSize$2
        /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* bridge */ /* synthetic */ java.lang.Integer invoke() {
            /*
                r2 = this;
                java.util.HashMap r1 = com.bytedance.android.ec.core.imagex.ImageSettings.LIZ()
                java.lang.String r0 = "ec_image_requested_url_cache_size"
                java.lang.Object r1 = r1.get(r0)
                boolean r0 = r1 instanceof java.lang.Number
                if (r0 == 0) goto L29
                java.lang.Number r1 = (java.lang.Number) r1
                if (r1 == 0) goto L29
                int r0 = r1.intValue()
                java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                int r0 = r1.intValue()
                if (r0 <= 0) goto L29
                int r0 = r1.intValue()
            L24:
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                return r0
            L29:
                r0 = 4096(0x1000, float:5.74E-42)
                goto L24
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.imagex.ImageSettings$requestedUrlCacheSize$2.invoke():java.lang.Object");
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((ImageSettings$urlTransformCacheEnable$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.imagex.ImageSettings$urlTransformCacheEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(Intrinsics.areEqual(ImageSettings.LIZ().get("ec_image_url_transform_cache_enable"), Boolean.TRUE));
        }
    });
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((ImageSettings$urlTransformCacheSize$2) new Function0<Integer>() { // from class: com.bytedance.android.ec.core.imagex.ImageSettings$urlTransformCacheSize$2
        /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* bridge */ /* synthetic */ java.lang.Integer invoke() {
            /*
                r2 = this;
                java.util.HashMap r1 = com.bytedance.android.ec.core.imagex.ImageSettings.LIZ()
                java.lang.String r0 = "ec_image_url_transform_cache_size"
                java.lang.Object r1 = r1.get(r0)
                boolean r0 = r1 instanceof java.lang.Number
                if (r0 == 0) goto L29
                java.lang.Number r1 = (java.lang.Number) r1
                if (r1 == 0) goto L29
                int r0 = r1.intValue()
                java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                int r0 = r1.intValue()
                if (r0 <= 0) goto L29
                int r0 = r1.intValue()
            L24:
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                return r0
            L29:
                r0 = 4096(0x1000, float:5.74E-42)
                goto L24
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.imagex.ImageSettings$urlTransformCacheSize$2.invoke():java.lang.Object");
        }
    });
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy((ImageSettings$urlTransformAsyncEnable$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.imagex.ImageSettings$urlTransformAsyncEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(Intrinsics.areEqual(ImageSettings.LIZ().get("ec_image_url_transform_async_enable"), Boolean.TRUE));
        }
    });
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy((ImageSettings$urlTransformRecordOpt$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.imagex.ImageSettings$urlTransformRecordOpt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object shopSetting = Boolean.TRUE;
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_image_url_transform_record_opt", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_image_url_transform_record_opt", obj, shopSetting);
                } else {
                    Object obj2 = ExperimentEntityUtiilKt.setting("ec_image_url_transform_record_opt", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = obj2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.ImageSettings$urlTransformRecordOpt$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return (Boolean) shopSetting;
        }
    });
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy((ImageSettings$urlTransformAppendQueryEnable$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.imagex.ImageSettings$urlTransformAppendQueryEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object shopSetting = Boolean.FALSE;
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_image_query_flag_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_image_query_flag_enable", obj, shopSetting);
                } else {
                    Object obj2 = ExperimentEntityUtiilKt.setting("ec_image_query_flag_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = obj2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.ImageSettings$urlTransformAppendQueryEnable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return (Boolean) shopSetting;
        }
    });
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy((ImageSettings$storeLynxOptEnable$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.imagex.ImageSettings$storeLynxOptEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(Intrinsics.areEqual(ImageSettings.LIZ().get("ec_store_lynx_image_opt_enable"), Boolean.TRUE));
        }
    });
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy((ImageSettings$preferredSizeOffset$2) new Function0<Integer>() { // from class: com.bytedance.android.ec.core.imagex.ImageSettings$preferredSizeOffset$2
        /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* bridge */ /* synthetic */ java.lang.Integer invoke() {
            /*
                r2 = this;
                java.util.HashMap r1 = com.bytedance.android.ec.core.imagex.ImageSettings.LIZ()
                java.lang.String r0 = "ec_image_preferred_size_offset"
                java.lang.Object r1 = r1.get(r0)
                boolean r0 = r1 instanceof java.lang.Number
                if (r0 == 0) goto L29
                java.lang.Number r1 = (java.lang.Number) r1
                if (r1 == 0) goto L29
                int r0 = r1.intValue()
                java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                int r0 = r1.intValue()
                if (r0 <= 0) goto L29
                int r0 = r1.intValue()
            L24:
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                return r0
            L29:
                r0 = 30
                goto L24
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.imagex.ImageSettings$preferredSizeOffset$2.invoke():java.lang.Object");
        }
    });
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy((ImageSettings$monitorCopyExtraToCategoryEnable$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.imagex.ImageSettings$monitorCopyExtraToCategoryEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object shopSetting = Boolean.TRUE;
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_image_monitor_copy_extra_to_category_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_image_monitor_copy_extra_to_category_enable", obj, shopSetting);
                } else {
                    Object obj2 = ExperimentEntityUtiilKt.setting("ec_image_monitor_copy_extra_to_category_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = obj2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.ImageSettings$monitorCopyExtraToCategoryEnable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return (Boolean) shopSetting;
        }
    });
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy((ImageSettings$largeImageWhiteList$2) new Function0<HashMap<String, Object>>() { // from class: com.bytedance.android.ec.core.imagex.ImageSettings$largeImageWhiteList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ HashMap<String, Object> invoke() {
            Object map = new HashMap();
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_large_image_white_list", HashMap.class, map, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    map = OptSettingManager.getShopSetting("ec_large_image_white_list", obj, map);
                } else {
                    Object obj2 = ExperimentEntityUtiilKt.setting("ec_large_image_white_list", HashMap.class, map, Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    map = obj2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.ImageSettings$largeImageWhiteList$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return (HashMap) map;
        }
    });
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy((ImageSettings$largeImageMemoryLimit$2) new Function0<Integer>() { // from class: com.bytedance.android.ec.core.imagex.ImageSettings$largeImageMemoryLimit$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object shopSetting = 30;
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_large_image_memory_limit", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_large_image_memory_limit", obj, shopSetting);
                } else {
                    Object obj2 = ExperimentEntityUtiilKt.setting("ec_large_image_memory_limit", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = obj2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.ImageSettings$largeImageMemoryLimit$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return (Integer) shopSetting;
        }
    });
    public static final Lazy LJIIL = LazyKt__LazyJVMKt.lazy((ImageSettings$defaultPriority$2) new Function0<Priority>() { // from class: com.bytedance.android.ec.core.imagex.ImageSettings$defaultPriority$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Priority invoke() {
            Object shopSetting = 2;
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_image_default_priority", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_image_default_priority", obj, shopSetting);
                } else {
                    Object obj2 = ExperimentEntityUtiilKt.setting("ec_image_default_priority", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = obj2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.ImageSettings$defaultPriority$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            int iIntValue = ((Number) shopSetting).intValue();
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        if (iIntValue != 3) {
                            return Priority.MEDIUM;
                        }
                        return Priority.IMMEDIATE;
                    }
                    return Priority.HIGH;
                }
                return Priority.MEDIUM;
            }
            return Priority.LOW;
        }
    });
    public static final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy((ImageSettings$cacheFirstOnMultiRequestsEnable$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.imagex.ImageSettings$cacheFirstOnMultiRequestsEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object shopSetting = Boolean.FALSE;
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_image_cache_first_on_multi_requests_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_image_cache_first_on_multi_requests_enable", obj, shopSetting);
                } else {
                    Object obj2 = ExperimentEntityUtiilKt.setting("ec_image_cache_first_on_multi_requests_enable", Boolean.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = obj2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.ImageSettings$cacheFirstOnMultiRequestsEnable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return (Boolean) shopSetting;
        }
    });
    public static final Lazy LJIILJJIL = LazyKt__LazyJVMKt.lazy((ImageSettings$maxCapacityOfBackgroundTimeRange$2) new Function0<Integer>() { // from class: com.bytedance.android.ec.core.imagex.ImageSettings$maxCapacityOfBackgroundTimeRange$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            Object shopSetting = 8;
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_image_max_capacity_of_background_time_range", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = OptSettingManager.getShopSetting("ec_image_max_capacity_of_background_time_range", obj, shopSetting);
                } else {
                    Object obj2 = ExperimentEntityUtiilKt.setting("ec_image_max_capacity_of_background_time_range", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting = obj2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.ImageSettings$maxCapacityOfBackgroundTimeRange$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return (Integer) shopSetting;
        }
    });
    public static final Lazy LJIILL = LazyKt__LazyJVMKt.lazy((ImageSettings$hitCacheMonitorSampleRate$2) new Function0<Float>() { // from class: com.bytedance.android.ec.core.imagex.ImageSettings$hitCacheMonitorSampleRate$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Float invoke() {
            Object objValueOf = Float.valueOf(0.5f);
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_image_hit_cache_monitor_sample_rate", Float.class, objValueOf, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    objValueOf = OptSettingManager.getShopSetting("ec_image_hit_cache_monitor_sample_rate", obj, objValueOf);
                } else {
                    Object obj2 = ExperimentEntityUtiilKt.setting("ec_image_hit_cache_monitor_sample_rate", Float.class, objValueOf, Setting.INSTANCE.isSticky());
                    if (obj2 == null) {
                        Intrinsics.throwNpe();
                    }
                    objValueOf = obj2;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.ImageSettings$hitCacheMonitorSampleRate$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return (Float) objValueOf;
        }
    });
    public static final Lazy LJIILLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(151));
    public static final Lazy LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(150));
    public static final Lazy LJIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(152));

    public static HashMap LIZJ() {
        return (HashMap) LJIIJ.getValue();
    }

    public static boolean LIZLLL() {
        return ((Boolean) LJIIIZ.getValue()).booleanValue();
    }

    public final boolean getStoreLynxOptEnable() {
        return ((Boolean) LJII.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object] */
    public static final HashMap<String, Object> LIZ() {
        ?? shopSetting;
        HashMap<String, Object> shopSetting2;
        HashMap<String, Object> map = new HashMap<>();
        map.put("ec_image_requested_url_cache_size", 4096);
        Boolean bool = Boolean.TRUE;
        map.put("ec_image_url_transform_cache_enable", bool);
        map.put("ec_image_url_transform_cache_size", 4096);
        map.put("ec_image_url_transform_async_enable", Boolean.FALSE);
        map.put("ec_store_lynx_image_opt_enable", bool);
        map.put("ec_image_preferred_size_offset", 30);
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_image_opt_configs", HashMap.class, map, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_image_opt_configs", obj, map);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_image_opt_configs", HashMap.class, map, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.ImageSettings", "getEC_IMAGE_OPT_CONFIGS", "java/lang/Throwable", ProfileManager.VERSION);
                shopSetting2 = map;
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_image_opt_configs");
                if (shopSetting == null || !(shopSetting instanceof HashMap)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_image_opt_configs", HashMap.class, map, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_image_opt_configs", obj2, map);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_image_opt_configs", HashMap.class, map, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ima2.ImageSettings", "getEC_IMAGE_OPT_CONFIGS", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = map;
                    }
                    C336040Czf.LIZLLL.put("ec_image_opt_configs", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ima2.ImageSettings", "getEC_IMAGE_OPT_CONFIGS", "java/lang/Exception", ProfileManager.VERSION);
                shopSetting2 = map;
            }
        }
        return shopSetting2;
    }

    public static final boolean LIZIZ() {
        Object shopSetting;
        Object shopSetting2 = Boolean.TRUE;
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("ec_image_opt_enable", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = OptSettingManager.getShopSetting("ec_image_opt_enable", obj, shopSetting2);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("ec_image_opt_enable", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    shopSetting2 = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.ImageSettings", "getEC_IMAGE_OPT_ENABLE", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("ec_image_opt_enable");
                if (shopSetting == null || !(shopSetting instanceof Boolean)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("ec_image_opt_enable", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("ec_image_opt_enable", obj2, shopSetting2);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("ec_image_opt_enable", Boolean.class, shopSetting2, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ima2.ImageSettings", "getEC_IMAGE_OPT_ENABLE", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = shopSetting2;
                    }
                    C336040Czf.LIZLLL.put("ec_image_opt_enable", shopSetting);
                }
                shopSetting2 = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ima2.ImageSettings", "getEC_IMAGE_OPT_ENABLE", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return ((Boolean) shopSetting2).booleanValue();
    }
}
