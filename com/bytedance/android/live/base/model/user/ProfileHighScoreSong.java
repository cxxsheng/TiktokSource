package com.bytedance.android.live.base.model.user;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public class ProfileHighScoreSong {

    @SerializedName("count_str")
    public String countStr;

    @SerializedName("count_substr")
    public String countSubStr;

    @SerializedName("song_list_schema")
    public String songListSchema;

    public String getCountStr() {
        return this.countStr;
    }

    public String getCountSubStr() {
        return this.countSubStr;
    }

    public String getSongListSchema() {
        return this.songListSchema;
    }
}
