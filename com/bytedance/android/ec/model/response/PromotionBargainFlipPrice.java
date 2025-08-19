package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PromotionBargainFlipPrice implements Serializable {

    @SerializedName("price")
    public final Long price;

    @SerializedName("suffix")
    public final String suffix;

    public final PromotionBargainFlipPrice copy(Long l, String str) {
        return new PromotionBargainFlipPrice(l, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionBargainFlipPrice)) {
            return false;
        }
        PromotionBargainFlipPrice promotionBargainFlipPrice = (PromotionBargainFlipPrice) obj;
        return Intrinsics.areEqual(this.price, promotionBargainFlipPrice.price) && Intrinsics.areEqual(this.suffix, promotionBargainFlipPrice.suffix);
    }

    public int hashCode() {
        Long l = this.price;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.suffix;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionBargainFlipPrice(price=");
        sb.append(this.price);
        sb.append(", suffix=");
        sb.append(this.suffix);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getPrice() {
        return this.price;
    }

    public final String getSuffix() {
        return this.suffix;
    }

    public PromotionBargainFlipPrice() {
        this(null, null);
    }

    public PromotionBargainFlipPrice(Long l, String str) {
        this.price = l;
        this.suffix = str;
    }
}
