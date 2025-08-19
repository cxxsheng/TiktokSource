package com.bytedance.android.livesdk.config.feed;

import O.O;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class LiveFeedUrlLiveChannelClickConfig {

    @SerializedName("live_channel")
    public String liveChannel;

    @SerializedName("live_channel_book")
    public String liveChannelBook;

    @SerializedName("live_channel_chat")
    public String liveChannelChat;

    @SerializedName("live_channel_city")
    public String liveChannelCity;

    @SerializedName("live_channel_fm")
    public String liveChannelFm;

    @SerializedName("live_channel_follow")
    public String liveChannelFollow;

    @SerializedName("live_channel_game")
    public String liveChannelGame;

    @SerializedName("live_channel_music")
    public String liveChannelMusic;

    @SerializedName("live_channel_science")
    public String liveChannelScience;

    @SerializedName("live_channel_shopping")
    public String liveChannelShopping;

    @SerializedName("live_channel_voice")
    public String liveChannelVoice;

    public final LiveFeedUrlLiveChannelClickConfig copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        return new LiveFeedUrlLiveChannelClickConfig(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveFeedUrlLiveChannelClickConfig)) {
            return false;
        }
        LiveFeedUrlLiveChannelClickConfig liveFeedUrlLiveChannelClickConfig = (LiveFeedUrlLiveChannelClickConfig) obj;
        return Intrinsics.areEqual(this.liveChannel, liveFeedUrlLiveChannelClickConfig.liveChannel) && Intrinsics.areEqual(this.liveChannelVoice, liveFeedUrlLiveChannelClickConfig.liveChannelVoice) && Intrinsics.areEqual(this.liveChannelFm, liveFeedUrlLiveChannelClickConfig.liveChannelFm) && Intrinsics.areEqual(this.liveChannelCity, liveFeedUrlLiveChannelClickConfig.liveChannelCity) && Intrinsics.areEqual(this.liveChannelFollow, liveFeedUrlLiveChannelClickConfig.liveChannelFollow) && Intrinsics.areEqual(this.liveChannelChat, liveFeedUrlLiveChannelClickConfig.liveChannelChat) && Intrinsics.areEqual(this.liveChannelGame, liveFeedUrlLiveChannelClickConfig.liveChannelGame) && Intrinsics.areEqual(this.liveChannelShopping, liveFeedUrlLiveChannelClickConfig.liveChannelShopping) && Intrinsics.areEqual(this.liveChannelMusic, liveFeedUrlLiveChannelClickConfig.liveChannelMusic) && Intrinsics.areEqual(this.liveChannelScience, liveFeedUrlLiveChannelClickConfig.liveChannelScience) && Intrinsics.areEqual(this.liveChannelBook, liveFeedUrlLiveChannelClickConfig.liveChannelBook);
    }

    public int hashCode() {
        String str = this.liveChannel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.liveChannelVoice;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.liveChannelFm;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.liveChannelCity;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.liveChannelFollow;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.liveChannelChat;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.liveChannelGame;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.liveChannelShopping;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.liveChannelMusic;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.liveChannelScience;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.liveChannelBook;
        return iHashCode10 + (str11 != null ? str11.hashCode() : 0);
    }

    public String toString() {
        return O.C("LiveFeedUrlLiveChannelClickConfig(liveChannel=", this.liveChannel, ", liveChannelVoice=", this.liveChannelVoice, ", liveChannelFm=", this.liveChannelFm, ", liveChannelCity=", this.liveChannelCity, ", liveChannelFollow=", this.liveChannelFollow, ", liveChannelChat=", this.liveChannelChat, ", liveChannelGame=", this.liveChannelGame, ", liveChannelShopping=", this.liveChannelShopping, ", liveChannelMusic=", this.liveChannelMusic, ", liveChannelScience=", this.liveChannelScience, ", liveChannelBook=", this.liveChannelBook, ')');
    }

    public final String getLiveChannel() {
        return this.liveChannel;
    }

    public final String getLiveChannelBook() {
        return this.liveChannelBook;
    }

    public final String getLiveChannelChat() {
        return this.liveChannelChat;
    }

    public final String getLiveChannelCity() {
        return this.liveChannelCity;
    }

    public final String getLiveChannelFm() {
        return this.liveChannelFm;
    }

    public final String getLiveChannelFollow() {
        return this.liveChannelFollow;
    }

    public final String getLiveChannelGame() {
        return this.liveChannelGame;
    }

    public final String getLiveChannelMusic() {
        return this.liveChannelMusic;
    }

    public final String getLiveChannelScience() {
        return this.liveChannelScience;
    }

    public final String getLiveChannelShopping() {
        return this.liveChannelShopping;
    }

    public final String getLiveChannelVoice() {
        return this.liveChannelVoice;
    }

    public LiveFeedUrlLiveChannelClickConfig() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setLiveChannel(String str) {
        this.liveChannel = str;
    }

    public final void setLiveChannelBook(String str) {
        this.liveChannelBook = str;
    }

    public final void setLiveChannelChat(String str) {
        this.liveChannelChat = str;
    }

    public final void setLiveChannelCity(String str) {
        this.liveChannelCity = str;
    }

    public final void setLiveChannelFm(String str) {
        this.liveChannelFm = str;
    }

    public final void setLiveChannelFollow(String str) {
        this.liveChannelFollow = str;
    }

    public final void setLiveChannelGame(String str) {
        this.liveChannelGame = str;
    }

    public final void setLiveChannelMusic(String str) {
        this.liveChannelMusic = str;
    }

    public final void setLiveChannelScience(String str) {
        this.liveChannelScience = str;
    }

    public final void setLiveChannelShopping(String str) {
        this.liveChannelShopping = str;
    }

    public final void setLiveChannelVoice(String str) {
        this.liveChannelVoice = str;
    }

    public LiveFeedUrlLiveChannelClickConfig(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.liveChannel = str;
        this.liveChannelVoice = str2;
        this.liveChannelFm = str3;
        this.liveChannelCity = str4;
        this.liveChannelFollow = str5;
        this.liveChannelChat = str6;
        this.liveChannelGame = str7;
        this.liveChannelShopping = str8;
        this.liveChannelMusic = str9;
        this.liveChannelScience = str10;
        this.liveChannelBook = str11;
    }
}
