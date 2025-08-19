package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class Price implements Serializable {

    @SerializedName("header")
    public final String header;

    @SerializedName("min_price")
    public final long minPrice;

    public final Price copy(String str, long j) {
        return new Price(str, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Price)) {
            return false;
        }
        Price price = (Price) obj;
        return Intrinsics.areEqual(this.header, price.header) && this.minPrice == price.minPrice;
    }

    public int hashCode() {
        String str = this.header;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.minPrice;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Price(header=");
        sb.append(this.header);
        sb.append(", minPrice=");
        sb.append(this.minPrice);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getHeader() {
        return this.header;
    }

    public final long getMinPrice() {
        return this.minPrice;
    }

    public Price() {
        this(null, 0L);
    }

    public Price(String str, long j) {
        this.header = str;
        this.minPrice = j;
    }
}
