package com.bytedance.android.ec.model.sku;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuBizContext implements Serializable {

    @SerializedName("action_type")
    public final String actionType;

    @SerializedName("author_id")
    public final String authorId;

    @SerializedName("biz_identifier")
    public final String bizIdentifier;

    @SerializedName("detail_url")
    public final String detailUrl;

    @SerializedName("custom_property_list")
    public final String foodTakeoutCustomPropertyList;

    @SerializedName("sale_package_list")
    public final String foodTakeoutSalePackageList;

    @SerializedName("hot_sale_type")
    public final Integer hotSaleType;

    @SerializedName("is_group_buy")
    public final Boolean isGroupBuy;

    @SerializedName("item_id")
    public final String itemId;

    @SerializedName("ngroup_buy_token")
    public final String nGroupBuyToken;

    @SerializedName("order_url")
    public final String orderUrl;

    @SerializedName("live_room_id")
    public final String roomId;

    @SerializedName("scene_type")
    public final String sceneType;

    @SerializedName("sec_author_id")
    public final String secAuthorId;

    @SerializedName("sku_id")
    public final String skuId;

    public final SkuBizContext copy(String str, String str2, String str3, Boolean bool, String str4, String str5, String str6, String str7, String str8, Integer num, String str9, String str10, String str11, String str12, String str13) {
        return new SkuBizContext(str, str2, str3, bool, str4, str5, str6, str7, str8, num, str9, str10, str11, str12, str13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuBizContext)) {
            return false;
        }
        SkuBizContext skuBizContext = (SkuBizContext) obj;
        return Intrinsics.areEqual(this.authorId, skuBizContext.authorId) && Intrinsics.areEqual(this.secAuthorId, skuBizContext.secAuthorId) && Intrinsics.areEqual(this.roomId, skuBizContext.roomId) && Intrinsics.areEqual(this.isGroupBuy, skuBizContext.isGroupBuy) && Intrinsics.areEqual(this.orderUrl, skuBizContext.orderUrl) && Intrinsics.areEqual(this.itemId, skuBizContext.itemId) && Intrinsics.areEqual(this.actionType, skuBizContext.actionType) && Intrinsics.areEqual(this.sceneType, skuBizContext.sceneType) && Intrinsics.areEqual(this.skuId, skuBizContext.skuId) && Intrinsics.areEqual(this.hotSaleType, skuBizContext.hotSaleType) && Intrinsics.areEqual(this.detailUrl, skuBizContext.detailUrl) && Intrinsics.areEqual(this.nGroupBuyToken, skuBizContext.nGroupBuyToken) && Intrinsics.areEqual(this.bizIdentifier, skuBizContext.bizIdentifier) && Intrinsics.areEqual(this.foodTakeoutCustomPropertyList, skuBizContext.foodTakeoutCustomPropertyList) && Intrinsics.areEqual(this.foodTakeoutSalePackageList, skuBizContext.foodTakeoutSalePackageList);
    }

    public int hashCode() {
        String str = this.authorId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.secAuthorId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.roomId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isGroupBuy;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.orderUrl;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.itemId;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.actionType;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.sceneType;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.skuId;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num = this.hotSaleType;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        String str9 = this.detailUrl;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.nGroupBuyToken;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.bizIdentifier;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.foodTakeoutCustomPropertyList;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.foodTakeoutSalePackageList;
        return iHashCode14 + (str13 != null ? str13.hashCode() : 0);
    }

    public String toString() {
        return "SkuBizContext(authorId=" + this.authorId + ", secAuthorId=" + this.secAuthorId + ", roomId=" + this.roomId + ", isGroupBuy=" + this.isGroupBuy + ", orderUrl=" + this.orderUrl + ", itemId=" + this.itemId + ", actionType=" + this.actionType + ", sceneType=" + this.sceneType + ", skuId=" + this.skuId + ", hotSaleType=" + this.hotSaleType + ", detailUrl=" + this.detailUrl + ", nGroupBuyToken=" + this.nGroupBuyToken + ", bizIdentifier=" + this.bizIdentifier + ", foodTakeoutCustomPropertyList=" + this.foodTakeoutCustomPropertyList + ", foodTakeoutSalePackageList=" + this.foodTakeoutSalePackageList + ')';
    }

    public final String getActionType() {
        return this.actionType;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getBizIdentifier() {
        return this.bizIdentifier;
    }

    public final String getDetailUrl() {
        return this.detailUrl;
    }

    public final String getFoodTakeoutCustomPropertyList() {
        return this.foodTakeoutCustomPropertyList;
    }

    public final String getFoodTakeoutSalePackageList() {
        return this.foodTakeoutSalePackageList;
    }

    public final Integer getHotSaleType() {
        return this.hotSaleType;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getNGroupBuyToken() {
        return this.nGroupBuyToken;
    }

    public final String getOrderUrl() {
        return this.orderUrl;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getSceneType() {
        return this.sceneType;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public final Boolean isGroupBuy() {
        return this.isGroupBuy;
    }

    public SkuBizContext() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public SkuBizContext(String str, String str2, String str3, Boolean bool, String str4, String str5, String str6, String str7, String str8, Integer num, String str9, String str10, String str11, String str12, String str13) {
        this.authorId = str;
        this.secAuthorId = str2;
        this.roomId = str3;
        this.isGroupBuy = bool;
        this.orderUrl = str4;
        this.itemId = str5;
        this.actionType = str6;
        this.sceneType = str7;
        this.skuId = str8;
        this.hotSaleType = num;
        this.detailUrl = str9;
        this.nGroupBuyToken = str10;
        this.bizIdentifier = str11;
        this.foodTakeoutCustomPropertyList = str12;
        this.foodTakeoutSalePackageList = str13;
    }
}
