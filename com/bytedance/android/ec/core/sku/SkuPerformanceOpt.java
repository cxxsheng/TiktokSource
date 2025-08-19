package com.bytedance.android.ec.core.sku;

import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.shopping.api.host.IECABHostService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SkuPerformanceOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SkuPerformanceOpt$skuDisableApt$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.sku.SkuPerformanceOpt$skuDisableApt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ECSettingKeys.getIESEC_SKU_DISABLE_APT());
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Map<String, ? extends Object>>() { // from class: com.bytedance.android.ec.core.sku.SkuPerformanceOpt$performanceAB$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke() {
            IECABHostService iECHostABService;
            IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class);
            if (iEShoppingHostService != null && (iECHostABService = iEShoppingHostService.getIECHostABService()) != null) {
                return iECHostABService.getValues(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ec_sku_slice_enable_layout_dirty_opt", "ec_sku_slice_enable_layout_param_opt", "ec_sku_slice_enable_style_merge_opt", "ec_sku_load_on_boot_finish", "ec_sku_client_opt", "iesec_enable_schema_diff_report"}));
            }
            return null;
        }
    });

    public static Map LIZIZ() {
        return (Map) LIZIZ.getValue();
    }

    public static boolean LIZ() {
        Map mapLIZIZ = LIZIZ();
        if (mapLIZIZ != null) {
            return Intrinsics.areEqual(mapLIZIZ.get("ec_sku_client_opt"), (Object) 1);
        }
        return false;
    }
}
