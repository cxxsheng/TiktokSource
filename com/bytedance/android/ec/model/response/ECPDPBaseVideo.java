package com.bytedance.android.ec.model.response;

import X.C330290CqO;
import com.bytedance.android.ec.model.video.ECBaseVideo;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes53.dex */
public final class ECPDPBaseVideo extends ECBaseVideo {
    public static final C330290CqO Companion = new Object() { // from class: X.0CqO
    };
    public static final long serialVersionUID = -12;

    @SerializedName("auto_play")
    public boolean autoPlay;

    @SerializedName("extra_info")
    public VideoExtraInfo extraInfo;

    @SerializedName("start_time")
    public long initialStartTimeMs;

    @SerializedName("is_mute")
    public boolean isMute = true;

    @SerializedName("item_id")
    public String itemId;

    public final boolean getAutoPlay() {
        return this.autoPlay;
    }

    public final VideoExtraInfo getExtraInfo() {
        return this.extraInfo;
    }

    public final long getInitialStartTimeMs() {
        return this.initialStartTimeMs;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final boolean isMute() {
        return this.isMute;
    }

    public final void setAutoPlay(boolean z) {
        this.autoPlay = z;
    }

    public final void setExtraInfo(VideoExtraInfo videoExtraInfo) {
        this.extraInfo = videoExtraInfo;
    }

    public final void setInitialStartTimeMs(long j) {
        this.initialStartTimeMs = j;
    }

    public final void setItemId(String str) {
        this.itemId = str;
    }

    public final void setMute(boolean z) {
        this.isMute = z;
    }
}
