package com.bytedance.android.ec.model.response.anchorv3.matchpurchase;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SingleSkuSpecInfo implements Serializable {

    @SerializedName("sku_id")
    public final String skuId;

    @SerializedName("spec_name")
    public final String specName;

    public final SingleSkuSpecInfo copy(String str, String str2) {
        return new SingleSkuSpecInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SingleSkuSpecInfo)) {
            return false;
        }
        SingleSkuSpecInfo singleSkuSpecInfo = (SingleSkuSpecInfo) obj;
        return Intrinsics.areEqual(this.specName, singleSkuSpecInfo.specName) && Intrinsics.areEqual(this.skuId, singleSkuSpecInfo.skuId);
    }

    public int hashCode() {
        String str = this.specName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.skuId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleSkuSpecInfo(specName=");
        sb.append(this.specName);
        sb.append(", skuId=");
        sb.append(this.skuId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public final String getSpecName() {
        return this.specName;
    }

    public SingleSkuSpecInfo() {
        this(null, null);
    }

    public SingleSkuSpecInfo(String str, String str2) {
        this.specName = str;
        this.skuId = str2;
    }
}
