package com.bytedance.android.livesdk.config.message;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes44.dex */
public final class LiveImMessageStrategyWsFirstConfig {

    @SerializedName("room_enable")
    public boolean LIZ;

    @SerializedName("episode_enable")
    public boolean LIZJ;

    @SerializedName("channel_enable")
    public boolean LJ;

    @SerializedName("room_default_ws_url")
    public String LIZIZ = "";

    @SerializedName("episode_default_ws_url")
    public String LIZLLL = "";

    @SerializedName("channel_default_ws_url")
    public String LJFF = "";

    @SerializedName("preview_enable")
    public boolean LJI = true;

    @SerializedName("preview_default_ws_url")
    public String LJII = "";

    @SerializedName("venue_enable")
    public boolean LJIIIIZZ = true;

    @SerializedName("venue_default_ws_url")
    public String LJIIIZ = "";

    public final boolean getChannel() {
        return this.LJ;
    }

    public final String getChannelDefaultWsUrl() {
        return this.LJFF;
    }

    public final boolean getEpisode() {
        return this.LIZJ;
    }

    public final String getEpisodeDefaultWsUrl() {
        return this.LIZLLL;
    }

    public final boolean getPreview() {
        return this.LJI;
    }

    public final String getPreviewDefaultWsUrl() {
        return this.LJII;
    }

    public final boolean getRoom() {
        return this.LIZ;
    }

    public final String getRoomDefaultWsUrl() {
        return this.LIZIZ;
    }

    public final boolean getVenue() {
        return this.LJIIIIZZ;
    }
}
