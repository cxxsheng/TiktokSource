package com.bytedance.android.ec.common.impl.sku.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class SkuUserInfo implements Serializable {

    @SerializedName("item_details")
    public final List<Object> itemDetails;

    @SerializedName("show_flag")
    public final Boolean showFlag;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final List<Object> getItemDetails() {
        return this.itemDetails;
    }

    public final Boolean getShowFlag() {
        return this.showFlag;
    }

    public final String getTitle() {
        return this.title;
    }
}
