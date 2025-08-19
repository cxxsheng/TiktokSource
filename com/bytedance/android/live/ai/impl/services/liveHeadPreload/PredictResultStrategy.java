package com.bytedance.android.live.ai.impl.services.liveHeadPreload;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PredictResultStrategy {

    @SerializedName("aweme_id")
    public final String awemeId;

    @SerializedName("duration")
    public final long duration;

    @SerializedName("enter_from_merge")
    public final String enterFromMerge;

    @SerializedName("predict_prob")
    public final Float predictProb;

    @SerializedName("room_id")
    public final Long roomId;

    @SerializedName("start_time")
    public final long startTime;

    @SerializedName("value")
    public final boolean value;

    public final PredictResultStrategy copy(boolean z, long j, long j2, Long l, String str, String str2, Float f) {
        return new PredictResultStrategy(z, j, j2, l, str, str2, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PredictResultStrategy)) {
            return false;
        }
        PredictResultStrategy predictResultStrategy = (PredictResultStrategy) obj;
        return this.value == predictResultStrategy.value && this.startTime == predictResultStrategy.startTime && this.duration == predictResultStrategy.duration && Intrinsics.areEqual(this.roomId, predictResultStrategy.roomId) && Intrinsics.areEqual(this.awemeId, predictResultStrategy.awemeId) && Intrinsics.areEqual(this.enterFromMerge, predictResultStrategy.enterFromMerge) && Intrinsics.areEqual((Object) this.predictProb, (Object) predictResultStrategy.predictProb);
    }

    public int hashCode() {
        int i = this.value ? 1231 : 1237;
        long j = this.startTime;
        int i2 = ((i * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.duration;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        Long l = this.roomId;
        int iHashCode = (i3 + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.awemeId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.enterFromMerge;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f = this.predictProb;
        return iHashCode3 + (f != null ? f.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PredictResultStrategy(value=");
        sb.append(this.value);
        sb.append(", startTime=");
        sb.append(this.startTime);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", roomId=");
        sb.append(this.roomId);
        sb.append(", awemeId=");
        sb.append(this.awemeId);
        sb.append(", enterFromMerge=");
        sb.append(this.enterFromMerge);
        sb.append(", predictProb=");
        sb.append(this.predictProb);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getEnterFromMerge() {
        return this.enterFromMerge;
    }

    public final Float getPredictProb() {
        return this.predictProb;
    }

    public final Long getRoomId() {
        return this.roomId;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final boolean getValue() {
        return this.value;
    }

    public PredictResultStrategy() {
        this(false, 0L, 0L, null, null, null, null);
    }

    public PredictResultStrategy(boolean z, long j, long j2, Long l, String str, String str2, Float f) {
        this.value = z;
        this.startTime = j;
        this.duration = j2;
        this.roomId = l;
        this.awemeId = str;
        this.enterFromMerge = str2;
        this.predictProb = f;
    }
}
