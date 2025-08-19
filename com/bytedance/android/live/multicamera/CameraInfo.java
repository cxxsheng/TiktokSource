package com.bytedance.android.live.multicamera;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes34.dex */
public final class CameraInfo {

    @SerializedName("camera_id")
    public final long LIZ;

    @SerializedName("stream_id")
    public final long LIZIZ;

    @SerializedName("loading_text")
    public final String LIZJ;

    @SerializedName("switch_succ_toast")
    public final String LIZLLL;

    @SerializedName("camera_scene")
    public final int LJ;

    @SerializedName("camera_type")
    public final int LJFF;

    @SerializedName("animation_url")
    public final String LJI;

    @SerializedName("log_pb")
    public final String LJII = "";

    public final String LIZ() {
        return this.LJII;
    }

    public final String getAnimationUrl() {
        return this.LJI;
    }

    public final long getCameraId() {
        return this.LIZ;
    }

    public final int getCameraScene() {
        return this.LJ;
    }

    public final int getCameraType() {
        return this.LJFF;
    }

    public final long getStreamId() {
        return this.LIZIZ;
    }

    public final String getSwitchSuccessToast() {
        return this.LIZLLL;
    }

    public final String getSwitchingText() {
        return this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CameraInfo(cameraId=");
        sb.append(this.LIZ);
        sb.append(", streamId=");
        sb.append(this.LIZIZ);
        sb.append(", switchingText=");
        sb.append(this.LIZJ);
        sb.append(", switchSuccessToast=");
        sb.append(this.LIZLLL);
        sb.append(", cameraScene=");
        sb.append(this.LJ);
        sb.append(", cameraType=");
        sb.append(this.LJFF);
        sb.append(", animationUrl=");
        sb.append(this.LJI);
        sb.append(",logPb=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
