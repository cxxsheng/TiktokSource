package com.bytedance.android.ec.core.imagex;

import X.C648502Ye;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class ImageExperimentsKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ImageExperimentsKt$ecLegouFirstScreenImagePreloadEnable$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.imagex.ImageExperimentsKt$ecLegouFirstScreenImagePreloadEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object value;
            Object value2;
            boolean z = false;
            Object hostSettings = 0;
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_legou_first_screen_image_preload_enable", hostSettings, true)) == null) {
                    value2 = hostSettings;
                }
                hostSettings = OptSettingManager.getHostSettings("ec_legou_first_screen_image_preload_enable", value2, hostSettings);
            } else {
                IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_legou_first_screen_image_preload_enable", hostSettings, true)) != null) {
                    hostSettings = value;
                }
            }
            if (1 == ((Number) hostSettings).intValue()) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ImageExperimentsKt$ecLegouFirstScreenImagePreloadConfig$2) new Function0<C648502Ye>() { // from class: com.bytedance.android.ec.core.imagex.ImageExperimentsKt$ecLegouFirstScreenImagePreloadConfig$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C648502Ye invoke() {
            Object value;
            Object value2;
            Object c648502Ye = new C648502Ye();
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_legou_first_screen_image_preload_config", c648502Ye, true)) == null) {
                    value2 = c648502Ye;
                }
                c648502Ye = OptSettingManager.getHostSettings("ec_legou_first_screen_image_preload_config", value2, c648502Ye);
            } else {
                IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_legou_first_screen_image_preload_config", c648502Ye, true)) != null) {
                    c648502Ye = value;
                }
            }
            return (C648502Ye) c648502Ye;
        }
    });
}
