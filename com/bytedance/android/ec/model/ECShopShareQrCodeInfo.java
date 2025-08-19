package com.bytedance.android.ec.model;

import X.C600780Nab;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes7.dex */
public final class ECShopShareQrCodeInfo implements Serializable {

    @SerializedName("score")
    public String score;

    @SerializedName("shop_logo")
    public ECUrlModel shopLogo;

    @SerializedName("shop_name")
    public String shopName;

    @SerializedName("shop_product_list")
    public List<String> shopProductList;

    @SerializedName("shop_selling_point_tags")
    public List<String> shopSellingPoint;

    @SerializedName("shop_xzg_info")
    public C600780Nab shopXZGInfo;

    @SerializedName("tag_list")
    public List<? extends ECUrlModel> tagList;

    public final String getScore() {
        return this.score;
    }

    public final ECUrlModel getShopLogo() {
        return this.shopLogo;
    }

    public final String getShopName() {
        return this.shopName;
    }

    public final List<String> getShopProductList() {
        return this.shopProductList;
    }

    public final List<String> getShopSellingPoint() {
        return this.shopSellingPoint;
    }

    public final C600780Nab getShopXZGInfo() {
        return this.shopXZGInfo;
    }

    public final List<ECUrlModel> getTagList() {
        return this.tagList;
    }

    public final String getShopSellPointText() {
        List<String> list = this.shopSellingPoint;
        if (list != null) {
            return (String) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        }
        return null;
    }

    public final ECUrlModel getShopTagIcon() {
        List<? extends ECUrlModel> list = this.tagList;
        if (list != null) {
            return (ECUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        }
        return null;
    }

    public final ECUrlModel getShopXzgIcon() {
        C600780Nab c600780Nab = this.shopXZGInfo;
        if (c600780Nab != null) {
            return c600780Nab.LJI();
        }
        return null;
    }

    public final void setScore(String str) {
        this.score = str;
    }

    public final void setShopLogo(ECUrlModel eCUrlModel) {
        this.shopLogo = eCUrlModel;
    }

    public final void setShopName(String str) {
        this.shopName = str;
    }

    public final void setShopProductList(List<String> list) {
        this.shopProductList = list;
    }

    public final void setShopSellingPoint(List<String> list) {
        this.shopSellingPoint = list;
    }

    public final void setShopXZGInfo(C600780Nab c600780Nab) {
        this.shopXZGInfo = c600780Nab;
    }

    public final void setTagList(List<? extends ECUrlModel> list) {
        this.tagList = list;
    }
}
