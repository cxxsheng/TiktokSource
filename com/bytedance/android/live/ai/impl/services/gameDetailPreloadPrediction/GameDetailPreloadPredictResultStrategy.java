package com.bytedance.android.live.ai.impl.services.gameDetailPreloadPrediction;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class GameDetailPreloadPredictResultStrategy {

    @SerializedName("type")
    public final int type;

    @SerializedName("value")
    public final GameDetailPreloadPredictResultStrategyValue value;

    public final GameDetailPreloadPredictResultStrategy copy(int i, GameDetailPreloadPredictResultStrategyValue gameDetailPreloadPredictResultStrategyValue) {
        return new GameDetailPreloadPredictResultStrategy(i, gameDetailPreloadPredictResultStrategyValue);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GameDetailPreloadPredictResultStrategy)) {
            return false;
        }
        GameDetailPreloadPredictResultStrategy gameDetailPreloadPredictResultStrategy = (GameDetailPreloadPredictResultStrategy) obj;
        return this.type == gameDetailPreloadPredictResultStrategy.type && Intrinsics.areEqual(this.value, gameDetailPreloadPredictResultStrategy.value);
    }

    public int hashCode() {
        int i = this.type * 31;
        GameDetailPreloadPredictResultStrategyValue gameDetailPreloadPredictResultStrategyValue = this.value;
        return i + (gameDetailPreloadPredictResultStrategyValue == null ? 0 : gameDetailPreloadPredictResultStrategyValue.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameDetailPreloadPredictResultStrategy(type=");
        sb.append(this.type);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getType() {
        return this.type;
    }

    public final GameDetailPreloadPredictResultStrategyValue getValue() {
        return this.value;
    }

    public GameDetailPreloadPredictResultStrategy() {
        this(0, null);
    }

    public GameDetailPreloadPredictResultStrategy(int i, GameDetailPreloadPredictResultStrategyValue gameDetailPreloadPredictResultStrategyValue) {
        this.type = i;
        this.value = gameDetailPreloadPredictResultStrategyValue;
    }
}
