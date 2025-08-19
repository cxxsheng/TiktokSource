package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ECGivenProduct implements Serializable {

    @SerializedName("cover")
    public final String cover;

    @SerializedName("product_id")
    public final String productId;

    public final ECGivenProduct copy(String str, String str2) {
        return new ECGivenProduct(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECGivenProduct)) {
            return false;
        }
        ECGivenProduct eCGivenProduct = (ECGivenProduct) obj;
        return Intrinsics.areEqual(this.productId, eCGivenProduct.productId) && Intrinsics.areEqual(this.cover, eCGivenProduct.cover);
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.cover;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECGivenProduct(productId=");
        sb.append(this.productId);
        sb.append(", cover=");
        sb.append(this.cover);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getProductId() {
        return this.productId;
    }

    public ECGivenProduct() {
        this(null, null);
    }

    public ECGivenProduct(String str, String str2) {
        this.productId = str;
        this.cover = str2;
    }
}
