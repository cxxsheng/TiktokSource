package com.bytedance.android.livesdk.end;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class EcomWindowRankItem {

    @SerializedName("product_imgs")
    public final List<String> productImgs;

    @SerializedName("product_name")
    public final String productName;

    public final EcomWindowRankItem copy(String str, List<String> list) {
        return new EcomWindowRankItem(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EcomWindowRankItem)) {
            return false;
        }
        EcomWindowRankItem ecomWindowRankItem = (EcomWindowRankItem) obj;
        return Intrinsics.areEqual(this.productName, ecomWindowRankItem.productName) && Intrinsics.areEqual(this.productImgs, ecomWindowRankItem.productImgs);
    }

    public int hashCode() {
        String str = this.productName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.productImgs;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcomWindowRankItem(productName=");
        sb.append(this.productName);
        sb.append(", productImgs=");
        sb.append(this.productImgs);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getProductImgs() {
        return this.productImgs;
    }

    public final String getProductName() {
        return this.productName;
    }

    public EcomWindowRankItem() {
        this(null, null);
    }

    public EcomWindowRankItem(String str, List<String> list) {
        this.productName = str;
        this.productImgs = list;
    }
}
