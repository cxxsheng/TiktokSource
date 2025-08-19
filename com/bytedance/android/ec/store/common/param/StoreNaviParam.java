package com.bytedance.android.ec.store.common.param;

import java.io.Serializable;

/* loaded from: classes7.dex */
public final class StoreNaviParam implements Serializable {
    public boolean productShopEntry;
    public Integer shopProductCount;
    public String shopUrl;
    public String sourceProductId;

    public final boolean getProductShopEntry() {
        return this.productShopEntry;
    }

    public final Integer getShopProductCount() {
        return this.shopProductCount;
    }

    public final String getShopUrl() {
        return this.shopUrl;
    }

    public final String getSourceProductId() {
        return this.sourceProductId;
    }

    public final void setProductShopEntry(boolean z) {
        this.productShopEntry = z;
    }

    public final void setShopProductCount(Integer num) {
        this.shopProductCount = num;
    }

    public final void setShopUrl(String str) {
        this.shopUrl = str;
    }

    public final void setSourceProductId(String str) {
        this.sourceProductId = str;
    }
}
