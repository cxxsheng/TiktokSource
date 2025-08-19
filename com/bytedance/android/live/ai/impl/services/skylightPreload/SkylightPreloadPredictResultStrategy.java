package com.bytedance.android.live.ai.impl.services.skylightPreload;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SkylightPreloadPredictResultStrategy {

    @SerializedName("limit_time_end")
    public final String limitTimeEnd;

    @SerializedName("limit_time_start")
    public final String limitTimeStart;

    @SerializedName("predict_result")
    public final PredictResultStrategy predictPreloadResult;

    @SerializedName("type")
    public final int type;

    public final SkylightPreloadPredictResultStrategy copy(int i, String str, String str2, PredictResultStrategy predictResultStrategy) {
        return new SkylightPreloadPredictResultStrategy(i, str, str2, predictResultStrategy);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkylightPreloadPredictResultStrategy)) {
            return false;
        }
        SkylightPreloadPredictResultStrategy skylightPreloadPredictResultStrategy = (SkylightPreloadPredictResultStrategy) obj;
        return this.type == skylightPreloadPredictResultStrategy.type && Intrinsics.areEqual(this.limitTimeStart, skylightPreloadPredictResultStrategy.limitTimeStart) && Intrinsics.areEqual(this.limitTimeEnd, skylightPreloadPredictResultStrategy.limitTimeEnd) && Intrinsics.areEqual(this.predictPreloadResult, skylightPreloadPredictResultStrategy.predictPreloadResult);
    }

    public int hashCode() {
        int i = this.type * 31;
        String str = this.limitTimeStart;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.limitTimeEnd;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        PredictResultStrategy predictResultStrategy = this.predictPreloadResult;
        return iHashCode2 + (predictResultStrategy != null ? predictResultStrategy.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkylightPreloadPredictResultStrategy(type=");
        sb.append(this.type);
        sb.append(", limitTimeStart=");
        sb.append(this.limitTimeStart);
        sb.append(", limitTimeEnd=");
        sb.append(this.limitTimeEnd);
        sb.append(", predictPreloadResult=");
        sb.append(this.predictPreloadResult);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLimitTimeEnd() {
        return this.limitTimeEnd;
    }

    public final String getLimitTimeStart() {
        return this.limitTimeStart;
    }

    public final PredictResultStrategy getPredictPreloadResult() {
        return this.predictPreloadResult;
    }

    public final int getType() {
        return this.type;
    }

    public SkylightPreloadPredictResultStrategy() {
        this(0, null, null, null);
    }

    public SkylightPreloadPredictResultStrategy(int i, String str, String str2, PredictResultStrategy predictResultStrategy) {
        this.type = i;
        this.limitTimeStart = str;
        this.limitTimeEnd = str2;
        this.predictPreloadResult = predictResultStrategy;
    }
}
