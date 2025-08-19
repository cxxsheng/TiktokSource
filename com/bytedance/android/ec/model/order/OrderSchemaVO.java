package com.bytedance.android.ec.model.order;

import com.bytedance.android.ec.model.ClickButtonParam;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderSchemaVO {
    public final AdParams adParams;
    public final int index;
    public final boolean isUserJoinActivity;
    public final ClickButtonParam mClickButtonParam;
    public final PromotionProductStruct mPromotion;
    public final ECOrderTrackerData orderTrackerData;
    public final String passThroughEventData;
    public final ProductDetailPageParams productDetailPageParams;
    public final SkuOrderParams skuOrderParams;

    public final OrderSchemaVO copy(ECOrderTrackerData eCOrderTrackerData, ProductDetailPageParams productDetailPageParams, PromotionProductStruct promotionProductStruct, boolean z, String str, int i, ClickButtonParam clickButtonParam, AdParams adParams, SkuOrderParams skuOrderParams) {
        return new OrderSchemaVO(eCOrderTrackerData, productDetailPageParams, promotionProductStruct, z, str, i, clickButtonParam, adParams, skuOrderParams);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderSchemaVO)) {
            return false;
        }
        OrderSchemaVO orderSchemaVO = (OrderSchemaVO) obj;
        return Intrinsics.areEqual(this.orderTrackerData, orderSchemaVO.orderTrackerData) && Intrinsics.areEqual(this.productDetailPageParams, orderSchemaVO.productDetailPageParams) && Intrinsics.areEqual(this.mPromotion, orderSchemaVO.mPromotion) && this.isUserJoinActivity == orderSchemaVO.isUserJoinActivity && Intrinsics.areEqual(this.passThroughEventData, orderSchemaVO.passThroughEventData) && this.index == orderSchemaVO.index && Intrinsics.areEqual(this.mClickButtonParam, orderSchemaVO.mClickButtonParam) && Intrinsics.areEqual(this.adParams, orderSchemaVO.adParams) && Intrinsics.areEqual(this.skuOrderParams, orderSchemaVO.skuOrderParams);
    }

    public int hashCode() {
        ECOrderTrackerData eCOrderTrackerData = this.orderTrackerData;
        int iHashCode = (eCOrderTrackerData == null ? 0 : eCOrderTrackerData.hashCode()) * 31;
        ProductDetailPageParams productDetailPageParams = this.productDetailPageParams;
        int iHashCode2 = (iHashCode + (productDetailPageParams == null ? 0 : productDetailPageParams.hashCode())) * 31;
        PromotionProductStruct promotionProductStruct = this.mPromotion;
        int iHashCode3 = (((iHashCode2 + (promotionProductStruct == null ? 0 : promotionProductStruct.hashCode())) * 31) + (this.isUserJoinActivity ? 1231 : 1237)) * 31;
        String str = this.passThroughEventData;
        int iHashCode4 = (((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.index) * 31;
        ClickButtonParam clickButtonParam = this.mClickButtonParam;
        int iHashCode5 = (iHashCode4 + (clickButtonParam == null ? 0 : clickButtonParam.hashCode())) * 31;
        AdParams adParams = this.adParams;
        int iHashCode6 = (iHashCode5 + (adParams == null ? 0 : adParams.hashCode())) * 31;
        SkuOrderParams skuOrderParams = this.skuOrderParams;
        return iHashCode6 + (skuOrderParams != null ? skuOrderParams.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderSchemaVO(orderTrackerData=");
        sb.append(this.orderTrackerData);
        sb.append(", productDetailPageParams=");
        sb.append(this.productDetailPageParams);
        sb.append(", mPromotion=");
        sb.append(this.mPromotion);
        sb.append(", isUserJoinActivity=");
        sb.append(this.isUserJoinActivity);
        sb.append(", passThroughEventData=");
        sb.append(this.passThroughEventData);
        sb.append(", index=");
        sb.append(this.index);
        sb.append(", mClickButtonParam=");
        sb.append(this.mClickButtonParam);
        sb.append(", adParams=");
        sb.append(this.adParams);
        sb.append(", skuOrderParams=");
        sb.append(this.skuOrderParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AdParams getAdParams() {
        return this.adParams;
    }

    public final int getIndex() {
        return this.index;
    }

    public final ClickButtonParam getMClickButtonParam() {
        return this.mClickButtonParam;
    }

    public final PromotionProductStruct getMPromotion() {
        return this.mPromotion;
    }

    public final ECOrderTrackerData getOrderTrackerData() {
        return this.orderTrackerData;
    }

    public final String getPassThroughEventData() {
        return this.passThroughEventData;
    }

    public final ProductDetailPageParams getProductDetailPageParams() {
        return this.productDetailPageParams;
    }

    public final SkuOrderParams getSkuOrderParams() {
        return this.skuOrderParams;
    }

    public final boolean isUserJoinActivity() {
        return this.isUserJoinActivity;
    }

    public OrderSchemaVO() {
        this(null, null, null, true, null, -1, null, null, null);
    }

    public OrderSchemaVO(ECOrderTrackerData eCOrderTrackerData, ProductDetailPageParams productDetailPageParams, PromotionProductStruct promotionProductStruct, boolean z, String str, int i, ClickButtonParam clickButtonParam, AdParams adParams, SkuOrderParams skuOrderParams) {
        this.orderTrackerData = eCOrderTrackerData;
        this.productDetailPageParams = productDetailPageParams;
        this.mPromotion = promotionProductStruct;
        this.isUserJoinActivity = z;
        this.passThroughEventData = str;
        this.index = i;
        this.mClickButtonParam = clickButtonParam;
        this.adParams = adParams;
        this.skuOrderParams = skuOrderParams;
    }
}
