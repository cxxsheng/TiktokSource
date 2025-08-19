package com.bytedance.android.format.live.message;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes46.dex */
public final class LiveMsgType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveMsgType[] $VALUES;
    public static final LiveMsgType LiveMsgType_ChatReq;
    public static final LiveMsgType LiveMsgType_ChatResp;
    public static final LiveMsgType LiveMsgType_ClientInterrupt;
    public static final LiveMsgType LiveMsgType_CustomConfigChangeReq;
    public static final LiveMsgType LiveMsgType_Invalid;
    public static final LiveMsgType LiveMsgType_LeaveRoom;
    public static final LiveMsgType LiveMsgType_LiveMsgType_ClickEnterRoom;
    public static final LiveMsgType LiveMsgType_LiveMsgType_OnlineUserStatus;
    public static final LiveMsgType LiveMsgType_LiveMsgType_SliceSchedule;
    public static final LiveMsgType LiveMsgType_OfflineVideoPlayEnd;
    public static final LiveMsgType LiveMsgType_OfflineVideoPlayProgress;
    public static final LiveMsgType LiveMsgType_PingReq;
    public static final LiveMsgType LiveMsgType_PingResp;
    public static final LiveMsgType LiveMsgType_PrepareLiveTextReq;
    public static final LiveMsgType LiveMsgType_PrepareLiveTextResp;
    public static final LiveMsgType LiveMsgType_ReportLiveVideoProgressReq;
    public static final LiveMsgType LiveMsgType_ReportLiveVideoProgressResp;
    public static final LiveMsgType LiveMsgType_StartLiveTextReq;
    public static final LiveMsgType LiveMsgType_StartLiveTextResp;
    public static final LiveMsgType LiveMsgType_SwitchChapterBg;
    public static final LiveMsgType LiveMsgType_TalkStart;
    public final int type;

    public static EnumEntries<LiveMsgType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static LiveMsgType[] values() {
        return (LiveMsgType[]) $VALUES.clone();
    }

    static {
        LiveMsgType liveMsgType = new LiveMsgType("LiveMsgType_Invalid", 0, 0);
        LiveMsgType_Invalid = liveMsgType;
        LiveMsgType liveMsgType2 = new LiveMsgType("LiveMsgType_PingReq", 1, 1);
        LiveMsgType_PingReq = liveMsgType2;
        LiveMsgType liveMsgType3 = new LiveMsgType("LiveMsgType_PingResp", 2, 2);
        LiveMsgType_PingResp = liveMsgType3;
        LiveMsgType liveMsgType4 = new LiveMsgType("LiveMsgType_ChatReq", 3, 3);
        LiveMsgType_ChatReq = liveMsgType4;
        LiveMsgType liveMsgType5 = new LiveMsgType("LiveMsgType_ChatResp", 4, 4);
        LiveMsgType_ChatResp = liveMsgType5;
        LiveMsgType liveMsgType6 = new LiveMsgType("LiveMsgType_ReportLiveVideoProgressReq", 5, 5);
        LiveMsgType_ReportLiveVideoProgressReq = liveMsgType6;
        LiveMsgType liveMsgType7 = new LiveMsgType("LiveMsgType_ReportLiveVideoProgressResp", 6, 6);
        LiveMsgType_ReportLiveVideoProgressResp = liveMsgType7;
        LiveMsgType liveMsgType8 = new LiveMsgType("LiveMsgType_PrepareLiveTextReq", 7, 9);
        LiveMsgType_PrepareLiveTextReq = liveMsgType8;
        LiveMsgType liveMsgType9 = new LiveMsgType("LiveMsgType_PrepareLiveTextResp", 8, 10);
        LiveMsgType_PrepareLiveTextResp = liveMsgType9;
        LiveMsgType liveMsgType10 = new LiveMsgType("LiveMsgType_StartLiveTextReq", 9, 11);
        LiveMsgType_StartLiveTextReq = liveMsgType10;
        LiveMsgType liveMsgType11 = new LiveMsgType("LiveMsgType_StartLiveTextResp", 10, 12);
        LiveMsgType_StartLiveTextResp = liveMsgType11;
        LiveMsgType liveMsgType12 = new LiveMsgType("LiveMsgType_LeaveRoom", 11, 14);
        LiveMsgType_LeaveRoom = liveMsgType12;
        LiveMsgType liveMsgType13 = new LiveMsgType("LiveMsgType_OfflineVideoPlayProgress", 12, 17);
        LiveMsgType_OfflineVideoPlayProgress = liveMsgType13;
        LiveMsgType liveMsgType14 = new LiveMsgType("LiveMsgType_OfflineVideoPlayEnd", 13, 19);
        LiveMsgType_OfflineVideoPlayEnd = liveMsgType14;
        LiveMsgType liveMsgType15 = new LiveMsgType("LiveMsgType_LiveMsgType_ClickEnterRoom", 14, 21);
        LiveMsgType_LiveMsgType_ClickEnterRoom = liveMsgType15;
        LiveMsgType liveMsgType16 = new LiveMsgType("LiveMsgType_LiveMsgType_OnlineUserStatus", 15, 22);
        LiveMsgType_LiveMsgType_OnlineUserStatus = liveMsgType16;
        LiveMsgType liveMsgType17 = new LiveMsgType("LiveMsgType_LiveMsgType_SliceSchedule", 16, 23);
        LiveMsgType_LiveMsgType_SliceSchedule = liveMsgType17;
        LiveMsgType liveMsgType18 = new LiveMsgType("LiveMsgType_ClientInterrupt", 17, 24);
        LiveMsgType_ClientInterrupt = liveMsgType18;
        LiveMsgType liveMsgType19 = new LiveMsgType("LiveMsgType_SwitchChapterBg", 18, 25);
        LiveMsgType_SwitchChapterBg = liveMsgType19;
        LiveMsgType liveMsgType20 = new LiveMsgType("LiveMsgType_CustomConfigChangeReq", 19, 26);
        LiveMsgType_CustomConfigChangeReq = liveMsgType20;
        LiveMsgType liveMsgType21 = new LiveMsgType("LiveMsgType_TalkStart", 20, 27);
        LiveMsgType_TalkStart = liveMsgType21;
        LiveMsgType[] liveMsgTypeArr = {liveMsgType, liveMsgType2, liveMsgType3, liveMsgType4, liveMsgType5, liveMsgType6, liveMsgType7, liveMsgType8, liveMsgType9, liveMsgType10, liveMsgType11, liveMsgType12, liveMsgType13, liveMsgType14, liveMsgType15, liveMsgType16, liveMsgType17, liveMsgType18, liveMsgType19, liveMsgType20, liveMsgType21};
        $VALUES = liveMsgTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveMsgTypeArr);
    }

    public static LiveMsgType valueOf(String str) {
        return (LiveMsgType) Enum.valueOf(LiveMsgType.class, str);
    }

    public LiveMsgType(String str, int i, int i2) {
        this.type = i2;
    }
}
