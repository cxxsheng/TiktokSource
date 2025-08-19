package com.bytedance.android.livesdk.ktvimpl.crossplatform.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvSeiModel {

    @SerializedName("anchor_id")
    public Long anchorId;

    @SerializedName("anchor_id_str")
    public final String anchorIdStr;

    @SerializedName("cmd")
    public final Integer cmd;

    @SerializedName("duration")
    public final Integer duration;

    @SerializedName("id")
    public Long id;

    @SerializedName("id_str")
    public final String idStr;

    @SerializedName("lyric_url")
    public final String lyricUrl;

    @SerializedName("lyricsInfo")
    public final List<SeiLyricsInfo> lyricsInfo;

    @SerializedName("lyrics_offset")
    public final Integer lyricsOffset;

    @SerializedName("lyrics_type")
    public final Integer lyricsType;

    @SerializedName("music_play_status")
    public final Integer musicPlayStatus;

    @SerializedName("order_info")
    public final OrderSongSeiModel orderInfo;

    @SerializedName("play_time")
    public final Integer playTime;

    @SerializedName("sender_user_id")
    public Long senderUserId;

    @SerializedName("sender_user_id_str")
    public final String senderUserIdStr;

    @SerializedName("state")
    public final Integer state;

    public final KtvSeiModel copy(Long l, String str, Integer num, Integer num2, List<SeiLyricsInfo> list, Integer num3, String str2, Long l2, Integer num4, Integer num5, Long l3, String str3, Integer num6, OrderSongSeiModel orderSongSeiModel, Integer num7, String str4) {
        return new KtvSeiModel(l, str, num, num2, list, num3, str2, l2, num4, num5, l3, str3, num6, orderSongSeiModel, num7, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KtvSeiModel)) {
            return false;
        }
        KtvSeiModel ktvSeiModel = (KtvSeiModel) obj;
        return Intrinsics.areEqual(this.anchorId, ktvSeiModel.anchorId) && Intrinsics.areEqual(this.anchorIdStr, ktvSeiModel.anchorIdStr) && Intrinsics.areEqual(this.cmd, ktvSeiModel.cmd) && Intrinsics.areEqual(this.lyricsType, ktvSeiModel.lyricsType) && Intrinsics.areEqual(this.lyricsInfo, ktvSeiModel.lyricsInfo) && Intrinsics.areEqual(this.playTime, ktvSeiModel.playTime) && Intrinsics.areEqual(this.idStr, ktvSeiModel.idStr) && Intrinsics.areEqual(this.id, ktvSeiModel.id) && Intrinsics.areEqual(this.duration, ktvSeiModel.duration) && Intrinsics.areEqual(this.lyricsOffset, ktvSeiModel.lyricsOffset) && Intrinsics.areEqual(this.senderUserId, ktvSeiModel.senderUserId) && Intrinsics.areEqual(this.senderUserIdStr, ktvSeiModel.senderUserIdStr) && Intrinsics.areEqual(this.state, ktvSeiModel.state) && Intrinsics.areEqual(this.orderInfo, ktvSeiModel.orderInfo) && Intrinsics.areEqual(this.musicPlayStatus, ktvSeiModel.musicPlayStatus) && Intrinsics.areEqual(this.lyricUrl, ktvSeiModel.lyricUrl);
    }

    public int hashCode() {
        Long l = this.anchorId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.anchorIdStr;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.cmd;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.lyricsType;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<SeiLyricsInfo> list = this.lyricsInfo;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num3 = this.playTime;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str2 = this.idStr;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l2 = this.id;
        int iHashCode8 = (iHashCode7 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num4 = this.duration;
        int iHashCode9 = (iHashCode8 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.lyricsOffset;
        int iHashCode10 = (iHashCode9 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Long l3 = this.senderUserId;
        int iHashCode11 = (iHashCode10 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str3 = this.senderUserIdStr;
        int iHashCode12 = (iHashCode11 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num6 = this.state;
        int iHashCode13 = (iHashCode12 + (num6 == null ? 0 : num6.hashCode())) * 31;
        OrderSongSeiModel orderSongSeiModel = this.orderInfo;
        int iHashCode14 = (iHashCode13 + (orderSongSeiModel == null ? 0 : orderSongSeiModel.hashCode())) * 31;
        Integer num7 = this.musicPlayStatus;
        int iHashCode15 = (iHashCode14 + (num7 == null ? 0 : num7.hashCode())) * 31;
        String str4 = this.lyricUrl;
        return iHashCode15 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "KtvSeiModel(anchorId=" + this.anchorId + ", anchorIdStr=" + this.anchorIdStr + ", cmd=" + this.cmd + ", lyricsType=" + this.lyricsType + ", lyricsInfo=" + this.lyricsInfo + ", playTime=" + this.playTime + ", idStr=" + this.idStr + ", id=" + this.id + ", duration=" + this.duration + ", lyricsOffset=" + this.lyricsOffset + ", senderUserId=" + this.senderUserId + ", senderUserIdStr=" + this.senderUserIdStr + ", state=" + this.state + ", orderInfo=" + this.orderInfo + ", musicPlayStatus=" + this.musicPlayStatus + ", lyricUrl=" + this.lyricUrl + ')';
    }

    public final Long getAnchorId() {
        return this.anchorId;
    }

    public final String getAnchorIdStr() {
        return this.anchorIdStr;
    }

    public final Integer getCmd() {
        return this.cmd;
    }

    public final Integer getDuration() {
        return this.duration;
    }

    public final Long getId() {
        return this.id;
    }

    public final String getIdStr() {
        return this.idStr;
    }

    public final String getLyricUrl() {
        return this.lyricUrl;
    }

    public final List<SeiLyricsInfo> getLyricsInfo() {
        return this.lyricsInfo;
    }

    public final Integer getLyricsOffset() {
        return this.lyricsOffset;
    }

    public final Integer getLyricsType() {
        return this.lyricsType;
    }

    public final Integer getMusicPlayStatus() {
        return this.musicPlayStatus;
    }

    public final OrderSongSeiModel getOrderInfo() {
        return this.orderInfo;
    }

    public final Integer getPlayTime() {
        return this.playTime;
    }

    public final Long getSenderUserId() {
        return this.senderUserId;
    }

    public final String getSenderUserIdStr() {
        return this.senderUserIdStr;
    }

    public final Integer getState() {
        return this.state;
    }

    public final void setAnchorId(Long l) {
        this.anchorId = l;
    }

    public final void setId(Long l) {
        this.id = l;
    }

    public final void setSenderUserId(Long l) {
        this.senderUserId = l;
    }

    public KtvSeiModel(Long l, String str, Integer num, Integer num2, List<SeiLyricsInfo> list, Integer num3, String str2, Long l2, Integer num4, Integer num5, Long l3, String str3, Integer num6, OrderSongSeiModel orderSongSeiModel, Integer num7, String str4) {
        this.anchorId = l;
        this.anchorIdStr = str;
        this.cmd = num;
        this.lyricsType = num2;
        this.lyricsInfo = list;
        this.playTime = num3;
        this.idStr = str2;
        this.id = l2;
        this.duration = num4;
        this.lyricsOffset = num5;
        this.senderUserId = l3;
        this.senderUserIdStr = str3;
        this.state = num6;
        this.orderInfo = orderSongSeiModel;
        this.musicPlayStatus = num7;
        this.lyricUrl = str4;
    }
}
