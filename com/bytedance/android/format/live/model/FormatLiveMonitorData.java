package com.bytedance.android.format.live.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes46.dex */
public final class FormatLiveMonitorData {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FormatLiveMonitorData[] $VALUES;
    public static final FormatLiveMonitorData API_REQUEST;
    public static final FormatLiveMonitorData API_REQUEST_FAIL;
    public static final FormatLiveMonitorData API_REQUEST_SUCCESS;
    public static final FormatLiveMonitorData FEED_ENTER_CLICK;
    public static final FormatLiveMonitorData FEED_FIRST_FRAME;
    public static final FormatLiveMonitorData FEED_SHOW;
    public static final FormatLiveMonitorData ROOM_ENTER;
    public static final FormatLiveMonitorData ROOM_ENTER_ERROR;
    public static final FormatLiveMonitorData ROOM_LEAVE;
    public static final FormatLiveMonitorData RTC_ERROR;
    public static final FormatLiveMonitorData RTC_LOCAL_JOIN_SUCCESS;
    public static final FormatLiveMonitorData RTC_REMOTE_FIRST_FRAME_RENDER;
    public static final FormatLiveMonitorData RTC_REMOTE_JOIN_SUCCESS;
    public static final FormatLiveMonitorData RTC_START;
    public static final FormatLiveMonitorData SEND_MESSAGE;
    public String description;
    public String eventName;

    public static EnumEntries<FormatLiveMonitorData> getEntries() {
        return $ENTRIES;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public static FormatLiveMonitorData[] values() {
        return (FormatLiveMonitorData[]) $VALUES.clone();
    }

    static {
        FormatLiveMonitorData formatLiveMonitorData = new FormatLiveMonitorData("FEED_SHOW", 0, "avatar_live_preview_show", "feed流卡片曝光");
        FEED_SHOW = formatLiveMonitorData;
        FormatLiveMonitorData formatLiveMonitorData2 = new FormatLiveMonitorData("FEED_FIRST_FRAME", 1, "format_live_tech_feed_video_show", "feed流首帧渲染");
        FEED_FIRST_FRAME = formatLiveMonitorData2;
        FormatLiveMonitorData formatLiveMonitorData3 = new FormatLiveMonitorData("FEED_ENTER_CLICK", 2, "format_live_tech_enter_room", "feed流卡片点击");
        FEED_ENTER_CLICK = formatLiveMonitorData3;
        FormatLiveMonitorData formatLiveMonitorData4 = new FormatLiveMonitorData("ROOM_ENTER", 3, "format_live_tech_enter_room_success", "进房完成");
        ROOM_ENTER = formatLiveMonitorData4;
        FormatLiveMonitorData formatLiveMonitorData5 = new FormatLiveMonitorData("ROOM_ENTER_ERROR", 4, "format_live_tech_enter_room_fail", "进房失败");
        ROOM_ENTER_ERROR = formatLiveMonitorData5;
        FormatLiveMonitorData formatLiveMonitorData6 = new FormatLiveMonitorData("ROOM_LEAVE", 5, "format_live_tech_room_leave", "触发退房");
        ROOM_LEAVE = formatLiveMonitorData6;
        FormatLiveMonitorData formatLiveMonitorData7 = new FormatLiveMonitorData("SEND_MESSAGE", 6, "format_live_tech_send_message", "发送消息");
        SEND_MESSAGE = formatLiveMonitorData7;
        FormatLiveMonitorData formatLiveMonitorData8 = new FormatLiveMonitorData("RTC_START", 7, "format_live_tech_rtc_start", "触发rtc建联");
        RTC_START = formatLiveMonitorData8;
        FormatLiveMonitorData formatLiveMonitorData9 = new FormatLiveMonitorData("RTC_LOCAL_JOIN_SUCCESS", 8, "format_live_tech_rtc_local_join_success", "RTC 本地用户进房成功");
        RTC_LOCAL_JOIN_SUCCESS = formatLiveMonitorData9;
        FormatLiveMonitorData formatLiveMonitorData10 = new FormatLiveMonitorData("RTC_REMOTE_JOIN_SUCCESS", 9, "format_live_tech_rtc_remote_join", "RTC 远端用户进房成功");
        RTC_REMOTE_JOIN_SUCCESS = formatLiveMonitorData10;
        FormatLiveMonitorData formatLiveMonitorData11 = new FormatLiveMonitorData("RTC_ERROR", 10, "format_live_tech_rtc_error", "RTC 错误");
        RTC_ERROR = formatLiveMonitorData11;
        FormatLiveMonitorData formatLiveMonitorData12 = new FormatLiveMonitorData("RTC_REMOTE_FIRST_FRAME_RENDER", 11, "format_live_tech_rtc_remote_first_frame_render", "RTC 远端首帧渲染");
        RTC_REMOTE_FIRST_FRAME_RENDER = formatLiveMonitorData12;
        FormatLiveMonitorData formatLiveMonitorData13 = new FormatLiveMonitorData("API_REQUEST", 12, "format_live_tech_request_common", "API 请求触发");
        API_REQUEST = formatLiveMonitorData13;
        FormatLiveMonitorData formatLiveMonitorData14 = new FormatLiveMonitorData("API_REQUEST_SUCCESS", 13, "format_live_tech_request_common_success", "API 请求成功");
        API_REQUEST_SUCCESS = formatLiveMonitorData14;
        FormatLiveMonitorData formatLiveMonitorData15 = new FormatLiveMonitorData("API_REQUEST_FAIL", 14, "format_live_tech_request_common_fail", "API 请求错误");
        API_REQUEST_FAIL = formatLiveMonitorData15;
        FormatLiveMonitorData[] formatLiveMonitorDataArr = {formatLiveMonitorData, formatLiveMonitorData2, formatLiveMonitorData3, formatLiveMonitorData4, formatLiveMonitorData5, formatLiveMonitorData6, formatLiveMonitorData7, formatLiveMonitorData8, formatLiveMonitorData9, formatLiveMonitorData10, formatLiveMonitorData11, formatLiveMonitorData12, formatLiveMonitorData13, formatLiveMonitorData14, formatLiveMonitorData15};
        $VALUES = formatLiveMonitorDataArr;
        $ENTRIES = EnumEntriesKt.enumEntries(formatLiveMonitorDataArr);
    }

    public final void setDescription(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.description = str;
    }

    public final void setEventName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.eventName = str;
    }

    public static FormatLiveMonitorData valueOf(String str) {
        return (FormatLiveMonitorData) Enum.valueOf(FormatLiveMonitorData.class, str);
    }

    public FormatLiveMonitorData(String str, int i, String str2, String str3) {
        this.eventName = str2;
        this.description = str3;
    }
}
