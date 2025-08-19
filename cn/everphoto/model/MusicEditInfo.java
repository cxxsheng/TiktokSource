package cn.everphoto.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes11.dex */
public final class MusicEditInfo implements Serializable {

    @SerializedName("duration")
    public final long duration;

    @SerializedName("music_info")
    public final MusicInfo musicInfo;

    @SerializedName("speed")
    public final double speed;

    @SerializedName("start_time")
    public final long startTime;

    public final long getDuration() {
        return this.duration;
    }

    public final MusicInfo getMusicInfo() {
        return this.musicInfo;
    }

    public final double getSpeed() {
        return this.speed;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public MusicEditInfo() {
        this(null, -1L, -1L, 0.0d);
    }

    public MusicEditInfo(MusicInfo musicInfo, long j, long j2, double d) {
        this.musicInfo = musicInfo;
        this.startTime = j;
        this.duration = j2;
        this.speed = d;
    }
}
