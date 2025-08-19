package com.bytedance.android.ec.core.utils;

import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.ProductPoiInfoHelper;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.model.event.RefreshSelectedPoiInfoEvent;
import com.bytedance.android.ec.model.response.ProductSelectPoiInfo;
import com.bytedance.android.ec.model.sku.SkuPoiInfo;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ProductPoiInfoHelper {
    public static SkuPoiInfo anchorApiSkuPoiInfo;
    public static ProductSelectPoiInfo poiData;
    public static final ProductPoiInfoHelper INSTANCE = new ProductPoiInfoHelper();
    public static IECJsEventSubscriber jsEventSubscriber = new IECJsEventSubscriber() { // from class: X.0DTO
        @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
        public void onReceiveJsEvent(JSONObject params) {
            Intrinsics.checkNotNullParameter(params, "params");
            if (StringUtilsKt.isNonNullOrEmpty(params.optString("poi_name")) && StringUtilsKt.isNonNullOrEmpty(params.optString("address"))) {
                ProductSelectPoiInfo productSelectPoiInfo = new ProductSelectPoiInfo();
                productSelectPoiInfo.setPoiId(params.optString("poi_id"));
                productSelectPoiInfo.setPoiName(params.optString("poi_name"));
                productSelectPoiInfo.setDistance(Double.valueOf(params.optDouble("distance")));
                productSelectPoiInfo.setDistanceDesc(params.optString("distance_desc"));
                productSelectPoiInfo.setAddress(params.optString("address"));
                productSelectPoiInfo.setPoiPhone(params.optString("poi_phone"));
                productSelectPoiInfo.setParamsObj(StringExtensionsKt.LJFF(params));
                ProductPoiInfoHelper.poiData = productSelectPoiInfo;
                EventBusWrapper.post(new RefreshSelectedPoiInfoEvent(ProductPoiInfoHelper.INSTANCE.getPoiData()));
            }
        }
    };

    public final SkuPoiInfo getAnchorApiSkuPoiInfo() {
        return anchorApiSkuPoiInfo;
    }

    public final IECJsEventSubscriber getJsEventSubscriber() {
        return jsEventSubscriber;
    }

    public final ProductSelectPoiInfo getPoiData() {
        return poiData;
    }

    public final ProductSelectPoiInfo getSelectPoiInfo() {
        return poiData;
    }

    public final void clearSelectedData() {
        poiData = null;
        anchorApiSkuPoiInfo = null;
    }

    public final String getPoiSelectedId() {
        ProductSelectPoiInfo productSelectPoiInfo = poiData;
        if (productSelectPoiInfo != null) {
            return productSelectPoiInfo.getPoiId();
        }
        return null;
    }

    public final void setSkuPoiInfoForAnchorApi(SkuPoiInfo skuPoiInfo) {
        anchorApiSkuPoiInfo = skuPoiInfo;
    }
}
