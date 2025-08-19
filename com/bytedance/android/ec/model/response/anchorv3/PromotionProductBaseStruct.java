package com.bytedance.android.ec.model.response.anchorv3;

import X.C338610D9c;
import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PromotionProductBaseStruct implements Serializable {
    public static final C338610D9c Companion = new Object() { // from class: X.0D9c
    };

    @SerializedName("bmp_seller_type")
    public final String bmpSellerType;

    @SerializedName("bmp_source")
    public final String bmpSource;

    @SerializedName("bmp_vertical_market")
    public final String bmpVerticalType;

    @SerializedName("brand_icon")
    public final ECUrlModel brandIcon;

    @SerializedName("is_hide_sales")
    public final Boolean hideSales;

    @SerializedName("image_activity")
    public ProductImageActivityStruct imageActivity;

    @SerializedName("images")
    public List<? extends ECUrlModel> images;

    @SerializedName("is_hide_product")
    public final Boolean isHideProduct;

    @SerializedName("presell_type")
    public final int preSellType;

    @SerializedName("price")
    public PromotionProductPrice price;

    @SerializedName("product_icon")
    public final ECUrlModel productIcon;

    @SerializedName("product_icon_link")
    public final String productIconLink;

    @SerializedName("product_id")
    public final String productId;

    @SerializedName("biz_kind")
    public final int productKind;

    @SerializedName("product_type")
    public int productType;

    @SerializedName("promotion_id")
    public String promotionId;

    @SerializedName("promotion_source")
    public final Integer promotionSource;

    @SerializedName("promotion_source_text")
    public final String promotionSourceText;

    @SerializedName("sale_type")
    public Long saleType;

    @SerializedName("sales")
    public Long sales;

    @SerializedName("sales_info")
    public final SalesInfoStruct salesInfo;

    @SerializedName("selling_point_info")
    public final List<SellingPointInfoStruct> sellingPointInfo;

    @SerializedName("shop_id")
    public final String shopId;

    @SerializedName("sku_id")
    public final String skuId;

    @SerializedName("sold_status")
    public int soldStatus;

    @SerializedName("spec_info")
    public final ProductSpecInfoStruct specInfo;

    @SerializedName("status")
    public int status;

    @SerializedName("tax_info")
    public final ProductTaxStruct taxInfo;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final PromotionProductBaseStruct copy(String str, String str2, List<? extends ECUrlModel> list, String str3, PromotionProductPrice promotionProductPrice, int i, int i2, Integer num, String str4, Long l, Boolean bool, ECUrlModel eCUrlModel, int i3, int i4, int i5, ECUrlModel eCUrlModel2, String str5, String str6, String str7, String str8, ProductTaxStruct productTaxStruct, Long l2, ProductImageActivityStruct productImageActivityStruct, SalesInfoStruct salesInfoStruct, List<SellingPointInfoStruct> list2, ProductSpecInfoStruct productSpecInfoStruct, Boolean bool2, String str9, String str10) {
        return new PromotionProductBaseStruct(str, str2, list, str3, promotionProductPrice, i, i2, num, str4, l, bool, eCUrlModel, i3, i4, i5, eCUrlModel2, str5, str6, str7, str8, productTaxStruct, l2, productImageActivityStruct, salesInfoStruct, list2, productSpecInfoStruct, bool2, str9, str10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionProductBaseStruct)) {
            return false;
        }
        PromotionProductBaseStruct promotionProductBaseStruct = (PromotionProductBaseStruct) obj;
        return Intrinsics.areEqual(this.promotionId, promotionProductBaseStruct.promotionId) && Intrinsics.areEqual(this.productId, promotionProductBaseStruct.productId) && Intrinsics.areEqual(this.images, promotionProductBaseStruct.images) && Intrinsics.areEqual(this.title, promotionProductBaseStruct.title) && Intrinsics.areEqual(this.price, promotionProductBaseStruct.price) && this.status == promotionProductBaseStruct.status && this.soldStatus == promotionProductBaseStruct.soldStatus && Intrinsics.areEqual(this.promotionSource, promotionProductBaseStruct.promotionSource) && Intrinsics.areEqual(this.promotionSourceText, promotionProductBaseStruct.promotionSourceText) && Intrinsics.areEqual(this.sales, promotionProductBaseStruct.sales) && Intrinsics.areEqual(this.hideSales, promotionProductBaseStruct.hideSales) && Intrinsics.areEqual(this.brandIcon, promotionProductBaseStruct.brandIcon) && this.preSellType == promotionProductBaseStruct.preSellType && this.productKind == promotionProductBaseStruct.productKind && this.productType == promotionProductBaseStruct.productType && Intrinsics.areEqual(this.productIcon, promotionProductBaseStruct.productIcon) && Intrinsics.areEqual(this.productIconLink, promotionProductBaseStruct.productIconLink) && Intrinsics.areEqual(this.bmpSellerType, promotionProductBaseStruct.bmpSellerType) && Intrinsics.areEqual(this.bmpVerticalType, promotionProductBaseStruct.bmpVerticalType) && Intrinsics.areEqual(this.bmpSource, promotionProductBaseStruct.bmpSource) && Intrinsics.areEqual(this.taxInfo, promotionProductBaseStruct.taxInfo) && Intrinsics.areEqual(this.saleType, promotionProductBaseStruct.saleType) && Intrinsics.areEqual(this.imageActivity, promotionProductBaseStruct.imageActivity) && Intrinsics.areEqual(this.salesInfo, promotionProductBaseStruct.salesInfo) && Intrinsics.areEqual(this.sellingPointInfo, promotionProductBaseStruct.sellingPointInfo) && Intrinsics.areEqual(this.specInfo, promotionProductBaseStruct.specInfo) && Intrinsics.areEqual(this.isHideProduct, promotionProductBaseStruct.isHideProduct) && Intrinsics.areEqual(this.skuId, promotionProductBaseStruct.skuId) && Intrinsics.areEqual(this.shopId, promotionProductBaseStruct.shopId);
    }

    public int hashCode() {
        String str = this.promotionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.productId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<? extends ECUrlModel> list = this.images;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        PromotionProductPrice promotionProductPrice = this.price;
        int iHashCode5 = (((((iHashCode4 + (promotionProductPrice == null ? 0 : promotionProductPrice.hashCode())) * 31) + this.status) * 31) + this.soldStatus) * 31;
        Integer num = this.promotionSource;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.promotionSourceText;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l = this.sales;
        int iHashCode8 = (iHashCode7 + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool = this.hideSales;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.brandIcon;
        int iHashCode10 = (((((((iHashCode9 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31) + this.preSellType) * 31) + this.productKind) * 31) + this.productType) * 31;
        ECUrlModel eCUrlModel2 = this.productIcon;
        int iHashCode11 = (iHashCode10 + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        String str5 = this.productIconLink;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.bmpSellerType;
        int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.bmpVerticalType;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.bmpSource;
        int iHashCode15 = (iHashCode14 + (str8 == null ? 0 : str8.hashCode())) * 31;
        ProductTaxStruct productTaxStruct = this.taxInfo;
        int iHashCode16 = (iHashCode15 + (productTaxStruct == null ? 0 : productTaxStruct.hashCode())) * 31;
        Long l2 = this.saleType;
        int iHashCode17 = (iHashCode16 + (l2 == null ? 0 : l2.hashCode())) * 31;
        ProductImageActivityStruct productImageActivityStruct = this.imageActivity;
        int iHashCode18 = (iHashCode17 + (productImageActivityStruct == null ? 0 : productImageActivityStruct.hashCode())) * 31;
        SalesInfoStruct salesInfoStruct = this.salesInfo;
        int iHashCode19 = (iHashCode18 + (salesInfoStruct == null ? 0 : salesInfoStruct.hashCode())) * 31;
        List<SellingPointInfoStruct> list2 = this.sellingPointInfo;
        int iHashCode20 = (iHashCode19 + (list2 == null ? 0 : list2.hashCode())) * 31;
        ProductSpecInfoStruct productSpecInfoStruct = this.specInfo;
        int iHashCode21 = (iHashCode20 + (productSpecInfoStruct == null ? 0 : productSpecInfoStruct.hashCode())) * 31;
        Boolean bool2 = this.isHideProduct;
        int iHashCode22 = (iHashCode21 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str9 = this.skuId;
        int iHashCode23 = (iHashCode22 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.shopId;
        return iHashCode23 + (str10 != null ? str10.hashCode() : 0);
    }

    public String toString() {
        return "PromotionProductBaseStruct(promotionId=" + this.promotionId + ", productId=" + this.productId + ", images=" + this.images + ", title=" + this.title + ", price=" + this.price + ", status=" + this.status + ", soldStatus=" + this.soldStatus + ", promotionSource=" + this.promotionSource + ", promotionSourceText=" + this.promotionSourceText + ", sales=" + this.sales + ", hideSales=" + this.hideSales + ", brandIcon=" + this.brandIcon + ", preSellType=" + this.preSellType + ", productKind=" + this.productKind + ", productType=" + this.productType + ", productIcon=" + this.productIcon + ", productIconLink=" + this.productIconLink + ", bmpSellerType=" + this.bmpSellerType + ", bmpVerticalType=" + this.bmpVerticalType + ", bmpSource=" + this.bmpSource + ", taxInfo=" + this.taxInfo + ", saleType=" + this.saleType + ", imageActivity=" + this.imageActivity + ", salesInfo=" + this.salesInfo + ", sellingPointInfo=" + this.sellingPointInfo + ", specInfo=" + this.specInfo + ", isHideProduct=" + this.isHideProduct + ", skuId=" + this.skuId + ", shopId=" + this.shopId + ')';
    }

    public final String getBmpSellerType() {
        return this.bmpSellerType;
    }

    public final String getBmpSource() {
        return this.bmpSource;
    }

    public final String getBmpVerticalType() {
        return this.bmpVerticalType;
    }

    public final ECUrlModel getBrandIcon() {
        return this.brandIcon;
    }

    public final Boolean getHideSales() {
        return this.hideSales;
    }

    public final ProductImageActivityStruct getImageActivity() {
        return this.imageActivity;
    }

    public final List<ECUrlModel> getImages() {
        return this.images;
    }

    public final int getPreSellType() {
        return this.preSellType;
    }

    public final PromotionProductPrice getPrice() {
        return this.price;
    }

    public final ECUrlModel getProductIcon() {
        return this.productIcon;
    }

    public final String getProductIconLink() {
        return this.productIconLink;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final int getProductKind() {
        return this.productKind;
    }

    public final int getProductType() {
        return this.productType;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final Integer getPromotionSource() {
        return this.promotionSource;
    }

    public final String getPromotionSourceText() {
        return this.promotionSourceText;
    }

    public final Long getSaleType() {
        return this.saleType;
    }

    public final Long getSales() {
        return this.sales;
    }

    public final SalesInfoStruct getSalesInfo() {
        return this.salesInfo;
    }

    public final List<SellingPointInfoStruct> getSellingPointInfo() {
        return this.sellingPointInfo;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public final int getSoldStatus() {
        return this.soldStatus;
    }

    public final ProductSpecInfoStruct getSpecInfo() {
        return this.specInfo;
    }

    public final int getStatus() {
        return this.status;
    }

    public final ProductTaxStruct getTaxInfo() {
        return this.taxInfo;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Boolean isHideProduct() {
        return this.isHideProduct;
    }

    public final boolean isGoodUnAvailable() {
        return !isGoodAvailable();
    }

    public final boolean isSoldOut() {
        if (this.soldStatus != 0) {
            return true;
        }
        return false;
    }

    public final boolean isGoodAvailable() {
        if (!isSoldOut() && this.status == 2) {
            return true;
        }
        return false;
    }

    public final boolean isOnSale() {
        if (this.status == 2) {
            return true;
        }
        return false;
    }

    public final boolean isComposeGood() {
        Long l = this.saleType;
        if (l != null && l.longValue() == 0) {
            return true;
        }
        return false;
    }

    public final boolean isFindGood() {
        Long l = this.saleType;
        if (l != null && l.longValue() == 2) {
            return true;
        }
        return false;
    }

    public final boolean isInsuranceProduct() {
        if (Intrinsics.areEqual(this.bmpSellerType, "xiaodian") && Intrinsics.areEqual(this.bmpVerticalType, "insurance")) {
            return true;
        }
        return false;
    }

    public final boolean isNotSaleType() {
        Long l = this.saleType;
        if (l != null && l.longValue() == 3) {
            return true;
        }
        return false;
    }

    public PromotionProductBaseStruct() {
        this("", null, null, null, null, 2, 0, null, null, null, null, null, -1, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setImageActivity(ProductImageActivityStruct productImageActivityStruct) {
        this.imageActivity = productImageActivityStruct;
    }

    public final void setImages(List<? extends ECUrlModel> list) {
        this.images = list;
    }

    public final void setPrice(PromotionProductPrice promotionProductPrice) {
        this.price = promotionProductPrice;
    }

    public final void setProductType(int i) {
        this.productType = i;
    }

    public final void setPromotionId(String str) {
        this.promotionId = str;
    }

    public final void setSaleType(Long l) {
        this.saleType = l;
    }

    public final void setSales(Long l) {
        this.sales = l;
    }

    public final void setSoldStatus(int i) {
        this.soldStatus = i;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public PromotionProductBaseStruct(String str, String str2, List<? extends ECUrlModel> list, String str3, PromotionProductPrice promotionProductPrice, int i, int i2, Integer num, String str4, Long l, Boolean bool, ECUrlModel eCUrlModel, int i3, int i4, int i5, ECUrlModel eCUrlModel2, String str5, String str6, String str7, String str8, ProductTaxStruct productTaxStruct, Long l2, ProductImageActivityStruct productImageActivityStruct, SalesInfoStruct salesInfoStruct, List<SellingPointInfoStruct> list2, ProductSpecInfoStruct productSpecInfoStruct, Boolean bool2, String str9, String str10) {
        this.promotionId = str;
        this.productId = str2;
        this.images = list;
        this.title = str3;
        this.price = promotionProductPrice;
        this.status = i;
        this.soldStatus = i2;
        this.promotionSource = num;
        this.promotionSourceText = str4;
        this.sales = l;
        this.hideSales = bool;
        this.brandIcon = eCUrlModel;
        this.preSellType = i3;
        this.productKind = i4;
        this.productType = i5;
        this.productIcon = eCUrlModel2;
        this.productIconLink = str5;
        this.bmpSellerType = str6;
        this.bmpVerticalType = str7;
        this.bmpSource = str8;
        this.taxInfo = productTaxStruct;
        this.saleType = l2;
        this.imageActivity = productImageActivityStruct;
        this.salesInfo = salesInfoStruct;
        this.sellingPointInfo = list2;
        this.specInfo = productSpecInfoStruct;
        this.isHideProduct = bool2;
        this.skuId = str9;
        this.shopId = str10;
    }
}
