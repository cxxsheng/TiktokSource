package com.bytedance.android.ec.model.response;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECPreSaleData implements Serializable {

    @SerializedName("deposit_price")
    public final long depositPrice;

    @SerializedName("discount_desc")
    public final String discountDesc;

    @SerializedName("origin_price")
    public final long originPrice;

    @SerializedName("shop_svalue")
    public final long shopSValue;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.originPrice), Long.valueOf(this.depositPrice), Long.valueOf(this.shopSValue), this.discountDesc};
    }

    public final ECPreSaleData copy(long j, long j2, long j3, String discountDesc) {
        Intrinsics.checkNotNullParameter(discountDesc, "discountDesc");
        return new ECPreSaleData(j, j2, j3, discountDesc);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ECPreSaleData) {
            return CheckNpe.checkEqual(((ECPreSaleData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ECPreSaleData:%s,%s,%s,%s", getObjects());
    }

    public final long getDepositPrice() {
        return this.depositPrice;
    }

    public final String getDiscountDesc() {
        return this.discountDesc;
    }

    public final long getOriginPrice() {
        return this.originPrice;
    }

    public final long getShopSValue() {
        return this.shopSValue;
    }

    public ECPreSaleData(long j, long j2, long j3, String discountDesc) {
        Intrinsics.checkNotNullParameter(discountDesc, "discountDesc");
        this.originPrice = j;
        this.depositPrice = j2;
        this.shopSValue = j3;
        this.discountDesc = discountDesc;
    }
}
