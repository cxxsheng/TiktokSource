package com.bytedance.android.live.livelink.api.guestlink.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class ChannelFinishReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChannelFinishReason[] $VALUES;
    public static final ChannelFinishReason ADMIN;
    public static final ChannelFinishReason ANCHOR;
    public static final ChannelFinishReason CLIENT_CHECK;
    public static final ChannelFinishReason CLIENT_TIME_OUT;
    public static final ChannelFinishReason LINKER;
    public static final ChannelFinishReason REMOTE_USER_LEAVE;
    public static final ChannelFinishReason SELF_RTC_EXCEPTION;
    public static final ChannelFinishReason SERVER_CHECK_RTC;
    public static final ChannelFinishReason SERVER_TIME_OUT;
    public final String requestSource;

    public static EnumEntries<ChannelFinishReason> getEntries() {
        return $ENTRIES;
    }

    public final String getRequestSource() {
        return this.requestSource;
    }

    public static ChannelFinishReason[] values() {
        return (ChannelFinishReason[]) $VALUES.clone();
    }

    static {
        ChannelFinishReason channelFinishReason = new ChannelFinishReason("ANCHOR", 0, "anchor");
        ANCHOR = channelFinishReason;
        ChannelFinishReason channelFinishReason2 = new ChannelFinishReason("LINKER", 1, "linker");
        LINKER = channelFinishReason2;
        ChannelFinishReason channelFinishReason3 = new ChannelFinishReason("ADMIN", 2, "administer");
        ADMIN = channelFinishReason3;
        ChannelFinishReason channelFinishReason4 = new ChannelFinishReason("CLIENT_TIME_OUT", 3, "client_time_out");
        CLIENT_TIME_OUT = channelFinishReason4;
        ChannelFinishReason channelFinishReason5 = new ChannelFinishReason("SERVER_TIME_OUT", 4, "server_time_out");
        SERVER_TIME_OUT = channelFinishReason5;
        ChannelFinishReason channelFinishReason6 = new ChannelFinishReason("SERVER_CHECK_RTC", 5, "server_check_rtc");
        SERVER_CHECK_RTC = channelFinishReason6;
        ChannelFinishReason channelFinishReason7 = new ChannelFinishReason("SELF_RTC_EXCEPTION", 6, "self_rtc_exception");
        SELF_RTC_EXCEPTION = channelFinishReason7;
        ChannelFinishReason channelFinishReason8 = new ChannelFinishReason("REMOTE_USER_LEAVE", 7, "remote_user_leave");
        REMOTE_USER_LEAVE = channelFinishReason8;
        ChannelFinishReason channelFinishReason9 = new ChannelFinishReason("CLIENT_CHECK", 8, "client_check");
        CLIENT_CHECK = channelFinishReason9;
        ChannelFinishReason[] channelFinishReasonArr = {channelFinishReason, channelFinishReason2, channelFinishReason3, channelFinishReason4, channelFinishReason5, channelFinishReason6, channelFinishReason7, channelFinishReason8, channelFinishReason9};
        $VALUES = channelFinishReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(channelFinishReasonArr);
    }

    public static ChannelFinishReason valueOf(String str) {
        return (ChannelFinishReason) Enum.valueOf(ChannelFinishReason.class, str);
    }

    public ChannelFinishReason(String str, int i, String str2) {
        this.requestSource = str2;
    }
}
