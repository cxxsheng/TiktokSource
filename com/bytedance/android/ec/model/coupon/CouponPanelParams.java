package com.bytedance.android.ec.model.coupon;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CouponPanelParams {
    public final String skuPrice;

    public final CouponPanelParams copy(String str) {
        return new CouponPanelParams(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CouponPanelParams) && Intrinsics.areEqual(this.skuPrice, ((CouponPanelParams) obj).skuPrice);
    }

    public int hashCode() {
        String str = this.skuPrice;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponPanelParams(skuPrice=");
        sb.append(this.skuPrice);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSkuPrice() {
        return this.skuPrice;
    }

    public CouponPanelParams() {
        this(null);
    }

    public CouponPanelParams(String str) {
        this.skuPrice = str;
    }
}
