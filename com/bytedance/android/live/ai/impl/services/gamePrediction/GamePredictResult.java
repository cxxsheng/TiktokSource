package com.bytedance.android.live.ai.impl.services.gamePrediction;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GamePredictResult {
    public final int code;
    public final String message;
    public final GamePredictResultStrategy strategy;

    public final GamePredictResult copy(int i, String message, GamePredictResultStrategy gamePredictResultStrategy) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new GamePredictResult(i, message, gamePredictResultStrategy);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GamePredictResult)) {
            return false;
        }
        GamePredictResult gamePredictResult = (GamePredictResult) obj;
        return this.code == gamePredictResult.code && Intrinsics.areEqual(this.message, gamePredictResult.message) && Intrinsics.areEqual(this.strategy, gamePredictResult.strategy);
    }

    public int hashCode() {
        int iHashCode = ((this.code * 31) + this.message.hashCode()) * 31;
        GamePredictResultStrategy gamePredictResultStrategy = this.strategy;
        return iHashCode + (gamePredictResultStrategy == null ? 0 : gamePredictResultStrategy.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GamePredictResult(code=");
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

    public final GamePredictResultStrategy getStrategy() {
        return this.strategy;
    }

    public GamePredictResult() {
        this(0, "", null);
    }

    public GamePredictResult(int i, String message, GamePredictResultStrategy gamePredictResultStrategy) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = i;
        this.message = message;
        this.strategy = gamePredictResultStrategy;
    }
}
