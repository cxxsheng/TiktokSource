package com.bytedance.android.live.ai.api.business.asr;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AsrPredictResult {
    public final int code;
    public final String message;
    public final AsrResultStrategy strategy;

    public final AsrPredictResult copy(int i, String message, AsrResultStrategy asrResultStrategy) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new AsrPredictResult(i, message, asrResultStrategy);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AsrPredictResult)) {
            return false;
        }
        AsrPredictResult asrPredictResult = (AsrPredictResult) obj;
        return this.code == asrPredictResult.code && Intrinsics.areEqual(this.message, asrPredictResult.message) && Intrinsics.areEqual(this.strategy, asrPredictResult.strategy);
    }

    public int hashCode() {
        int iHashCode = ((this.code * 31) + this.message.hashCode()) * 31;
        AsrResultStrategy asrResultStrategy = this.strategy;
        return iHashCode + (asrResultStrategy == null ? 0 : asrResultStrategy.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AsrPredictResult(code=");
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

    public final AsrResultStrategy getStrategy() {
        return this.strategy;
    }

    public AsrPredictResult() {
        this(0, "", null);
    }

    public AsrPredictResult(int i, String message, AsrResultStrategy asrResultStrategy) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = i;
        this.message = message;
        this.strategy = asrResultStrategy;
    }
}
