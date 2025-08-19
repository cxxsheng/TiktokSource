package com.bytedance.android.live.multicamera;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes34.dex */
public final class MultiCameraInfoList {

    @SerializedName("multi_stream_cameras")
    public List<CameraInfo> LIZ;

    @SerializedName("biz_type")
    public Integer LIZIZ = 0;

    public final Integer getBizType() {
        return this.LIZIZ;
    }

    public final List<CameraInfo> getCamerasInfo() {
        return this.LIZ;
    }
}
