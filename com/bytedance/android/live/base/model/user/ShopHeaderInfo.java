package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes16.dex */
public class ShopHeaderInfo {

    @SerializedName("brand_tag")
    public IImageModel brandTag;

    @SerializedName("heart_diamond_info")
    public HeartDiamondInfo heartDiamondInfo;

    @SerializedName("icon_show_type")
    public int iconShowType;

    @SerializedName("jump_guide_info")
    public ProfileText jumpGuideInfo;

    @SerializedName("shop_header_icon_list")
    public List<ShopHeaderIcon> shopHeaderIconList;

    @SerializedName("shop_name")
    public String shopName;

    @SerializedName("shop_reputation")
    public AuthorReputation shopReputation;

    @SerializedName("store_url")
    public String storeUrl;

    public IImageModel getBrandTag() {
        return this.brandTag;
    }

    public HeartDiamondInfo getHeartDiamondInfo() {
        return this.heartDiamondInfo;
    }

    public ProfileText getJumpGuideInfo() {
        return this.jumpGuideInfo;
    }

    public List<ShopHeaderIcon> getShopHeaderIconList() {
        return this.shopHeaderIconList;
    }

    public String getShopName() {
        return this.shopName;
    }

    public AuthorReputation getShopReputation() {
        return this.shopReputation;
    }

    public String getStoreUrl() {
        return this.storeUrl;
    }
}
