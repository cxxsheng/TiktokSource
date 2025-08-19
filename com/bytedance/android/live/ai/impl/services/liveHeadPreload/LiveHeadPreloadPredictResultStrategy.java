package com.bytedance.android.live.ai.impl.services.liveHeadPreload;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LiveHeadPreloadPredictResultStrategy {

    @SerializedName("predict_result")
    public final PredictResultStrategy predictPreloadResult;

    @SerializedName("type")
    public final int type;

    public final LiveHeadPreloadPredictResultStrategy copy(int i, PredictResultStrategy predictResultStrategy) {
        return new LiveHeadPreloadPredictResultStrategy(i, predictResultStrategy);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveHeadPreloadPredictResultStrategy)) {
            return false;
        }
        LiveHeadPreloadPredictResultStrategy liveHeadPreloadPredictResultStrategy = (LiveHeadPreloadPredictResultStrategy) obj;
        return this.type == liveHeadPreloadPredictResultStrategy.type && Intrinsics.areEqual(this.predictPreloadResult, liveHeadPreloadPredictResultStrategy.predictPreloadResult);
    }

    public int hashCode() {
        int i = this.type * 31;
        PredictResultStrategy predictResultStrategy = this.predictPreloadResult;
        return i + (predictResultStrategy == null ? 0 : predictResultStrategy.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveHeadPreloadPredictResultStrategy(type=");
        sb.append(this.type);
        sb.append(", predictPreloadResult=");
        sb.append(this.predictPreloadResult);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PredictResultStrategy getPredictPreloadResult() {
        return this.predictPreloadResult;
    }

    public final int getType() {
        return this.type;
    }

    public LiveHeadPreloadPredictResultStrategy() {
        this(0, null);
    }

    public LiveHeadPreloadPredictResultStrategy(int i, PredictResultStrategy predictResultStrategy) {
        this.type = i;
        this.predictPreloadResult = predictResultStrategy;
    }
}
