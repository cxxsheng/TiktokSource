package com.bytedance.android.live.ai.impl.services.liveHeadPreload;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LiveHeadPreloadPredictResult {
    public final int code;
    public final String message;
    public final LiveHeadPreloadPredictResultStrategy strategy;

    public final LiveHeadPreloadPredictResult copy(int i, String message, LiveHeadPreloadPredictResultStrategy liveHeadPreloadPredictResultStrategy) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new LiveHeadPreloadPredictResult(i, message, liveHeadPreloadPredictResultStrategy);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveHeadPreloadPredictResult)) {
            return false;
        }
        LiveHeadPreloadPredictResult liveHeadPreloadPredictResult = (LiveHeadPreloadPredictResult) obj;
        return this.code == liveHeadPreloadPredictResult.code && Intrinsics.areEqual(this.message, liveHeadPreloadPredictResult.message) && Intrinsics.areEqual(this.strategy, liveHeadPreloadPredictResult.strategy);
    }

    public int hashCode() {
        int iHashCode = ((this.code * 31) + this.message.hashCode()) * 31;
        LiveHeadPreloadPredictResultStrategy liveHeadPreloadPredictResultStrategy = this.strategy;
        return iHashCode + (liveHeadPreloadPredictResultStrategy == null ? 0 : liveHeadPreloadPredictResultStrategy.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveHeadPreloadPredictResult(code=");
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

    public final LiveHeadPreloadPredictResultStrategy getStrategy() {
        return this.strategy;
    }

    public LiveHeadPreloadPredictResult() {
        this(0, "", null);
    }

    public LiveHeadPreloadPredictResult(int i, String message, LiveHeadPreloadPredictResultStrategy liveHeadPreloadPredictResultStrategy) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = i;
        this.message = message;
        this.strategy = liveHeadPreloadPredictResultStrategy;
    }
}
