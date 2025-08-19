package com.bytedance.android.live.base.model.shopping;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes12.dex */
public class UpdatedProductInfo {

    @SerializedName("cover")
    public String cover;

    @SerializedName("price")
    public long price;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public String getCover() {
        return this.cover;
    }

    public long getPrice() {
        return this.price;
    }

    public String getTitle() {
        return this.title;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public void setPrice(long j) {
        this.price = j;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
