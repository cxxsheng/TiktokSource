package X;

import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.sku.DefaultSelect;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.model.sku.SkuPoiInfo;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.sku.inner.controller.SkuYataSelfSaveBizFieldsCacheController;
import com.bytedance.android.shopping.sku.params.schema.SkuBizContext;
import com.bytedance.android.shopping.sku.params.schema.SkuClientParams;
import com.bytedance.android.shopping.sku.params.schema.SkuProductInfo;
import com.bytedance.android.shopping.sku.params.schema.SkuSchemaParams;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DgI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C349510DgI {
    public final SkuSchemaParams LIZ;
    public final SkuParams LIZIZ;

    public C349510DgI(SkuSchemaParams skuSchemaParams, SkuParams skuParams) {
        String skuId;
        String lastSelectedSkuId;
        Integer type;
        String string;
        Intrinsics.checkNotNullParameter(skuSchemaParams, "skuSchemaParams");
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        this.LIZ = skuSchemaParams;
        this.LIZIZ = skuParams;
        SkuProductInfo productInfo = skuSchemaParams.getProductInfo();
        DefaultSelect defaultSelect = skuParams.getDefaultSelect();
        if (defaultSelect != null) {
            skuId = defaultSelect.getSkuId();
        } else {
            skuId = null;
        }
        if ((skuId instanceof String) && skuId != null) {
            productInfo.appendOrReplaceParams("hot_sale_sku_id", skuId);
        }
        SkuBizContext bizContext = skuSchemaParams.getBizContext();
        DefaultSelect defaultSelect2 = skuParams.getDefaultSelect();
        if (defaultSelect2 != null) {
            lastSelectedSkuId = defaultSelect2.getLastSelectedSkuId();
        } else {
            lastSelectedSkuId = null;
        }
        bizContext.appendOrReplaceParams("sku_id", lastSelectedSkuId);
        DefaultSelect defaultSelect3 = skuParams.getDefaultSelect();
        if (defaultSelect3 != null) {
            type = defaultSelect3.getType();
        } else {
            type = null;
        }
        bizContext.appendOrReplaceParams("hot_sale_type", type);
        bizContext.appendOrReplaceParams("auto_apply_coupon", Boolean.valueOf(skuParams.getApplyCoupon() == 1 && ECSettingKeys.getIESEC_AUTO_COUPON_OPT_AB() == 0));
        SkuClientParams clientParams = skuSchemaParams.getClientParams();
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        clientParams.appendOrReplaceParams("panel_width", Integer.valueOf(C922203cH.LIZ(Integer.valueOf(C349550DgM.LIZ(eCAppInfoService.getCurrentActivity()).LIZ))));
        clientParams.appendOrReplaceParams("panel_height", Integer.valueOf(C922203cH.LIZ(Integer.valueOf(C349550DgM.LIZ(eCAppInfoService.getCurrentActivity()).LIZIZ))));
        C349520DgJ c349520DgJ = SkuYataSelfSaveBizFieldsCacheController.LIZ;
        String promotionId = skuParams.getPromotionId();
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        HashMap<String, Object> map = SkuYataSelfSaveBizFieldsCacheController.LIZ.get(promotionId);
        clientParams.appendOrReplaceParams("sku_last_biz_fields", ECHybridGsonUtilKt.toJSONString(map == null ? null : map));
        Integer specMode = skuParams.getSpecMode();
        clientParams.appendOrReplaceParams("spec_mode", specMode instanceof Integer ? specMode : null);
        Long specModeTime = skuParams.getSpecModeTime();
        if (specModeTime != null) {
            string = specModeTime.toString();
        } else {
            string = null;
        }
        clientParams.appendOrReplaceParams("spec_mode_time", string instanceof String ? string : null);
        SkuPoiInfo poiInfo = skuParams.getPoiInfo();
        clientParams.appendOrReplaceParams("poi_info", poiInfo instanceof SkuPoiInfo ? poiInfo : null);
    }
}
