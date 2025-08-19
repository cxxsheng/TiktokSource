package com.bytedance.android.format.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes7.dex */
public final class CommodityData implements Serializable {
    public String cardSource;

    @SerializedName("schema")
    public String goodDetailSchema;

    @SerializedName("img_url_list")
    public List<String> imgUrlList;

    @SerializedName("market_price")
    public Integer marketPrice;

    @SerializedName("middle_title")
    public String middleTitle;

    @SerializedName("name")
    public String name;

    @SerializedName("price")
    public Long price;

    @SerializedName("price_header")
    public String priceHeader;

    @SerializedName("product_id")
    public String productId;

    @SerializedName("sale_text")
    public String saleText;

    @SerializedName("sell_num")
    public Long sellNum;

    @SerializedName("short_title")
    public String shortTitle;

    @SerializedName("status")
    public Integer status;

    @SerializedName("stock_status")
    public Integer stockStatus;

    public final String getCardSource() {
        return this.cardSource;
    }

    public final String getGoodDetailSchema() {
        return this.goodDetailSchema;
    }

    public final List<String> getImgUrlList() {
        return this.imgUrlList;
    }

    public final Integer getMarketPrice() {
        return this.marketPrice;
    }

    public final String getMiddleTitle() {
        return this.middleTitle;
    }

    public final String getName() {
        return this.name;
    }

    public final Long getPrice() {
        return this.price;
    }

    public final String getPriceHeader() {
        return this.priceHeader;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getSaleText() {
        return this.saleText;
    }

    public final Long getSellNum() {
        return this.sellNum;
    }

    public final String getShortTitle() {
        return this.shortTitle;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final Integer getStockStatus() {
        return this.stockStatus;
    }

    public final void setCardSource(String str) {
        this.cardSource = str;
    }

    public final void setGoodDetailSchema(String str) {
        this.goodDetailSchema = str;
    }

    public final void setImgUrlList(List<String> list) {
        this.imgUrlList = list;
    }

    public final void setMarketPrice(Integer num) {
        this.marketPrice = num;
    }

    public final void setMiddleTitle(String str) {
        this.middleTitle = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPrice(Long l) {
        this.price = l;
    }

    public final void setPriceHeader(String str) {
        this.priceHeader = str;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setSaleText(String str) {
        this.saleText = str;
    }

    public final void setSellNum(Long l) {
        this.sellNum = l;
    }

    public final void setShortTitle(String str) {
        this.shortTitle = str;
    }

    public final void setStatus(Integer num) {
        this.status = num;
    }

    public final void setStockStatus(Integer num) {
        this.stockStatus = num;
    }
}
