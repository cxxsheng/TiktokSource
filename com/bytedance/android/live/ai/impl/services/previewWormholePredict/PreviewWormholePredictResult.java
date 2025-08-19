package com.bytedance.android.live.ai.impl.services.previewWormholePredict;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PreviewWormholePredictResult {
    public final int code;
    public final String message;
    public final PreviewWormholePredictResultStrategy strategy;

    public final PreviewWormholePredictResult copy(int i, String message, PreviewWormholePredictResultStrategy previewWormholePredictResultStrategy) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new PreviewWormholePredictResult(i, message, previewWormholePredictResultStrategy);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreviewWormholePredictResult)) {
            return false;
        }
        PreviewWormholePredictResult previewWormholePredictResult = (PreviewWormholePredictResult) obj;
        return this.code == previewWormholePredictResult.code && Intrinsics.areEqual(this.message, previewWormholePredictResult.message) && Intrinsics.areEqual(this.strategy, previewWormholePredictResult.strategy);
    }

    public int hashCode() {
        int iHashCode = ((this.code * 31) + this.message.hashCode()) * 31;
        PreviewWormholePredictResultStrategy previewWormholePredictResultStrategy = this.strategy;
        return iHashCode + (previewWormholePredictResultStrategy == null ? 0 : previewWormholePredictResultStrategy.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewWormholePredictResult(code=");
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

    public final PreviewWormholePredictResultStrategy getStrategy() {
        return this.strategy;
    }

    public PreviewWormholePredictResult() {
        this(0, "", null);
    }

    public PreviewWormholePredictResult(int i, String message, PreviewWormholePredictResultStrategy previewWormholePredictResultStrategy) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = i;
        this.message = message;
        this.strategy = previewWormholePredictResultStrategy;
    }
}
