package com.bytedance.android.live.ai.impl.services.previewAutoEnter;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PreviewAutoEnterPredictResult {
    public final int code;
    public final String message;
    public final PreviewAutoEnterPredictResultStrategy strategy;

    public final PreviewAutoEnterPredictResult copy(int i, String message, PreviewAutoEnterPredictResultStrategy previewAutoEnterPredictResultStrategy) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new PreviewAutoEnterPredictResult(i, message, previewAutoEnterPredictResultStrategy);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreviewAutoEnterPredictResult)) {
            return false;
        }
        PreviewAutoEnterPredictResult previewAutoEnterPredictResult = (PreviewAutoEnterPredictResult) obj;
        return this.code == previewAutoEnterPredictResult.code && Intrinsics.areEqual(this.message, previewAutoEnterPredictResult.message) && Intrinsics.areEqual(this.strategy, previewAutoEnterPredictResult.strategy);
    }

    public int hashCode() {
        int iHashCode = ((this.code * 31) + this.message.hashCode()) * 31;
        PreviewAutoEnterPredictResultStrategy previewAutoEnterPredictResultStrategy = this.strategy;
        return iHashCode + (previewAutoEnterPredictResultStrategy == null ? 0 : previewAutoEnterPredictResultStrategy.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewAutoEnterPredictResult(code=");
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

    public final PreviewAutoEnterPredictResultStrategy getStrategy() {
        return this.strategy;
    }

    public PreviewAutoEnterPredictResult() {
        this(0, "", null);
    }

    public PreviewAutoEnterPredictResult(int i, String message, PreviewAutoEnterPredictResultStrategy previewAutoEnterPredictResultStrategy) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = i;
        this.message = message;
        this.strategy = previewAutoEnterPredictResultStrategy;
    }
}
