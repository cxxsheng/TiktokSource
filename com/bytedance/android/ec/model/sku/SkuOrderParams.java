package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuOrderParams implements Serializable {

    @SerializedName("mega_object")
    public final String megaObject;

    @SerializedName("query_items")
    public final String queryItems;

    public final SkuOrderParams copy(String str, String str2) {
        return new SkuOrderParams(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuOrderParams)) {
            return false;
        }
        SkuOrderParams skuOrderParams = (SkuOrderParams) obj;
        return Intrinsics.areEqual(this.queryItems, skuOrderParams.queryItems) && Intrinsics.areEqual(this.megaObject, skuOrderParams.megaObject);
    }

    public int hashCode() {
        String str = this.queryItems;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.megaObject;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuOrderParams(queryItems=");
        sb.append(this.queryItems);
        sb.append(", megaObject=");
        sb.append(this.megaObject);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getMegaObject() {
        return this.megaObject;
    }

    public final String getQueryItems() {
        return this.queryItems;
    }

    public SkuOrderParams() {
        this(null, null);
    }

    public SkuOrderParams(String str, String str2) {
        this.queryItems = str;
        this.megaObject = str2;
    }
}
