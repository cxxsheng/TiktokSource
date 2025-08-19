package cn.everphoto.core.cvinfo.logic.recommend;

import cn.everphoto.model.ReframeBoundingBox;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SegmentInfoBean implements Serializable {

    @SerializedName("crop_cxy")
    public final ReframeBoundingBox clip;

    @SerializedName("end_time")
    public final float endTime;

    @SerializedName("segment_id")
    public final String fragmentId;

    @SerializedName("material_id")
    public final String materialId;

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

    public final String getMaterialId() {
        return this.materialId;
    }

    public final float getStartTime() {
        return this.startTime;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OptimizeInfo(materialId='");
        sb.append(this.materialId);
        sb.append("', startTime=");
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

    public SegmentInfoBean(String materialId, float f, float f2, String fragmentId, ReframeBoundingBox reframeBoundingBox) {
        Intrinsics.checkNotNullParameter(materialId, "materialId");
        Intrinsics.checkNotNullParameter(fragmentId, "fragmentId");
        this.materialId = materialId;
        this.startTime = f;
        this.endTime = f2;
        this.fragmentId = fragmentId;
        this.clip = reframeBoundingBox;
    }
}
