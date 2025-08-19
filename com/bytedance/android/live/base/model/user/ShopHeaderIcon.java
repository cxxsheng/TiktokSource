package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public class ShopHeaderIcon {

    @SerializedName("type")
    public int type;

    @SerializedName("url")
    public IImageModel url;

    public int getType() {
        return this.type;
    }

    public IImageModel getUrl() {
        return this.url;
    }
}
