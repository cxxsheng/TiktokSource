package com.bytedance.android.bst.models;

import com.bytedance.android.bst.api.BaseBstModel;
import com.bytedance.android.bst.api.paramscheck.IParamsCheckLogger;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes47.dex */
public final class SearchShoppingMediaModel extends BaseBstModel {

    @SerializedName("product_id")
    public String LIZ;

    @SerializedName("bst_is_ad")
    public int LIZIZ;

    @SerializedName("bst_group_type")
    public String LIZJ;

    @SerializedName("origin_report")
    public int LIZLLL;

    @Override // com.bytedance.android.bst.api.BaseBstModel
    public final String getTag() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.bst.api.BaseBstModel
    public final BaseBstModel copy() {
        return new SearchShoppingMediaModel(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL);
    }

    @Override // com.bytedance.android.bst.api.BaseBstModel
    public final boolean checkValid(IParamsCheckLogger iParamsCheckLogger) {
        boolean z;
        boolean z2;
        if (this.LIZ.length() == 0) {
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
        if (this.LIZJ.length() == 0) {
            iParamsCheckLogger.error(this, "bst_group_type", "is empty");
            return false;
        }
        return z2;
    }

    public SearchShoppingMediaModel(String str, int i, String str2, int i2) {
        super("ecommerce", "search_shopping_media");
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
        this.LIZLLL = i2;
    }
}
