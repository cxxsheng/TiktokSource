package com.bytedance.android.live.ai.impl.services.previewAutoEnter;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PreviewAutoEnterPredictResultStrategy {

    @SerializedName("anchor_id")
    public final Long anchorId;

    @SerializedName("cached_predict_auto_enter_enable")
    public final Boolean cachedPredictAutoEnterEnable;

    @SerializedName("cached_predict_auto_enter_stay_duration")
    public final Long cachedPredictAutoEnterStayDuration;

    @SerializedName("enter_from_merge")
    public final String enterFromMerge;

    @SerializedName("predict_auto_enter_enable")
    public final Boolean predictAutoEnterEnable;

    @SerializedName("predict_auto_enter_stay_duration")
    public final Long predictAutoEnterStayDuration;

    @SerializedName("room_id")
    public final Long roomId;

    @SerializedName("start_predict_timestamp")
    public final long startPredictTimestamp;

    @SerializedName("update_cache_enable")
    public final Boolean updateCacheEnable;

    public final PreviewAutoEnterPredictResultStrategy copy(Boolean bool, Long l, long j, Long l2, Long l3, String str, Boolean bool2, Boolean bool3, Long l4) {
        return new PreviewAutoEnterPredictResultStrategy(bool, l, j, l2, l3, str, bool2, bool3, l4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreviewAutoEnterPredictResultStrategy)) {
            return false;
        }
        PreviewAutoEnterPredictResultStrategy previewAutoEnterPredictResultStrategy = (PreviewAutoEnterPredictResultStrategy) obj;
        return Intrinsics.areEqual(this.predictAutoEnterEnable, previewAutoEnterPredictResultStrategy.predictAutoEnterEnable) && Intrinsics.areEqual(this.predictAutoEnterStayDuration, previewAutoEnterPredictResultStrategy.predictAutoEnterStayDuration) && this.startPredictTimestamp == previewAutoEnterPredictResultStrategy.startPredictTimestamp && Intrinsics.areEqual(this.roomId, previewAutoEnterPredictResultStrategy.roomId) && Intrinsics.areEqual(this.anchorId, previewAutoEnterPredictResultStrategy.anchorId) && Intrinsics.areEqual(this.enterFromMerge, previewAutoEnterPredictResultStrategy.enterFromMerge) && Intrinsics.areEqual(this.updateCacheEnable, previewAutoEnterPredictResultStrategy.updateCacheEnable) && Intrinsics.areEqual(this.cachedPredictAutoEnterEnable, previewAutoEnterPredictResultStrategy.cachedPredictAutoEnterEnable) && Intrinsics.areEqual(this.cachedPredictAutoEnterStayDuration, previewAutoEnterPredictResultStrategy.cachedPredictAutoEnterStayDuration);
    }

    public int hashCode() {
        Boolean bool = this.predictAutoEnterEnable;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l = this.predictAutoEnterStayDuration;
        int iHashCode2 = l == null ? 0 : l.hashCode();
        long j = this.startPredictTimestamp;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Long l2 = this.roomId;
        int iHashCode3 = (i + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.anchorId;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str = this.enterFromMerge;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool2 = this.updateCacheEnable;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.cachedPredictAutoEnterEnable;
        int iHashCode7 = (iHashCode6 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Long l4 = this.cachedPredictAutoEnterStayDuration;
        return iHashCode7 + (l4 != null ? l4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewAutoEnterPredictResultStrategy(predictAutoEnterEnable=");
        sb.append(this.predictAutoEnterEnable);
        sb.append(", predictAutoEnterStayDuration=");
        sb.append(this.predictAutoEnterStayDuration);
        sb.append(", startPredictTimestamp=");
        sb.append(this.startPredictTimestamp);
        sb.append(", roomId=");
        sb.append(this.roomId);
        sb.append(", anchorId=");
        sb.append(this.anchorId);
        sb.append(", enterFromMerge=");
        sb.append(this.enterFromMerge);
        sb.append(", updateCacheEnable=");
        sb.append(this.updateCacheEnable);
        sb.append(", cachedPredictAutoEnterEnable=");
        sb.append(this.cachedPredictAutoEnterEnable);
        sb.append(", cachedPredictAutoEnterStayDuration=");
        sb.append(this.cachedPredictAutoEnterStayDuration);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getAnchorId() {
        return this.anchorId;
    }

    public final Boolean getCachedPredictAutoEnterEnable() {
        return this.cachedPredictAutoEnterEnable;
    }

    public final Long getCachedPredictAutoEnterStayDuration() {
        return this.cachedPredictAutoEnterStayDuration;
    }

    public final String getEnterFromMerge() {
        return this.enterFromMerge;
    }

    public final Boolean getPredictAutoEnterEnable() {
        return this.predictAutoEnterEnable;
    }

    public final Long getPredictAutoEnterStayDuration() {
        return this.predictAutoEnterStayDuration;
    }

    public final Long getRoomId() {
        return this.roomId;
    }

    public final long getStartPredictTimestamp() {
        return this.startPredictTimestamp;
    }

    public final Boolean getUpdateCacheEnable() {
        return this.updateCacheEnable;
    }

    public PreviewAutoEnterPredictResultStrategy() {
        this(Boolean.FALSE, -1L, 0L, null, null, null, Boolean.FALSE, Boolean.FALSE, -1L);
    }

    public PreviewAutoEnterPredictResultStrategy(Boolean bool, Long l, long j, Long l2, Long l3, String str, Boolean bool2, Boolean bool3, Long l4) {
        this.predictAutoEnterEnable = bool;
        this.predictAutoEnterStayDuration = l;
        this.startPredictTimestamp = j;
        this.roomId = l2;
        this.anchorId = l3;
        this.enterFromMerge = str;
        this.updateCacheEnable = bool2;
        this.cachedPredictAutoEnterEnable = bool3;
        this.cachedPredictAutoEnterStayDuration = l4;
    }
}
