package com.bytedance.android.live.ai.impl.services.resolution;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ResolutionResult {
    public final int code;
    public final String message;
    public final PredictResolutionStrategy strategy;

    public final ResolutionResult copy(int i, String message, PredictResolutionStrategy predictResolutionStrategy) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new ResolutionResult(i, message, predictResolutionStrategy);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResolutionResult)) {
            return false;
        }
        ResolutionResult resolutionResult = (ResolutionResult) obj;
        return this.code == resolutionResult.code && Intrinsics.areEqual(this.message, resolutionResult.message) && Intrinsics.areEqual(this.strategy, resolutionResult.strategy);
    }

    public int hashCode() {
        int iHashCode = ((this.code * 31) + this.message.hashCode()) * 31;
        PredictResolutionStrategy predictResolutionStrategy = this.strategy;
        return iHashCode + (predictResolutionStrategy == null ? 0 : predictResolutionStrategy.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResolutionResult(code=");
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

    public final PredictResolutionStrategy getStrategy() {
        return this.strategy;
    }

    public ResolutionResult() {
        this(0, "", null);
    }

    public ResolutionResult(int i, String message, PredictResolutionStrategy predictResolutionStrategy) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = i;
        this.message = message;
        this.strategy = predictResolutionStrategy;
    }
}
