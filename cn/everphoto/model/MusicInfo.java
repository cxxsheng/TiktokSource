package cn.everphoto.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes11.dex */
public final class MusicInfo implements Serializable {

    @SerializedName("music_id")
    public final String musicId;

    @SerializedName("music_url")
    public final String musicUrl;

    public final String getMusicId() {
        return this.musicId;
    }

    public final String getMusicUrl() {
        return this.musicUrl;
    }

    public MusicInfo() {
        this(null, null);
    }

    public MusicInfo(String str, String str2) {
        this.musicId = str;
        this.musicUrl = str2;
    }
}
