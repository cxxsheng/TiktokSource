package com.byted.cast.common.bean;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes43.dex */
public class StatusInfo {

    @SerializedName("duration")
    public long duration;
    public MediaInfo mediaInfo;

    @SerializedName("position")
    public long position;

    @SerializedName("speed")
    public float speed = 1.0f;
    public String status;

    public long getDuration() {
        return this.duration;
    }

    public MediaInfo getMediaInfo() {
        return this.mediaInfo;
    }

    public long getPosition() {
        return this.position;
    }

    public float getSpeed() {
        return this.speed;
    }

    public String getStatus() {
        return this.status;
    }

    public boolean isPlaying() {
        return TextUtils.equals(this.status, "PLAYING");
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StatusInfo{status=");
        sb.append(this.status);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", position=");
        sb.append(this.position);
        sb.append(", speed=");
        sb.append(this.speed);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setDuration(long j) {
        this.duration = j;
    }

    public void setMediaInfo(MediaInfo mediaInfo) {
        this.mediaInfo = mediaInfo;
    }

    public void setPosition(long j) {
        this.position = j;
    }

    public void setSpeed(float f) {
        this.speed = f;
    }

    public void setStatus(String str) {
        this.status = str;
    }
}
