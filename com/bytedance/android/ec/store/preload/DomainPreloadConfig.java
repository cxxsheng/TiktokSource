package com.bytedance.android.ec.store.preload;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes7.dex */
public final class DomainPreloadConfig implements Serializable {

    @SerializedName("shop_core_host")
    public List<String> shopCoreHost;

    @SerializedName("shop_pic_host")
    public List<String> shopPicHost;

    public final List<String> getShopCoreHost() {
        return this.shopCoreHost;
    }

    public final List<String> getShopPicHost() {
        return this.shopPicHost;
    }

    public final void setShopCoreHost(List<String> list) {
        this.shopCoreHost = list;
    }

    public final void setShopPicHost(List<String> list) {
        this.shopPicHost = list;
    }
}
