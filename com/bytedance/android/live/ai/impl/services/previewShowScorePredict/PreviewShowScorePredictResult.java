package com.bytedance.android.live.ai.impl.services.previewShowScorePredict;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PreviewShowScorePredictResult {
    public final int code;
    public final String message;
    public final PreviewShowScorePredictResultStrategy strategy;

    public final PreviewShowScorePredictResult copy(int i, String message, PreviewShowScorePredictResultStrategy previewShowScorePredictResultStrategy) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new PreviewShowScorePredictResult(i, message, previewShowScorePredictResultStrategy);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreviewShowScorePredictResult)) {
            return false;
        }
        PreviewShowScorePredictResult previewShowScorePredictResult = (PreviewShowScorePredictResult) obj;
        return this.code == previewShowScorePredictResult.code && Intrinsics.areEqual(this.message, previewShowScorePredictResult.message) && Intrinsics.areEqual(this.strategy, previewShowScorePredictResult.strategy);
    }

    public int hashCode() {
        int iHashCode = ((this.code * 31) + this.message.hashCode()) * 31;
        PreviewShowScorePredictResultStrategy previewShowScorePredictResultStrategy = this.strategy;
        return iHashCode + (previewShowScorePredictResultStrategy == null ? 0 : previewShowScorePredictResultStrategy.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewShowScorePredictResult(code=");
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

    public final PreviewShowScorePredictResultStrategy getStrategy() {
        return this.strategy;
    }

    public PreviewShowScorePredictResult() {
        this(0, "", null);
    }

    public PreviewShowScorePredictResult(int i, String message, PreviewShowScorePredictResultStrategy previewShowScorePredictResultStrategy) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = i;
        this.message = message;
        this.strategy = previewShowScorePredictResultStrategy;
    }
}
