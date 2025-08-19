package com.bytedance.android.live.ktv.common.model.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class RateRange {

    @SerializedName("ceiling")
    public final Long LIZ;

    @SerializedName("floor")
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RateRange)) {
            return false;
        }
        RateRange rateRange = (RateRange) obj;
        return Intrinsics.areEqual(this.LIZ, rateRange.LIZ) && Intrinsics.areEqual(this.LIZIZ, rateRange.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RateRange(ceiling=");
        sb.append(this.LIZ);
        sb.append(", floor=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getCeiling() {
        return this.LIZ;
    }

    public final Long getFloor() {
        return this.LIZIZ;
    }

    public RateRange() {
        this(null, null);
    }

    public RateRange(Long l, Long l2) {
        this.LIZ = l;
        this.LIZIZ = l2;
    }
}
