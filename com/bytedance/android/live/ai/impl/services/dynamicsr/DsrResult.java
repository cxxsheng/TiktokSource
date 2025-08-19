package com.bytedance.android.live.ai.impl.services.dynamicsr;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DsrResult {
    public final int code;
    public final String message;
    public final SRStrategy strategy;

    public final DsrResult copy(int i, String message, SRStrategy sRStrategy) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new DsrResult(i, message, sRStrategy);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DsrResult)) {
            return false;
        }
        DsrResult dsrResult = (DsrResult) obj;
        return this.code == dsrResult.code && Intrinsics.areEqual(this.message, dsrResult.message) && Intrinsics.areEqual(this.strategy, dsrResult.strategy);
    }

    public int hashCode() {
        int iHashCode = ((this.code * 31) + this.message.hashCode()) * 31;
        SRStrategy sRStrategy = this.strategy;
        return iHashCode + (sRStrategy == null ? 0 : sRStrategy.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DsrResult(code=");
        sb.append(this.code);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", strategy=");
        sb.append(this.strategy);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public final SRStrategy getStrategy() {
        return this.strategy;
    }

    public DsrResult() {
        this(0, "", null);
    }

    public DsrResult(int i, String message, SRStrategy sRStrategy) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = i;
        this.message = message;
        this.strategy = sRStrategy;
    }
}
