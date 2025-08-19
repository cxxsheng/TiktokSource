package com.bytedance.android.ec.model.playback;

import com.bytedance.android.ec.model.response.ECPromotion;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes7.dex */
public final class ReplayCard implements Serializable {

    @SerializedName("promotion")
    public final ECPromotion promotion;

    @SerializedName("subtitles")
    public final List<ExplainReplaySubTitle> subTitle;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final ExplainPlaybackVideoInfo videoInfo;

    @SerializedName("video_mbr")
    public final ECReplayVideo videoMbr;

    public final ECPromotion getPromotion() {
        return this.promotion;
    }

    public final List<ExplainReplaySubTitle> getSubTitle() {
        return this.subTitle;
    }

    public final ExplainPlaybackVideoInfo getVideoInfo() {
        return this.videoInfo;
    }

    public final ECReplayVideo getVideoMbr() {
        return this.videoMbr;
    }
}
