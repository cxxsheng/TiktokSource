package com.bytedance.android.live.ai.impl.services.innerPredict;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class InnerPredictResult {
    public final int code;
    public final String message;
    public final InnerPredictResultStrategy strategy;

    public final InnerPredictResult copy(int i, String message, InnerPredictResultStrategy innerPredictResultStrategy) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new InnerPredictResult(i, message, innerPredictResultStrategy);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InnerPredictResult)) {
            return false;
        }
        InnerPredictResult innerPredictResult = (InnerPredictResult) obj;
        return this.code == innerPredictResult.code && Intrinsics.areEqual(this.message, innerPredictResult.message) && Intrinsics.areEqual(this.strategy, innerPredictResult.strategy);
    }

    public int hashCode() {
        int iHashCode = ((this.code * 31) + this.message.hashCode()) * 31;
        InnerPredictResultStrategy innerPredictResultStrategy = this.strategy;
        return iHashCode + (innerPredictResultStrategy == null ? 0 : innerPredictResultStrategy.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InnerPredictResult(code=");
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

    public final InnerPredictResultStrategy getStrategy() {
        return this.strategy;
    }

    public InnerPredictResult() {
        this(0, "", null);
    }

    public InnerPredictResult(int i, String message, InnerPredictResultStrategy innerPredictResultStrategy) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = i;
        this.message = message;
        this.strategy = innerPredictResultStrategy;
    }
}
