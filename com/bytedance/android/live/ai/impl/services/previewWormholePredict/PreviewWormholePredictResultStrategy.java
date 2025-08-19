package com.bytedance.android.live.ai.impl.services.previewWormholePredict;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PreviewWormholePredictResultStrategy {

    @SerializedName("duration")
    public final Long duration;

    @SerializedName("enter_from_merge")
    public final String enterFromMerge;

    @SerializedName("next_predict_time")
    public final Long nextPredictTime;

    @SerializedName("preview_room_id")
    public final Long roomId;

    @SerializedName("start_time")
    public final Long startTime;

    @SerializedName("trigger_time")
    public final Long triggerTime;

    @SerializedName("value")
    public final Boolean value;

    public final PreviewWormholePredictResultStrategy copy(Boolean bool, Long l, Long l2, Long l3, Long l4, String str, Long l5) {
        return new PreviewWormholePredictResultStrategy(bool, l, l2, l3, l4, str, l5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreviewWormholePredictResultStrategy)) {
            return false;
        }
        PreviewWormholePredictResultStrategy previewWormholePredictResultStrategy = (PreviewWormholePredictResultStrategy) obj;
        return Intrinsics.areEqual(this.value, previewWormholePredictResultStrategy.value) && Intrinsics.areEqual(this.startTime, previewWormholePredictResultStrategy.startTime) && Intrinsics.areEqual(this.duration, previewWormholePredictResultStrategy.duration) && Intrinsics.areEqual(this.triggerTime, previewWormholePredictResultStrategy.triggerTime) && Intrinsics.areEqual(this.roomId, previewWormholePredictResultStrategy.roomId) && Intrinsics.areEqual(this.enterFromMerge, previewWormholePredictResultStrategy.enterFromMerge) && Intrinsics.areEqual(this.nextPredictTime, previewWormholePredictResultStrategy.nextPredictTime);
    }

    public int hashCode() {
        Boolean bool = this.value;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l = this.startTime;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.duration;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.triggerTime;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.roomId;
        int iHashCode5 = (iHashCode4 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str = this.enterFromMerge;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        Long l5 = this.nextPredictTime;
        return iHashCode6 + (l5 != null ? l5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewWormholePredictResultStrategy(value=");
        sb.append(this.value);
        sb.append(", startTime=");
        sb.append(this.startTime);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", triggerTime=");
        sb.append(this.triggerTime);
        sb.append(", roomId=");
        sb.append(this.roomId);
        sb.append(", enterFromMerge=");
        sb.append(this.enterFromMerge);
        sb.append(", nextPredictTime=");
        sb.append(this.nextPredictTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final String getEnterFromMerge() {
        return this.enterFromMerge;
    }

    public final Long getNextPredictTime() {
        return this.nextPredictTime;
    }

    public final Long getRoomId() {
        return this.roomId;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public final Long getTriggerTime() {
        return this.triggerTime;
    }

    public final Boolean getValue() {
        return this.value;
    }

    public PreviewWormholePredictResultStrategy() {
        this(Boolean.FALSE, null, null, null, null, null, null);
    }

    public PreviewWormholePredictResultStrategy(Boolean bool, Long l, Long l2, Long l3, Long l4, String str, Long l5) {
        this.value = bool;
        this.startTime = l;
        this.duration = l2;
        this.triggerTime = l3;
        this.roomId = l4;
        this.enterFromMerge = str;
        this.nextPredictTime = l5;
    }
}
