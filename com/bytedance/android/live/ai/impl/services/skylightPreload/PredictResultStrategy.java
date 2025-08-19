package com.bytedance.android.live.ai.impl.services.skylightPreload;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PredictResultStrategy {

    @SerializedName("anchor_id")
    public final Long anchorId;

    @SerializedName("duration")
    public final Long duration;

    @SerializedName("index")
    public final Integer index;

    @SerializedName("predict_prob")
    public final Float predictProb;

    @SerializedName("room_id")
    public final Long roomId;

    @SerializedName("start_time")
    public final Long startTime;

    @SerializedName("value")
    public final boolean value;

    public final PredictResultStrategy copy(boolean z, Long l, Long l2, Integer num, Long l3, Long l4, Float f) {
        return new PredictResultStrategy(z, l, l2, num, l3, l4, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PredictResultStrategy)) {
            return false;
        }
        PredictResultStrategy predictResultStrategy = (PredictResultStrategy) obj;
        return this.value == predictResultStrategy.value && Intrinsics.areEqual(this.startTime, predictResultStrategy.startTime) && Intrinsics.areEqual(this.duration, predictResultStrategy.duration) && Intrinsics.areEqual(this.index, predictResultStrategy.index) && Intrinsics.areEqual(this.roomId, predictResultStrategy.roomId) && Intrinsics.areEqual(this.anchorId, predictResultStrategy.anchorId) && Intrinsics.areEqual((Object) this.predictProb, (Object) predictResultStrategy.predictProb);
    }

    public int hashCode() {
        int i = (this.value ? 1231 : 1237) * 31;
        Long l = this.startTime;
        int iHashCode = (i + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.duration;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.index;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Long l3 = this.roomId;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.anchorId;
        int iHashCode5 = (iHashCode4 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Float f = this.predictProb;
        return iHashCode5 + (f != null ? f.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PredictResultStrategy(value=");
        sb.append(this.value);
        sb.append(", startTime=");
        sb.append(this.startTime);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", index=");
        sb.append(this.index);
        sb.append(", roomId=");
        sb.append(this.roomId);
        sb.append(", anchorId=");
        sb.append(this.anchorId);
        sb.append(", predictProb=");
        sb.append(this.predictProb);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getAnchorId() {
        return this.anchorId;
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final Integer getIndex() {
        return this.index;
    }

    public final Float getPredictProb() {
        return this.predictProb;
    }

    public final Long getRoomId() {
        return this.roomId;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public final boolean getValue() {
        return this.value;
    }

    public PredictResultStrategy() {
        this(false, null, null, null, null, null, null);
    }

    public PredictResultStrategy(boolean z, Long l, Long l2, Integer num, Long l3, Long l4, Float f) {
        this.value = z;
        this.startTime = l;
        this.duration = l2;
        this.index = num;
        this.roomId = l3;
        this.anchorId = l4;
        this.predictProb = f;
    }
}
