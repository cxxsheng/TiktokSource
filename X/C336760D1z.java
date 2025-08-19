package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.ec.model.order.UltimateBuySingleSkuParams;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.data.api.IECSkuYataService;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0D1z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336760D1z {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(IOrderSchema orderSchema, String productId, String promotionId, String promotionSource, List list, String detailUrl) {
        IECSkuYataService skuYataService;
        float fFloatValue;
        Float floatOrNull;
        Intrinsics.checkNotNullParameter(orderSchema, "orderSchema");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(promotionSource, "promotionSource");
        Intrinsics.checkNotNullParameter(detailUrl, "detailUrl");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("promotion_source", promotionSource);
        jSONObject.put("product_id", productId);
        jSONObject.put("promotion_id", promotionId);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null && (skuYataService = iEShoppingService.getSkuYataService()) != null) {
            String queryParam = orderSchema.getQueryParam("mask_alpha");
            if (queryParam != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(queryParam)) != null) {
                fFloatValue = floatOrNull.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            IECSkuYataService.DefaultImpls.generateForUltimateSingleSkuParams$default(skuYataService, orderSchema, new UltimateBuySingleSkuParams(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, promotionId, 201, null, null, list, detailUrl, null, null, null, Float.valueOf(fFloatValue), 920, null), (Function0) null, 4, (Object) null);
        }
    }
}
