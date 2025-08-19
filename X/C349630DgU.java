package X;

import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.model.sku.SkuParamsKt;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.ultimate.UltimateBuyParams;
import com.bytedance.android.shopping.api.ultimate.UltimateBuyStyleParams;
import com.bytedance.android.shopping.data.api.IECBuyNowService;
import com.bytedance.android.shopping.sku.common.ability.SkuAbilityType;
import com.bytedance.android.shopping.sku.common.utils.SkuBuyNowPanelHeightHelper;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DgU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C349630DgU {
    public static int LIZ(SkuParams skuParams) {
        Lazy lazy = SkuBuyNowPanelHeightHelper.LIZ;
        return SkuBuyNowPanelHeightHelper.LIZ(skuParams.getHeightPercent(), String.valueOf(skuParams.getSceneType()));
    }

    public static String LIZIZ(SkuParams skuParams, int i) {
        IECBuyNowService buyNowService;
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        LIZJ(skuParams, false, false);
        UltimateBuyParams ultimateBuyParams = new UltimateBuyParams(null, new C349490DgG(skuParams, true).LIZ(), i, 0, skuParams, 0);
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null && (buyNowService = iEShoppingService.getBuyNowService()) != null) {
            return IECBuyNowService.DefaultImpls.getUltimateRequestForDiff$default(buyNowService, null, null, ultimateBuyParams, new UltimateBuyStyleParams(LIZ(skuParams), Float.valueOf(SkuParamsKt.adjustValid(skuParams.getMaskAlpha()))), null, 1, null);
        }
        return null;
    }

    public static void LIZJ(SkuParams skuParams, boolean z, boolean z2) {
        SkuAbilityType skuAbilityType = SkuAbilityType.BUYNOW;
        C349900Dgv.LIZ(skuAbilityType, skuParams, z);
        new C348350DeQ(skuAbilityType, skuParams, z2).LIZ();
    }
}
