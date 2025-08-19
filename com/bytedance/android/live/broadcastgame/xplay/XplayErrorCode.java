package com.bytedance.android.live.broadcastgame.xplay;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class XplayErrorCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XplayErrorCode[] $VALUES;
    public static final XplayErrorCode ALREADY_CREATED;
    public static final XplayErrorCode GAME_LOADED_FAILED;
    public static final XplayErrorCode RECEIVE_FIRST_FRAME_TIMEOUT;
    public static final XplayErrorCode REQUEST_APP_START_FAILED;
    public static final XplayErrorCode REQUEST_APP_TOKEN_FAILED;
    public static final XplayErrorCode SERVER_MERGE_CAST_FAILED;
    public static final XplayErrorCode STATE_NOT_LOADED;
    public static final XplayErrorCode STATE_NOT_STOPPED;
    public static final XplayErrorCode UNKNOWN;
    public static final XplayErrorCode XPLAY_INSTANCE_NULL;
    public static final XplayErrorCode XPLAY_INTERNAL_ERROR;
    public static final XplayErrorCode XPLAY_PLUGIN_FAILED;
    public final int code;
    public final String errorMsg;

    public static EnumEntries<XplayErrorCode> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public static XplayErrorCode[] values() {
        return (XplayErrorCode[]) $VALUES.clone();
    }

    static {
        XplayErrorCode xplayErrorCode = new XplayErrorCode("STATE_NOT_STOPPED", 0, 101, "state is not stopped");
        STATE_NOT_STOPPED = xplayErrorCode;
        XplayErrorCode xplayErrorCode2 = new XplayErrorCode("ALREADY_CREATED", 1, 102, "Xplay instance is already created");
        ALREADY_CREATED = xplayErrorCode2;
        XplayErrorCode xplayErrorCode3 = new XplayErrorCode("STATE_NOT_LOADED", 2, 103, "state is not loaded");
        STATE_NOT_LOADED = xplayErrorCode3;
        XplayErrorCode xplayErrorCode4 = new XplayErrorCode("XPLAY_INSTANCE_NULL", 3, 104, "Xplay instance is null");
        XPLAY_INSTANCE_NULL = xplayErrorCode4;
        XplayErrorCode xplayErrorCode5 = new XplayErrorCode("XPLAY_PLUGIN_FAILED", 4, 105, "xplay plugin failed");
        XPLAY_PLUGIN_FAILED = xplayErrorCode5;
        XplayErrorCode xplayErrorCode6 = new XplayErrorCode("REQUEST_APP_TOKEN_FAILED", 5, 301, "request token failure");
        REQUEST_APP_TOKEN_FAILED = xplayErrorCode6;
        XplayErrorCode xplayErrorCode7 = new XplayErrorCode("GAME_LOADED_FAILED", 6, 302, "game is not loaded");
        GAME_LOADED_FAILED = xplayErrorCode7;
        XplayErrorCode xplayErrorCode8 = new XplayErrorCode("REQUEST_APP_START_FAILED", 7, 303, "request app start failure");
        REQUEST_APP_START_FAILED = xplayErrorCode8;
        XplayErrorCode xplayErrorCode9 = new XplayErrorCode("RECEIVE_FIRST_FRAME_TIMEOUT", 8, 304, "receive first frame timeout");
        RECEIVE_FIRST_FRAME_TIMEOUT = xplayErrorCode9;
        XplayErrorCode xplayErrorCode10 = new XplayErrorCode("SERVER_MERGE_CAST_FAILED", 9, 401, "rtc info is empty");
        SERVER_MERGE_CAST_FAILED = xplayErrorCode10;
        XplayErrorCode xplayErrorCode11 = new XplayErrorCode("XPLAY_INTERNAL_ERROR", 10, -1, "xplay internal error");
        XPLAY_INTERNAL_ERROR = xplayErrorCode11;
        XplayErrorCode xplayErrorCode12 = new XplayErrorCode("UNKNOWN", 11, 0, "unknown");
        UNKNOWN = xplayErrorCode12;
        XplayErrorCode[] xplayErrorCodeArr = {xplayErrorCode, xplayErrorCode2, xplayErrorCode3, xplayErrorCode4, xplayErrorCode5, xplayErrorCode6, xplayErrorCode7, xplayErrorCode8, xplayErrorCode9, xplayErrorCode10, xplayErrorCode11, xplayErrorCode12};
        $VALUES = xplayErrorCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xplayErrorCodeArr);
    }

    public static XplayErrorCode valueOf(String str) {
        return (XplayErrorCode) Enum.valueOf(XplayErrorCode.class, str);
    }

    public XplayErrorCode(String str, int i, int i2, String str2) {
        this.code = i2;
        this.errorMsg = str2;
    }
}
