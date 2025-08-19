package com.bytedance.android.ec.model.live.ligo;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class DynamicRegionIdentifier {
    public Integer LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DynamicRegionIdentifier)) {
            return false;
        }
        DynamicRegionIdentifier dynamicRegionIdentifier = (DynamicRegionIdentifier) obj;
        return Intrinsics.areEqual(this.LIZ, dynamicRegionIdentifier.LIZ) && Intrinsics.areEqual(this.LIZIZ, dynamicRegionIdentifier.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final Integer getId() {
        return this.LIZ;
    }

    public final String getTag() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id=");
        sb.append(this.LIZ);
        sb.append(", tag=");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public final void setId(Integer num) {
        this.LIZ = num;
    }

    public DynamicRegionIdentifier(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
