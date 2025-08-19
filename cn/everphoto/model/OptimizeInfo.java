package cn.everphoto.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class OptimizeInfo implements Serializable {

    @SerializedName("clip")
    public final ReframeBoundingBox clip;

    @SerializedName("end_time")
    public final float endTime;

    @SerializedName("segment_id")
    public final String fragmentId;

    @SerializedName("start_time")
    public final float startTime;

    public final ReframeBoundingBox getClip() {
        return this.clip;
    }

    public final float getEndTime() {
        return this.endTime;
    }

    public final String getFragmentId() {
        return this.fragmentId;
    }

    public final float getStartTime() {
        return this.startTime;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OptimizeInfo(startTime=");
        sb.append(this.startTime);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(", fragmentId='");
        sb.append(this.fragmentId);
        sb.append("', clip=");
        sb.append(this.clip);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public OptimizeInfo(float f, float f2, String fragmentId, ReframeBoundingBox clip) {
        Intrinsics.checkNotNullParameter(fragmentId, "fragmentId");
        Intrinsics.checkNotNullParameter(clip, "clip");
        this.startTime = f;
        this.endTime = f2;
        this.fragmentId = fragmentId;
        this.clip = clip;
    }
}
