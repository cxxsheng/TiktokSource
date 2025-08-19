package com.bytedance.android.ec.model.sku;

import com.bytedance.android.ec.model.ProductPriceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuProductDetailInfo implements Serializable {
    public final Object epInfo;
    public final boolean isSkuInfo;
    public boolean needRefreshFromServer;
    public final String skuBigImageUrl;
    public final String skuName;
    public final ProductPriceInfo skuPrice;
    public final String[] specArray;

    public final SkuProductDetailInfo copy(String str, ProductPriceInfo skuPrice, Object obj, String str2, boolean z, String[] strArr, boolean z2) {
        Intrinsics.checkNotNullParameter(skuPrice, "skuPrice");
        return new SkuProductDetailInfo(str, skuPrice, obj, str2, z, strArr, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuProductDetailInfo)) {
            return false;
        }
        SkuProductDetailInfo skuProductDetailInfo = (SkuProductDetailInfo) obj;
        return Intrinsics.areEqual(this.skuBigImageUrl, skuProductDetailInfo.skuBigImageUrl) && Intrinsics.areEqual(this.skuPrice, skuProductDetailInfo.skuPrice) && Intrinsics.areEqual(this.epInfo, skuProductDetailInfo.epInfo) && Intrinsics.areEqual(this.skuName, skuProductDetailInfo.skuName) && this.isSkuInfo == skuProductDetailInfo.isSkuInfo && Intrinsics.areEqual(this.specArray, skuProductDetailInfo.specArray) && this.needRefreshFromServer == skuProductDetailInfo.needRefreshFromServer;
    }

    public int hashCode() {
        String str = this.skuBigImageUrl;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.skuPrice.hashCode()) * 31;
        Object obj = this.epInfo;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        String str2 = this.skuName;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.isSkuInfo ? 1231 : 1237)) * 31;
        String[] strArr = this.specArray;
        return ((iHashCode3 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31) + (this.needRefreshFromServer ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuProductDetailInfo(skuBigImageUrl=");
        sb.append(this.skuBigImageUrl);
        sb.append(", skuPrice=");
        sb.append(this.skuPrice);
        sb.append(", epInfo=");
        sb.append(this.epInfo);
        sb.append(", skuName=");
        sb.append(this.skuName);
        sb.append(", isSkuInfo=");
        sb.append(this.isSkuInfo);
        sb.append(", specArray=");
        sb.append(Arrays.toString(this.specArray));
        sb.append(", needRefreshFromServer=");
        sb.append(this.needRefreshFromServer);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Object getEpInfo() {
        return this.epInfo;
    }

    public final boolean getNeedRefreshFromServer() {
        return this.needRefreshFromServer;
    }

    public final String getSkuBigImageUrl() {
        return this.skuBigImageUrl;
    }

    public final String getSkuName() {
        return this.skuName;
    }

    public final ProductPriceInfo getSkuPrice() {
        return this.skuPrice;
    }

    public final String[] getSpecArray() {
        return this.specArray;
    }

    public final boolean isSkuInfo() {
        return this.isSkuInfo;
    }

    public final void setNeedRefreshFromServer(boolean z) {
        this.needRefreshFromServer = z;
    }

    public SkuProductDetailInfo(String str, ProductPriceInfo skuPrice, Object obj, String str2, boolean z, String[] strArr, boolean z2) {
        Intrinsics.checkNotNullParameter(skuPrice, "skuPrice");
        this.skuBigImageUrl = str;
        this.skuPrice = skuPrice;
        this.epInfo = obj;
        this.skuName = str2;
        this.isSkuInfo = z;
        this.specArray = strArr;
        this.needRefreshFromServer = z2;
    }

    public /* synthetic */ SkuProductDetailInfo(String str, ProductPriceInfo productPriceInfo, Object obj, String str2, boolean z, String[] strArr, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, productPriceInfo, (i & 4) != 0 ? null : obj, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? false : z, (i & 32) == 0 ? strArr : null, (i & 64) != 0 ? true : z2);
    }
}
