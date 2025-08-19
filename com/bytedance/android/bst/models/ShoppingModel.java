package com.bytedance.android.bst.models;

import com.bytedance.android.bst.api.BaseBstModel;
import com.bytedance.android.bst.api.paramscheck.IParamsCheckLogger;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes47.dex */
public class ShoppingModel extends BaseBstModel {

    @SerializedName("bst_group_type")
    public String bstGroupType;

    @SerializedName("bst_is_ad")
    public int isAd;

    @SerializedName("origin_report")
    public int originReport;

    @SerializedName("product_id")
    public String productId;

    public final String getBstGroupType() {
        return this.bstGroupType;
    }

    public final int getOriginReport() {
        return this.originReport;
    }

    public final String getProductId() {
        return this.productId;
    }

    @Override // com.bytedance.android.bst.api.BaseBstModel
    public String getTag() {
        return this.productId;
    }

    public final int isAd() {
        return this.isAd;
    }

    @Override // com.bytedance.android.bst.api.BaseBstModel
    public BaseBstModel copy() {
        return new ShoppingModel(this.productId, this.isAd, this.bstGroupType, this.originReport);
    }

    public final void setAd(int i) {
        this.isAd = i;
    }

    public final void setBstGroupType(String str) {
        this.bstGroupType = str;
    }

    public final void setOriginReport(int i) {
        this.originReport = i;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    @Override // com.bytedance.android.bst.api.BaseBstModel
    public boolean checkValid(IParamsCheckLogger iParamsCheckLogger) {
        boolean z;
        boolean z2;
        if (this.productId.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            iParamsCheckLogger.error(this, "product_id", "is empty");
            z2 = false;
        } else {
            z2 = true;
        }
        if (this.bstGroupType.length() == 0) {
            iParamsCheckLogger.error(this, "bst_group_type", "is empty");
            return false;
        }
        return z2;
    }

    public ShoppingModel(String str, int i, String str2, int i2) {
        super("ecommerce", "shopping");
        this.productId = str;
        this.isAd = i;
        this.bstGroupType = str2;
        this.originReport = i2;
    }
}
