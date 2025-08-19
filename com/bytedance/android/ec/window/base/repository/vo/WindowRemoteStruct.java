package com.bytedance.android.ec.window.base.repository.vo;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class WindowRemoteStruct implements Serializable {

    @SerializedName("business_id")
    public final String businessId;

    @SerializedName("data")
    public final String data;

    @SerializedName("action_type")
    public final int actionType = -1;

    @SerializedName("sec_shop_id")
    public final String secShopId = GeckoXAdapter.INVALID_BUCKET_ID;

    @SerializedName("user_id")
    public final String userId = GeckoXAdapter.INVALID_BUCKET_ID;

    public final int getActionType() {
        return this.actionType;
    }

    public final String getBusinessId() {
        return this.businessId;
    }

    public final String getData() {
        return this.data;
    }

    public final String getSecShopId() {
        return this.secShopId;
    }

    public final String getUserId() {
        return this.userId;
    }
}
