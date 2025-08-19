package X;

import com.bytedance.android.ec.core.monitor.ECBusinessMonitor;
import com.bytedance.android.ec.model.response.anchorv3.PromotionLogPbData;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionPackResponse;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D8m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338450D8m {
    public static final void LIZ(PromotionPackResponse response) {
        String imprId;
        PromotionProductStruct promotionProductStruct;
        PromotionProductBaseStruct baseInfo;
        PromotionProductStruct promotionProductStruct2;
        Intrinsics.checkNotNullParameter(response, "response");
        PromotionLogPbData logPb = response.getLogPb();
        if (logPb == null || (imprId = logPb.getImprId()) == null) {
            imprId = "";
        }
        List<PromotionProductStruct> promotions = response.getPromotions();
        if (promotions != null && !promotions.isEmpty()) {
            List<PromotionProductStruct> promotions2 = response.getPromotions();
            if (promotions2 == null || (promotionProductStruct2 = (PromotionProductStruct) CollectionsKt___CollectionsKt.firstOrNull((List) promotions2)) == null || promotionProductStruct2.getProductPrice() == null) {
                ECBusinessMonitor.INSTANCE.monitorApiResponseWithWrongField("/shop/promotion/pack/inner", imprId, "promotions[0].product_price", "presence", null, null);
            }
            List<PromotionProductStruct> promotions3 = response.getPromotions();
            if (promotions3 == null || (promotionProductStruct = (PromotionProductStruct) CollectionsKt___CollectionsKt.firstOrNull((List) promotions3)) == null || (baseInfo = promotionProductStruct.getBaseInfo()) == null || baseInfo.getProductId() == null) {
                ECBusinessMonitor.INSTANCE.monitorApiResponseWithWrongField("/shop/promotion/pack/inner", imprId, "promotions[0].base_info.product_id", "presence", null, null);
                return;
            }
            return;
        }
        ECBusinessMonitor.INSTANCE.monitorApiResponseWithWrongField("/shop/promotion/pack/inner", imprId, "promotions", "presence", null, null);
    }
}
