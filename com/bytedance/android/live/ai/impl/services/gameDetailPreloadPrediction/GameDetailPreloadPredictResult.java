package com.bytedance.android.live.ai.impl.services.gameDetailPreloadPrediction;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class GameDetailPreloadPredictResult {
    public final int code;
    public final String message;
    public final GameDetailPreloadPredictResultStrategy strategy;

    public final GameDetailPreloadPredictResult copy(int i, String message, GameDetailPreloadPredictResultStrategy gameDetailPreloadPredictResultStrategy) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new GameDetailPreloadPredictResult(i, message, gameDetailPreloadPredictResultStrategy);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GameDetailPreloadPredictResult)) {
            return false;
        }
        GameDetailPreloadPredictResult gameDetailPreloadPredictResult = (GameDetailPreloadPredictResult) obj;
        return this.code == gameDetailPreloadPredictResult.code && Intrinsics.areEqual(this.message, gameDetailPreloadPredictResult.message) && Intrinsics.areEqual(this.strategy, gameDetailPreloadPredictResult.strategy);
    }

    public int hashCode() {
        int iHashCode = ((this.code * 31) + this.message.hashCode()) * 31;
        GameDetailPreloadPredictResultStrategy gameDetailPreloadPredictResultStrategy = this.strategy;
        return iHashCode + (gameDetailPreloadPredictResultStrategy == null ? 0 : gameDetailPreloadPredictResultStrategy.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameDetailPreloadPredictResult(code=");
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

    public final GameDetailPreloadPredictResultStrategy getStrategy() {
        return this.strategy;
    }

    public GameDetailPreloadPredictResult() {
        this(0, "", null);
    }

    public GameDetailPreloadPredictResult(int i, String message, GameDetailPreloadPredictResultStrategy gameDetailPreloadPredictResultStrategy) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = i;
        this.message = message;
        this.strategy = gameDetailPreloadPredictResultStrategy;
    }
}
