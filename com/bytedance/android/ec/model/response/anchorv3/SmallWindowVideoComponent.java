package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class SmallWindowVideoComponent implements Serializable {

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final VideoModelStruct video;

    @SerializedName("video_link_url")
    public final String videoLinkUrl;

    public final VideoModelStruct getVideo() {
        return this.video;
    }

    public final String getVideoLinkUrl() {
        return this.videoLinkUrl;
    }
}
