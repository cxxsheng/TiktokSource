package com.bytedance.android.livesdk.chatroom.ssposter.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes27.dex */
public final class TicketGenerateResponse {

    @SerializedName("music_id_list")
    public List<Long> musicIdList;

    @SerializedName("music_id_list_str")
    public List<String> musicIdStrList;

    @SerializedName("seq_str")
    public List<String> seqStr;

    @SerializedName("seq")
    public List<Long> ticketIdList;

    @SerializedName("ticket")
    public TicketInfo ticketInfo;

    public final List<Long> getMusicIdList() {
        return this.musicIdList;
    }

    public final List<String> getMusicIdStrList() {
        return this.musicIdStrList;
    }

    public final List<String> getSeqStr() {
        return this.seqStr;
    }

    public final List<Long> getTicketIdList() {
        return this.ticketIdList;
    }

    public final TicketInfo getTicketInfo() {
        return this.ticketInfo;
    }

    public final void setMusicIdList(List<Long> list) {
        this.musicIdList = list;
    }

    public final void setMusicIdStrList(List<String> list) {
        this.musicIdStrList = list;
    }

    public final void setSeqStr(List<String> list) {
        this.seqStr = list;
    }

    public final void setTicketIdList(List<Long> list) {
        this.ticketIdList = list;
    }

    public final void setTicketInfo(TicketInfo ticketInfo) {
        this.ticketInfo = ticketInfo;
    }
}
