package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.base.model.user.HonorWallUi;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes16.dex */
public class EcomInfo {
    public static int ECOM_TYPE_NO = 0;
    public static int ECOM_TYPE_SHOP = 1;
    public static int ECOM_TYPE_WINDOW = 2;

    @SerializedName("content_color")
    public String contentColor;

    @SerializedName("ecom_type")
    public int ecomType;

    @SerializedName("ecom_wall_bgs")
    public Map<Integer, HonorWallUi.HonorWallBg> ecomWallBgs;

    @SerializedName("shop_header_info")
    public ShopHeaderInfo shopHeaderInfo;

    @SerializedName("title_color")
    public String titleColor;

    @SerializedName("window_header_info")
    public WindowHeaderInfo windowHeaderInfo;

    public int getEcomType() {
        return this.ecomType;
    }

    public ShopHeaderInfo getShopHeaderInfo() {
        return this.shopHeaderInfo;
    }

    public WindowHeaderInfo getWindowHeaderInfo() {
        return this.windowHeaderInfo;
    }

    public boolean isShopType() {
        if (getEcomType() == ProfileConstant$ProfileType.SHOP.getType()) {
            return true;
        }
        return false;
    }

    public boolean isWindowType() {
        if (getEcomType() == ProfileConstant$ProfileType.WINDOW.getType()) {
            return true;
        }
        return false;
    }

    public boolean hasXzg() {
        ShopHeaderInfo shopHeaderInfo;
        if (isShopType() && (shopHeaderInfo = this.shopHeaderInfo) != null && shopHeaderInfo.heartDiamondInfo != null) {
            return true;
        }
        return false;
    }
}
