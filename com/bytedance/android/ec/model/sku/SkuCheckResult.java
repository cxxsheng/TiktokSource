package com.bytedance.android.ec.model.sku;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuCheckResult implements Serializable {
    public final List<String> checkedNameList;
    public final long count;
    public final String selectedSkuId;
    public final String skuChosenPrice;
    public final Map<String, Object> supermarketPopExtraParams;

    public final SkuCheckResult copy(String selectedSkuId, List<String> checkedNameList, long j, String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(selectedSkuId, "selectedSkuId");
        Intrinsics.checkNotNullParameter(checkedNameList, "checkedNameList");
        return new SkuCheckResult(selectedSkuId, checkedNameList, j, str, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuCheckResult)) {
            return false;
        }
        SkuCheckResult skuCheckResult = (SkuCheckResult) obj;
        return Intrinsics.areEqual(this.selectedSkuId, skuCheckResult.selectedSkuId) && Intrinsics.areEqual(this.checkedNameList, skuCheckResult.checkedNameList) && this.count == skuCheckResult.count && Intrinsics.areEqual(this.skuChosenPrice, skuCheckResult.skuChosenPrice) && Intrinsics.areEqual(this.supermarketPopExtraParams, skuCheckResult.supermarketPopExtraParams);
    }

    public int hashCode() {
        int iHashCode = ((this.selectedSkuId.hashCode() * 31) + this.checkedNameList.hashCode()) * 31;
        long j = this.count;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.skuChosenPrice;
        int iHashCode2 = (i + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, Object> map = this.supermarketPopExtraParams;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuCheckResult(selectedSkuId=");
        sb.append(this.selectedSkuId);
        sb.append(", checkedNameList=");
        sb.append(this.checkedNameList);
        sb.append(", count=");
        sb.append(this.count);
        sb.append(", skuChosenPrice=");
        sb.append(this.skuChosenPrice);
        sb.append(", supermarketPopExtraParams=");
        sb.append(this.supermarketPopExtraParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getCheckedNameList() {
        return this.checkedNameList;
    }

    public final long getCount() {
        return this.count;
    }

    public final String getSelectedSkuId() {
        return this.selectedSkuId;
    }

    public final String getSkuChosenPrice() {
        return this.skuChosenPrice;
    }

    public final Map<String, Object> getSupermarketPopExtraParams() {
        return this.supermarketPopExtraParams;
    }

    public SkuCheckResult(String selectedSkuId, List<String> checkedNameList, long j, String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(selectedSkuId, "selectedSkuId");
        Intrinsics.checkNotNullParameter(checkedNameList, "checkedNameList");
        this.selectedSkuId = selectedSkuId;
        this.checkedNameList = checkedNameList;
        this.count = j;
        this.skuChosenPrice = str;
        this.supermarketPopExtraParams = map;
    }
}
