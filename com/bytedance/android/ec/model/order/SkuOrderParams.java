package com.bytedance.android.ec.model.order;

import com.bytedance.android.ec.model.response.ProductSelectPoiInfo;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.model.sku.SkuPoiInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuOrderParams {
    public final String comboId;
    public final Long comboNum;
    public final String selectFxhMethod;
    public final ProductSelectPoiInfo selectPoiInfo;
    public final SkuParams skuParams;
    public final SkuPoiInfo skuPoiInfo;

    public final SkuOrderParams copy(String str, Long l, SkuParams skuParams, String str2, ProductSelectPoiInfo productSelectPoiInfo, SkuPoiInfo skuPoiInfo) {
        return new SkuOrderParams(str, l, skuParams, str2, productSelectPoiInfo, skuPoiInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuOrderParams)) {
            return false;
        }
        SkuOrderParams skuOrderParams = (SkuOrderParams) obj;
        return Intrinsics.areEqual(this.comboId, skuOrderParams.comboId) && Intrinsics.areEqual(this.comboNum, skuOrderParams.comboNum) && Intrinsics.areEqual(this.skuParams, skuOrderParams.skuParams) && Intrinsics.areEqual(this.selectFxhMethod, skuOrderParams.selectFxhMethod) && Intrinsics.areEqual(this.selectPoiInfo, skuOrderParams.selectPoiInfo) && Intrinsics.areEqual(this.skuPoiInfo, skuOrderParams.skuPoiInfo);
    }

    public int hashCode() {
        String str = this.comboId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.comboNum;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        SkuParams skuParams = this.skuParams;
        int iHashCode3 = (iHashCode2 + (skuParams == null ? 0 : skuParams.hashCode())) * 31;
        String str2 = this.selectFxhMethod;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ProductSelectPoiInfo productSelectPoiInfo = this.selectPoiInfo;
        int iHashCode5 = (iHashCode4 + (productSelectPoiInfo == null ? 0 : productSelectPoiInfo.hashCode())) * 31;
        SkuPoiInfo skuPoiInfo = this.skuPoiInfo;
        return iHashCode5 + (skuPoiInfo != null ? skuPoiInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuOrderParams(comboId=");
        sb.append(this.comboId);
        sb.append(", comboNum=");
        sb.append(this.comboNum);
        sb.append(", skuParams=");
        sb.append(this.skuParams);
        sb.append(", selectFxhMethod=");
        sb.append(this.selectFxhMethod);
        sb.append(", selectPoiInfo=");
        sb.append(this.selectPoiInfo);
        sb.append(", skuPoiInfo=");
        sb.append(this.skuPoiInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getComboId() {
        return this.comboId;
    }

    public final Long getComboNum() {
        return this.comboNum;
    }

    public final String getSelectFxhMethod() {
        return this.selectFxhMethod;
    }

    public final ProductSelectPoiInfo getSelectPoiInfo() {
        return this.selectPoiInfo;
    }

    public final SkuParams getSkuParams() {
        return this.skuParams;
    }

    public final SkuPoiInfo getSkuPoiInfo() {
        return this.skuPoiInfo;
    }

    public SkuOrderParams() {
        this(null, null, null, null, null, null);
    }

    public SkuOrderParams(String str, Long l, SkuParams skuParams, String str2, ProductSelectPoiInfo productSelectPoiInfo, SkuPoiInfo skuPoiInfo) {
        this.comboId = str;
        this.comboNum = l;
        this.skuParams = skuParams;
        this.selectFxhMethod = str2;
        this.selectPoiInfo = productSelectPoiInfo;
        this.skuPoiInfo = skuPoiInfo;
    }
}
