package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ECProductBottomItem {

    @SerializedName("cover_url")
    public final String LIZ;

    @SerializedName("min_price")
    public final long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECProductBottomItem)) {
            return false;
        }
        ECProductBottomItem eCProductBottomItem = (ECProductBottomItem) obj;
        return Intrinsics.areEqual(this.LIZ, eCProductBottomItem.LIZ) && this.LIZIZ == eCProductBottomItem.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECProductBottomItem(coverUrl=");
        sb.append(this.LIZ);
        sb.append(", minPrice=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCoverUrl() {
        return this.LIZ;
    }

    public final long getMinPrice() {
        return this.LIZIZ;
    }

    public ECProductBottomItem() {
        this(null, 0L);
    }

    public ECProductBottomItem(String str, long j) {
        this.LIZ = str;
        this.LIZIZ = j;
    }
}
