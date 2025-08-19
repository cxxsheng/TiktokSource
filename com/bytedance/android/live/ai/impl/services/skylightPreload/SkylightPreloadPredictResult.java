package com.bytedance.android.live.ai.impl.services.skylightPreload;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SkylightPreloadPredictResult {
    public final int code;
    public final String message;
    public final SkylightPreloadPredictResultStrategy strategy;

    public final SkylightPreloadPredictResult copy(int i, String message, SkylightPreloadPredictResultStrategy skylightPreloadPredictResultStrategy) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new SkylightPreloadPredictResult(i, message, skylightPreloadPredictResultStrategy);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkylightPreloadPredictResult)) {
            return false;
        }
        SkylightPreloadPredictResult skylightPreloadPredictResult = (SkylightPreloadPredictResult) obj;
        return this.code == skylightPreloadPredictResult.code && Intrinsics.areEqual(this.message, skylightPreloadPredictResult.message) && Intrinsics.areEqual(this.strategy, skylightPreloadPredictResult.strategy);
    }

    public int hashCode() {
        int iHashCode = ((this.code * 31) + this.message.hashCode()) * 31;
        SkylightPreloadPredictResultStrategy skylightPreloadPredictResultStrategy = this.strategy;
        return iHashCode + (skylightPreloadPredictResultStrategy == null ? 0 : skylightPreloadPredictResultStrategy.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkylightPreloadPredictResult(code=");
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

    public final SkylightPreloadPredictResultStrategy getStrategy() {
        return this.strategy;
    }

    public SkylightPreloadPredictResult() {
        this(0, "", null);
    }

    public SkylightPreloadPredictResult(int i, String message, SkylightPreloadPredictResultStrategy skylightPreloadPredictResultStrategy) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = i;
        this.message = message;
        this.strategy = skylightPreloadPredictResultStrategy;
    }
}
