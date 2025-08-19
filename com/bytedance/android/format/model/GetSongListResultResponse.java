package com.bytedance.android.format.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes46.dex */
public final class GetSongListResultResponse implements Serializable {

    @SerializedName("song_list")
    public final List<SingleSong> songList;

    public final List<SingleSong> getSongList() {
        return this.songList;
    }
}
