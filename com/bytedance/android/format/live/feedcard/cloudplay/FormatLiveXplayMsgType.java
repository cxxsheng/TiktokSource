package com.bytedance.android.format.live.feedcard.cloudplay;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class FormatLiveXplayMsgType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FormatLiveXplayMsgType[] $VALUES;
    public static final FormatLiveXplayMsgType CloudGameMsgType_GameReady;
    public static final FormatLiveXplayMsgType CloudGameMsgType_Invalid;
    public static final FormatLiveXplayMsgType CloudGameMsgType_PingReq;
    public static final FormatLiveXplayMsgType CloudGameMsgType_PingResp;
    public static final FormatLiveXplayMsgType CloudGameMsgType_PlayerJoin;
    public static final FormatLiveXplayMsgType CloudGameMsgType_PrepareRoomInfo;
    public static final FormatLiveXplayMsgType CloudGameMsgType_PrepareRoomInfo_ACK;
    public static final FormatLiveXplayMsgType CloudGameMsgType_UEEngineError;
    public final int type;

    public static EnumEntries<FormatLiveXplayMsgType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static FormatLiveXplayMsgType[] values() {
        return (FormatLiveXplayMsgType[]) $VALUES.clone();
    }

    static {
        FormatLiveXplayMsgType formatLiveXplayMsgType = new FormatLiveXplayMsgType("CloudGameMsgType_Invalid", 0, 0);
        CloudGameMsgType_Invalid = formatLiveXplayMsgType;
        FormatLiveXplayMsgType formatLiveXplayMsgType2 = new FormatLiveXplayMsgType("CloudGameMsgType_PingReq", 1, 1);
        CloudGameMsgType_PingReq = formatLiveXplayMsgType2;
        FormatLiveXplayMsgType formatLiveXplayMsgType3 = new FormatLiveXplayMsgType("CloudGameMsgType_PingResp", 2, 2);
        CloudGameMsgType_PingResp = formatLiveXplayMsgType3;
        FormatLiveXplayMsgType formatLiveXplayMsgType4 = new FormatLiveXplayMsgType("CloudGameMsgType_PrepareRoomInfo", 3, 3);
        CloudGameMsgType_PrepareRoomInfo = formatLiveXplayMsgType4;
        FormatLiveXplayMsgType formatLiveXplayMsgType5 = new FormatLiveXplayMsgType("CloudGameMsgType_PrepareRoomInfo_ACK", 4, 4);
        CloudGameMsgType_PrepareRoomInfo_ACK = formatLiveXplayMsgType5;
        FormatLiveXplayMsgType formatLiveXplayMsgType6 = new FormatLiveXplayMsgType("CloudGameMsgType_UEEngineError", 5, 98);
        CloudGameMsgType_UEEngineError = formatLiveXplayMsgType6;
        FormatLiveXplayMsgType formatLiveXplayMsgType7 = new FormatLiveXplayMsgType("CloudGameMsgType_PlayerJoin", 6, 99);
        CloudGameMsgType_PlayerJoin = formatLiveXplayMsgType7;
        FormatLiveXplayMsgType formatLiveXplayMsgType8 = new FormatLiveXplayMsgType("CloudGameMsgType_GameReady", 7, 100);
        CloudGameMsgType_GameReady = formatLiveXplayMsgType8;
        FormatLiveXplayMsgType[] formatLiveXplayMsgTypeArr = {formatLiveXplayMsgType, formatLiveXplayMsgType2, formatLiveXplayMsgType3, formatLiveXplayMsgType4, formatLiveXplayMsgType5, formatLiveXplayMsgType6, formatLiveXplayMsgType7, formatLiveXplayMsgType8};
        $VALUES = formatLiveXplayMsgTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(formatLiveXplayMsgTypeArr);
    }

    public static FormatLiveXplayMsgType valueOf(String str) {
        return (FormatLiveXplayMsgType) Enum.valueOf(FormatLiveXplayMsgType.class, str);
    }

    public FormatLiveXplayMsgType(String str, int i, int i2) {
        this.type = i2;
    }
}
