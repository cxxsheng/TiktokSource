package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuCartResult implements Serializable {
    public final long comboNum;
    public final String foodTakeoutCustomPropertyList;
    public final String foodTakeoutSalePackageList;
    public final long price;
    public final String pricePrefix;
    public final String skuId;
    public final String spec;
    public final Map<String, Object> supermarketPopExtraParams;

    public final SkuCartResult copy(String spec, String skuId, long j, long j2, String pricePrefix, String str, String str2, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        Intrinsics.checkNotNullParameter(skuId, "skuId");
        Intrinsics.checkNotNullParameter(pricePrefix, "pricePrefix");
        return new SkuCartResult(spec, skuId, j, j2, pricePrefix, str, str2, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuCartResult)) {
            return false;
        }
        SkuCartResult skuCartResult = (SkuCartResult) obj;
        return Intrinsics.areEqual(this.spec, skuCartResult.spec) && Intrinsics.areEqual(this.skuId, skuCartResult.skuId) && this.comboNum == skuCartResult.comboNum && this.price == skuCartResult.price && Intrinsics.areEqual(this.pricePrefix, skuCartResult.pricePrefix) && Intrinsics.areEqual(this.foodTakeoutCustomPropertyList, skuCartResult.foodTakeoutCustomPropertyList) && Intrinsics.areEqual(this.foodTakeoutSalePackageList, skuCartResult.foodTakeoutSalePackageList) && Intrinsics.areEqual(this.supermarketPopExtraParams, skuCartResult.supermarketPopExtraParams);
    }

    public int hashCode() {
        int iHashCode = ((this.spec.hashCode() * 31) + this.skuId.hashCode()) * 31;
        long j = this.comboNum;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.price;
        int iHashCode2 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.pricePrefix.hashCode()) * 31;
        String str = this.foodTakeoutCustomPropertyList;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.foodTakeoutSalePackageList;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, Object> map = this.supermarketPopExtraParams;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuCartResult(spec=");
        sb.append(this.spec);
        sb.append(", skuId=");
        sb.append(this.skuId);
        sb.append(", comboNum=");
        sb.append(this.comboNum);
        sb.append(", price=");
        sb.append(this.price);
        sb.append(", pricePrefix=");
        sb.append(this.pricePrefix);
        sb.append(", foodTakeoutCustomPropertyList=");
        sb.append(this.foodTakeoutCustomPropertyList);
        sb.append(", foodTakeoutSalePackageList=");
        sb.append(this.foodTakeoutSalePackageList);
        sb.append(", supermarketPopExtraParams=");
        sb.append(this.supermarketPopExtraParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getComboNum() {
        return this.comboNum;
    }

    public final String getFoodTakeoutCustomPropertyList() {
        return this.foodTakeoutCustomPropertyList;
    }

    public final String getFoodTakeoutSalePackageList() {
        return this.foodTakeoutSalePackageList;
    }

    public final long getPrice() {
        return this.price;
    }

    public final String getPricePrefix() {
        return this.pricePrefix;
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public final String getSpec() {
        return this.spec;
    }

    public final Map<String, Object> getSupermarketPopExtraParams() {
        return this.supermarketPopExtraParams;
    }

    public SkuCartResult(String spec, String skuId, long j, long j2, String pricePrefix, String str, String str2, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        Intrinsics.checkNotNullParameter(skuId, "skuId");
        Intrinsics.checkNotNullParameter(pricePrefix, "pricePrefix");
        this.spec = spec;
        this.skuId = skuId;
        this.comboNum = j;
        this.price = j2;
        this.pricePrefix = pricePrefix;
        this.foodTakeoutCustomPropertyList = str;
        this.foodTakeoutSalePackageList = str2;
        this.supermarketPopExtraParams = map;
    }
}
