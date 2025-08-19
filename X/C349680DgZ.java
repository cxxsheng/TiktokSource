package X;

import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.local.api.buynow.IDebugShoppingService;
import com.bytedance.android.ec.local.api.buynow.SkuUltimateBuyDebugConfig;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0DgZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C349680DgZ {
    public static final List<Integer> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101, 201, 301});

    public static boolean LIZ(int i, int i2, int i3) {
        SkuUltimateBuyDebugConfig skuUltimateBuyDebugConfig;
        IDebugShoppingService iDebugShoppingServiceDebugShopping;
        IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
        if (eCLocalService != null && (iDebugShoppingServiceDebugShopping = eCLocalService.debugShopping()) != null) {
            skuUltimateBuyDebugConfig = iDebugShoppingServiceDebugShopping.getSkuUltimateBuyDebugConfig();
        } else {
            skuUltimateBuyDebugConfig = null;
        }
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (eCAppInfoService.isDebugOrLocalTest() && skuUltimateBuyDebugConfig != null && skuUltimateBuyDebugConfig.forceUltimateBuy()) {
            SkuCommonLog.LIZJ("UltimateBuySkuCheckHelper", "force_ultimate_buy");
            return true;
        }
        if (eCAppInfoService.isDebugOrLocalTest() && skuUltimateBuyDebugConfig != null && (skuUltimateBuyDebugConfig.forceYataSku() || skuUltimateBuyDebugConfig.forceOnlineSku() || skuUltimateBuyDebugConfig.forceOnlineBuyNow())) {
            SkuCommonLog.LIZJ("UltimateBuySkuCheckHelper", "force_yata_sku or force_online_sku  or force_online_buynow, so not ultimate buy");
            return false;
        }
        if (i <= 0 || !LIZ.contains(Integer.valueOf(i2)) || i3 != 1) {
            return false;
        }
        return true;
    }
}
