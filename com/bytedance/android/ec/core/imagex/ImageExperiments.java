package com.bytedance.android.ec.core.imagex;

import X.C02YJ;
import X.C02YK;
import X.C02YL;
import X.C404250FmO;
import X.C974050bLU;
import X.C974060bLV;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.mall.image.ECImageImmediatePriorityConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes.dex */
public final class ImageExperiments {
    public static final ImageExperiments LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;
    public static final Lazy LJII;
    public static final Lazy LJIIIIZZ;
    public static final Lazy LJIIIZ;
    public static final Lazy LJIIJ;
    public static final Lazy LJIIJJI;
    public static final Lazy LJIIL;
    public static final Lazy LJIILIIL;
    public static final Lazy LJIILJJIL;
    public static final Lazy LJIILL;
    public static final Lazy LJIILLIIL;
    public static final Lazy LJIIZILJ;
    public static final Lazy LJIJ;
    public static final C974050bLU LJIJI;
    public static final Lazy LJIJJ;
    public static final Lazy LJIJJLI;

    public static HashMap LIZ() {
        return (HashMap) LJII.getValue();
    }

    public static final int LIZIZ() {
        Object value;
        Object value2;
        Object hostSettings = 1;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_image_url_transform_enable", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ec_image_url_transform_enable", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_image_url_transform_enable", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ImageExperiments.class, "decodeRGB565Config", "getDecodeRGB565Config()Lcom/bytedance/android/ec/core/imagex/ECImageCustomDecodeRGBConfig;", 0);
        Reflection.property1(propertyReference1Impl);
        LIZIZ = new KProperty[]{propertyReference1Impl};
        LIZ = new ImageExperiments();
        LIZJ = LazyKt__LazyJVMKt.lazy((ImageExperiments$urlTransformEnable$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.imagex.ImageExperiments$urlTransformEnable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean z = true;
                if (ImageExperiments.LIZIZ() != 1) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        LIZLLL = LazyKt__LazyJVMKt.lazy((ImageExperiments$urlTransformConfigKeys$2) new Function0<HashMap<String, Object>>() { // from class: com.bytedance.android.ec.core.imagex.ImageExperiments$urlTransformConfigKeys$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ HashMap<String, Object> invoke() {
                Object value;
                Object value2;
                ImageExperiments imageExperiments = ImageExperiments.LIZ;
                Object map = new HashMap();
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_image_url_transform_abtest_map", map, true)) == null) {
                        value2 = map;
                    }
                    map = OptSettingManager.getHostSettings("ec_image_url_transform_abtest_map", value2, map);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_image_url_transform_abtest_map", map, true)) != null) {
                        map = value;
                    }
                }
                return (HashMap) map;
            }
        });
        LJ = LazyKt__LazyJVMKt.lazy((ImageExperiments$imageRenderMonitorEnable$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.imagex.ImageExperiments$imageRenderMonitorEnable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                Object value;
                Object value2;
                ImageExperiments imageExperiments = ImageExperiments.LIZ;
                boolean z = false;
                Object hostSettings = 0;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_image_set_monitor_enable", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("ec_image_set_monitor_enable", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_image_set_monitor_enable", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                if (((Number) hostSettings).intValue() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
        LJFF = LazyKt__LazyJVMKt.lazy((ImageExperiments$ecImageMiddlewareUrlEditCacheEnable$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.imagex.ImageExperiments$ecImageMiddlewareUrlEditCacheEnable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                Object value;
                Object value2;
                boolean z = false;
                Object hostSettings = 0;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_image_middleware_url_edit_cache_enable", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("ec_image_middleware_url_edit_cache_enable", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_image_middleware_url_edit_cache_enable", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                if (1 == ((Number) hostSettings).intValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
        LJI = LazyKt__LazyJVMKt.lazy((ImageExperiments$ecImageMiddlewareUrlEditCacheSize$2) new Function0<Integer>() { // from class: com.bytedance.android.ec.core.imagex.ImageExperiments$ecImageMiddlewareUrlEditCacheSize$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                Object value;
                Object value2;
                Object hostSettings = 0;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_image_middleware_url_edit_cache_size", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("ec_image_middleware_url_edit_cache_size", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_image_middleware_url_edit_cache_size", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                return Integer.valueOf(Math.max(1, ((Number) hostSettings).intValue()));
            }
        });
        LJII = LazyKt__LazyJVMKt.lazy((ImageExperiments$all$2) new Function0<HashMap<String, Integer>>() { // from class: com.bytedance.android.ec.core.imagex.ImageExperiments$all$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ HashMap<String, Integer> invoke() {
                return MapsKt__MapsKt.hashMapOf(TuplesKt.to("ec_image_url_transform_enable", Integer.valueOf(ImageExperiments.LIZIZ())));
            }
        });
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy((ImageExperiments$ecImageHostReplaceOptEnable$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.imagex.ImageExperiments$ecImageHostReplaceOptEnable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                Object value;
                Object value2;
                boolean z = false;
                Object hostSettings = 0;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_image_host_replace_opt_enable", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("ec_image_host_replace_opt_enable", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_image_host_replace_opt_enable", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                if (1 == ((Number) hostSettings).intValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
        LJIIIZ = LazyKt__LazyJVMKt.lazy((ImageExperiments$ecImageSlcLoaderHookerEnable$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.imagex.ImageExperiments$ecImageSlcLoaderHookerEnable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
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
                return (Boolean) hostSettings;
            }
        });
        LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(149));
        LJIIJJI = LazyKt__LazyJVMKt.lazy((ImageExperiments$ecSliceImageRequestBuildCacheOpt$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.imagex.ImageExperiments$ecSliceImageRequestBuildCacheOpt$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                Object value;
                Object value2;
                boolean z = false;
                Object hostSettings = 0;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_slice_image_request_build_cache_opt", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("ec_slice_image_request_build_cache_opt", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_slice_image_request_build_cache_opt", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                if (1 == ((Number) hostSettings).intValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
        LJIIL = LazyKt__LazyJVMKt.lazy((ImageExperiments$ecImageAsyncPrefetchEnable$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.imagex.ImageExperiments$ecImageAsyncPrefetchEnable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                Object value;
                Object value2;
                boolean z = false;
                Object hostSettings = 0;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_image_async_prefetch_enable", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("ec_image_async_prefetch_enable", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_image_async_prefetch_enable", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                if (1 == ((Number) hostSettings).intValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
        LJIILIIL = LazyKt__LazyJVMKt.lazy((ImageExperiments$ecImageUrlParseStringBuilderOpt$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.imagex.ImageExperiments$ecImageUrlParseStringBuilderOpt$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                Object value;
                Object value2;
                boolean z = false;
                Object hostSettings = 0;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_image_url_parse_string_builder_opt", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("ec_image_url_parse_string_builder_opt", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_image_url_parse_string_builder_opt", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                if (1 == ((Number) hostSettings).intValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
        LJIILJJIL = LazyKt__LazyJVMKt.lazy((ImageExperiments$ecImageMultiRequestBuilderOpt$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.imagex.ImageExperiments$ecImageMultiRequestBuilderOpt$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                Object value;
                Object value2;
                boolean z = false;
                Object hostSettings = 0;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_image_multi_request_builder_opt", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("ec_image_multi_request_builder_opt", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_image_multi_request_builder_opt", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                if (1 == ((Number) hostSettings).intValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
        LJIILL = LazyKt__LazyJVMKt.lazy((ImageExperiments$ecSliceImageRequestBuildCacheSize$2) new Function0<Integer>() { // from class: com.bytedance.android.ec.core.imagex.ImageExperiments$ecSliceImageRequestBuildCacheSize$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                Object value;
                Object value2;
                Object hostSettings = 0;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_slice_image_request_build_cache_size", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("ec_slice_image_request_build_cache_size", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_slice_image_request_build_cache_size", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                int iIntValue = ((Number) hostSettings).intValue();
                if (iIntValue <= 0) {
                    iIntValue = 256;
                } else if (iIntValue > 2048) {
                    iIntValue = 2048;
                }
                return Integer.valueOf(iIntValue);
            }
        });
        LJIILLIIL = LazyKt__LazyJVMKt.lazy((ImageExperiments$ecImageRequestBuildCacheSize$2) new Function0<Integer>() { // from class: com.bytedance.android.ec.core.imagex.ImageExperiments$ecImageRequestBuildCacheSize$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                Object value;
                Object value2;
                Object hostSettings = 0;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_image_request_build_cache_size", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("ec_image_request_build_cache_size", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_image_request_build_cache_size", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                int iIntValue = ((Number) hostSettings).intValue();
                if (iIntValue <= 0) {
                    iIntValue = 128;
                } else if (iIntValue > 2048) {
                    iIntValue = 2048;
                }
                return Integer.valueOf(iIntValue);
            }
        });
        LJIIZILJ = LazyKt__LazyJVMKt.lazy((ImageExperiments$useNewLynxImageConfig$2) new Function0<C02YL>() { // from class: com.bytedance.android.ec.core.imagex.ImageExperiments$useNewLynxImageConfig$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C02YL invoke() {
                Object value;
                Object value2;
                Object c02yl = new C02YL();
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_use_new_lynx_image_config", c02yl, true)) == null) {
                        value2 = c02yl;
                    }
                    c02yl = OptSettingManager.getHostSettings("ec_use_new_lynx_image_config", value2, c02yl);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_use_new_lynx_image_config", c02yl, true)) != null) {
                        c02yl = value;
                    }
                }
                return (C02YL) c02yl;
            }
        });
        LJIJ = LazyKt__LazyJVMKt.lazy((ImageExperiments$decodeRGB565Enable$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.imagex.ImageExperiments$decodeRGB565Enable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                Object value;
                Object value2;
                boolean z = false;
                Object hostSettings = 0;
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_image_decode_rgb_565_enable", hostSettings, true)) == null) {
                        value2 = hostSettings;
                    }
                    hostSettings = OptSettingManager.getHostSettings("ec_image_decode_rgb_565_enable", value2, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_image_decode_rgb_565_enable", hostSettings, true)) != null) {
                        hostSettings = value;
                    }
                }
                if (((Number) hostSettings).intValue() == 1) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
        LJIJI = C974060bLV.LIZJ("ec_image_decode_rgb_565_config", new C404250FmO(null, null, null, null), (ImageExperiments$decodeRGB565Config$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.imagex.ImageExperiments$decodeRGB565Config$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                ImageExperiments.LIZ.getClass();
                return Boolean.valueOf(((Boolean) ImageExperiments.LJIJ.getValue()).booleanValue());
            }
        });
        LJIJJ = LazyKt__LazyJVMKt.lazy((ImageExperiments$immediatePriorityConfig$2) new Function0<ECImageImmediatePriorityConfig>() { // from class: com.bytedance.android.ec.core.imagex.ImageExperiments$immediatePriorityConfig$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ECImageImmediatePriorityConfig invoke() {
                Object value;
                Object value2;
                Object eCImageImmediatePriorityConfig = new ECImageImmediatePriorityConfig();
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_image_immediate_priority_config", eCImageImmediatePriorityConfig, true)) == null) {
                        value2 = eCImageImmediatePriorityConfig;
                    }
                    eCImageImmediatePriorityConfig = OptSettingManager.getHostSettings("ec_image_immediate_priority_config", value2, eCImageImmediatePriorityConfig);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_image_immediate_priority_config", eCImageImmediatePriorityConfig, true)) != null) {
                        eCImageImmediatePriorityConfig = value;
                    }
                }
                return (ECImageImmediatePriorityConfig) eCImageImmediatePriorityConfig;
            }
        });
        LJIJJLI = LazyKt__LazyJVMKt.lazy((ImageExperiments$imageSRProcessConfig$2) new Function0<C02YK>() { // from class: com.bytedance.android.ec.core.imagex.ImageExperiments$imageSRProcessConfig$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C02YK invoke() {
                Object value;
                Object value2;
                Object c02yk = new C02YK();
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_image_sr_process_config", c02yk, true)) == null) {
                        value2 = c02yk;
                    }
                    c02yk = OptSettingManager.getHostSettings("ec_image_sr_process_config", value2, c02yk);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_image_sr_process_config", c02yk, true)) != null) {
                        c02yk = value;
                    }
                }
                return (C02YK) c02yk;
            }
        });
    }

    public static boolean LIZJ(String str, String str2, String str3) {
        List<C02YJ> rules;
        Lazy lazy = LJIJJ;
        List<C02YJ> rules2 = ((ECImageImmediatePriorityConfig) lazy.getValue()).getRules();
        if (rules2 != null && !rules2.isEmpty() && str3 != null && str3.length() != 0 && (rules = ((ECImageImmediatePriorityConfig) lazy.getValue()).getRules()) != null) {
            Iterator<C02YJ> it = rules.iterator();
            while (it.hasNext()) {
                if (it.next().LIZ(str, str2, str3)) {
                    return true;
                }
            }
        }
        return false;
    }
}
