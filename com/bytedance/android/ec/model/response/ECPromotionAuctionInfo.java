package com.bytedance.android.ec.model.response;

import X.C0A44;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class ECPromotionAuctionInfo implements Serializable {
    public static final C0A44 Companion = new Object() { // from class: X.0A44
    };
    public transient ECHotAtmosphere a;
    public transient boolean b;

    @SerializedName("biz_id")
    public int bizId;

    @SerializedName("button_label")
    public String buttonLabel;

    @SerializedName("current_user_info")
    public CurrentUserInfo currentUserInfo;

    @SerializedName("end_time")
    public long endTime;

    @SerializedName("jump_url")
    public String jumpUrl;

    @SerializedName("price")
    public Long price;

    @SerializedName("price_label")
    public String priceLabel;

    @SerializedName("product_id")
    public String productId;

    @SerializedName("status")
    public Integer status;

    public final int getBizId() {
        return this.bizId;
    }

    public final String getButtonLabel() {
        return this.buttonLabel;
    }

    public final CurrentUserInfo getCurrentUserInfo() {
        return this.currentUserInfo;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final Long getPrice() {
        return this.price;
    }

    public final String getPriceLabel() {
        return this.priceLabel;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final ECHotAtmosphere getHotAtmosphere() {
        String string;
        int i;
        if (!this.b) {
            this.b = true;
            Companion.getClass();
            CurrentUserInfo currentUserInfo = getCurrentUserInfo();
            ECHotAtmosphere eCHotAtmosphere = null;
            String firstUrl = null;
            eCHotAtmosphere = null;
            if (currentUserInfo != null && currentUserInfo.getUserId() > 0) {
                ECHotAtmosphere eCHotAtmosphere2 = new ECHotAtmosphere();
                eCHotAtmosphere2.uiType = 0;
                ECUrlModel userPic = currentUserInfo.getUserPic();
                if (userPic != null) {
                    firstUrl = userPic.getFirstUrl();
                }
                eCHotAtmosphere2.img = firstUrl;
                Long price = getPrice();
                if (price == null || (string = price.toString()) == null) {
                    string = "0";
                }
                eCHotAtmosphere2.num = string;
                Integer status = getStatus();
                if (status != null && status.intValue() == 2) {
                    i = 10001;
                } else {
                    i = BuildConfig.VERSION_CODE;
                }
                eCHotAtmosphere2.type = i;
                eCHotAtmosphere = eCHotAtmosphere2;
            }
            this.a = eCHotAtmosphere;
        }
        return this.a;
    }

    public final void setBizId(int i) {
        this.bizId = i;
    }

    public final void setButtonLabel(String str) {
        this.buttonLabel = str;
    }

    public final void setCurrentUserInfo(CurrentUserInfo currentUserInfo) {
        this.currentUserInfo = currentUserInfo;
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setJumpUrl(String str) {
        this.jumpUrl = str;
    }

    public final void setPrice(Long l) {
        this.price = l;
    }

    public final void setPriceLabel(String str) {
        this.priceLabel = str;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setStatus(Integer num) {
        this.status = num;
    }
}
