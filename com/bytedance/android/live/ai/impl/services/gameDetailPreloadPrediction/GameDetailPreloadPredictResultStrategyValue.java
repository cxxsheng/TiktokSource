package com.bytedance.android.live.ai.impl.services.gameDetailPreloadPrediction;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class GameDetailPreloadPredictResultStrategyValue {

    @SerializedName("id")
    public final String id;

    @SerializedName("prob_adjust")
    public final Boolean prob_adjust;

    @SerializedName("prob_float")
    public final Float prob_float;

    public final GameDetailPreloadPredictResultStrategyValue copy(Boolean bool, Float f, String str) {
        return new GameDetailPreloadPredictResultStrategyValue(bool, f, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GameDetailPreloadPredictResultStrategyValue)) {
            return false;
        }
        GameDetailPreloadPredictResultStrategyValue gameDetailPreloadPredictResultStrategyValue = (GameDetailPreloadPredictResultStrategyValue) obj;
        return Intrinsics.areEqual(this.prob_adjust, gameDetailPreloadPredictResultStrategyValue.prob_adjust) && Intrinsics.areEqual((Object) this.prob_float, (Object) gameDetailPreloadPredictResultStrategyValue.prob_float) && Intrinsics.areEqual(this.id, gameDetailPreloadPredictResultStrategyValue.id);
    }

    public int hashCode() {
        Boolean bool = this.prob_adjust;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Float f = this.prob_float;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        String str = this.id;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameDetailPreloadPredictResultStrategyValue(prob_adjust=");
        sb.append(this.prob_adjust);
        sb.append(", prob_float=");
        sb.append(this.prob_float);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getId() {
        return this.id;
    }

    public final Boolean getProb_adjust() {
        return this.prob_adjust;
    }

    public final Float getProb_float() {
        return this.prob_float;
    }

    public GameDetailPreloadPredictResultStrategyValue() {
        this(null, null, null);
    }

    public GameDetailPreloadPredictResultStrategyValue(Boolean bool, Float f, String str) {
        this.prob_adjust = bool;
        this.prob_float = f;
        this.id = str;
    }
}
