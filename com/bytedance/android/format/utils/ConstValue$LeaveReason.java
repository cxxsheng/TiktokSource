package com.bytedance.android.format.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes46.dex */
public final class ConstValue$LeaveReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ConstValue$LeaveReason[] $VALUES;
    public static final ConstValue$LeaveReason ACCEPT_CALL;
    public static final ConstValue$LeaveReason BACKGROUND_TIME_OUT;
    public static final ConstValue$LeaveReason CLOSE_BY_SERVER;
    public static final ConstValue$LeaveReason CLOSE_BY_TIME_OUT;
    public static final ConstValue$LeaveReason CLOSE_BY_USER_CLICK;
    public static final ConstValue$LeaveReason CLOSE_BY_USER_SWIPE;
    public static final ConstValue$LeaveReason ENTER_EMPTY_RESPONSE;
    public static final ConstValue$LeaveReason ENTER_ERROR;
    public static final ConstValue$LeaveReason GET_PLAY_INFO_ERROR;
    public static final ConstValue$LeaveReason GET_ROOM_DATA_ERROR;
    public static final ConstValue$LeaveReason RTC_SERVER_LEAVE;
    public static final ConstValue$LeaveReason XPLAY_ERROR;

    public static EnumEntries<ConstValue$LeaveReason> getEntries() {
        return $ENTRIES;
    }

    public static ConstValue$LeaveReason[] values() {
        return (ConstValue$LeaveReason[]) $VALUES.clone();
    }

    static {
        ConstValue$LeaveReason constValue$LeaveReason = new ConstValue$LeaveReason("CLOSE_BY_USER_CLICK", 0);
        CLOSE_BY_USER_CLICK = constValue$LeaveReason;
        ConstValue$LeaveReason constValue$LeaveReason2 = new ConstValue$LeaveReason("CLOSE_BY_USER_SWIPE", 1);
        CLOSE_BY_USER_SWIPE = constValue$LeaveReason2;
        ConstValue$LeaveReason constValue$LeaveReason3 = new ConstValue$LeaveReason("CLOSE_BY_TIME_OUT", 2);
        CLOSE_BY_TIME_OUT = constValue$LeaveReason3;
        ConstValue$LeaveReason constValue$LeaveReason4 = new ConstValue$LeaveReason("ACCEPT_CALL", 3);
        ACCEPT_CALL = constValue$LeaveReason4;
        ConstValue$LeaveReason constValue$LeaveReason5 = new ConstValue$LeaveReason("ENTER_ERROR", 4);
        ENTER_ERROR = constValue$LeaveReason5;
        ConstValue$LeaveReason constValue$LeaveReason6 = new ConstValue$LeaveReason("GET_PLAY_INFO_ERROR", 5);
        GET_PLAY_INFO_ERROR = constValue$LeaveReason6;
        ConstValue$LeaveReason constValue$LeaveReason7 = new ConstValue$LeaveReason("GET_ROOM_DATA_ERROR", 6);
        GET_ROOM_DATA_ERROR = constValue$LeaveReason7;
        ConstValue$LeaveReason constValue$LeaveReason8 = new ConstValue$LeaveReason("ENTER_EMPTY_RESPONSE", 7);
        ENTER_EMPTY_RESPONSE = constValue$LeaveReason8;
        ConstValue$LeaveReason constValue$LeaveReason9 = new ConstValue$LeaveReason("CLOSE_BY_SERVER", 8);
        CLOSE_BY_SERVER = constValue$LeaveReason9;
        ConstValue$LeaveReason constValue$LeaveReason10 = new ConstValue$LeaveReason("XPLAY_ERROR", 9);
        XPLAY_ERROR = constValue$LeaveReason10;
        ConstValue$LeaveReason constValue$LeaveReason11 = new ConstValue$LeaveReason("BACKGROUND_TIME_OUT", 10);
        BACKGROUND_TIME_OUT = constValue$LeaveReason11;
        ConstValue$LeaveReason constValue$LeaveReason12 = new ConstValue$LeaveReason("RTC_SERVER_LEAVE", 11);
        RTC_SERVER_LEAVE = constValue$LeaveReason12;
        ConstValue$LeaveReason[] constValue$LeaveReasonArr = {constValue$LeaveReason, constValue$LeaveReason2, constValue$LeaveReason3, constValue$LeaveReason4, constValue$LeaveReason5, constValue$LeaveReason6, constValue$LeaveReason7, constValue$LeaveReason8, constValue$LeaveReason9, constValue$LeaveReason10, constValue$LeaveReason11, constValue$LeaveReason12};
        $VALUES = constValue$LeaveReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(constValue$LeaveReasonArr);
    }

    public static ConstValue$LeaveReason valueOf(String str) {
        return (ConstValue$LeaveReason) Enum.valueOf(ConstValue$LeaveReason.class, str);
    }

    public ConstValue$LeaveReason(String str, int i) {
    }
}
