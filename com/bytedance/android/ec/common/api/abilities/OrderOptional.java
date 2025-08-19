package com.bytedance.android.ec.common.api.abilities;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class OrderOptional {
    public final NewBuyNowPreloadParams LIZ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OrderOptional) && Intrinsics.areEqual(this.LIZ, ((OrderOptional) obj).LIZ);
    }

    public final int hashCode() {
        NewBuyNowPreloadParams newBuyNowPreloadParams = this.LIZ;
        if (newBuyNowPreloadParams == null) {
            return 0;
        }
        return newBuyNowPreloadParams.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderOptional(preloadParams=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final NewBuyNowPreloadParams getPreloadParams() {
        return this.LIZ;
    }
}
