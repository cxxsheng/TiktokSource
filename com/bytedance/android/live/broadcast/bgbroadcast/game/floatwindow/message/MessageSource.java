package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class MessageSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MessageSource[] $VALUES;
    public static final MessageSource COMMENT;
    public static final MessageSource GAME_INTRODUCE;
    public static final MessageSource GAME_PROMOTE;
    public static final MessageSource GIFT_INFO;
    public static final MessageSource GUIDE_GESTURE_FULL;
    public static final MessageSource GUIDE_GESTURE_SNAP;
    public static final MessageSource HEAD_SET;
    public static final MessageSource INSTALL_GAME_GUIDE;
    public static final MessageSource LIVE_ILLEGAL;
    public static final MessageSource LOW_VOLUME;
    public static final MessageSource MIC_ACCESSIBILITY;
    public static final MessageSource MIC_NO_VOICE;
    public static final MessageSource NET_WORK_ERROR;
    public static final MessageSource PAUSE_LIVE;
    public static final MessageSource PAUSE_LIVE_ERROR;
    public static final MessageSource PERFORMANCE_TEMP;
    public static final MessageSource RESTART_HOT;
    public static final MessageSource SCREEN_CAPTURE_PERMISSION_ERROR;
    public static final MessageSource TEAM_PLAY_NEW_APPLY;
    public static final MessageSource UNKNOWN;
    public static final MessageSource VERIFY_CODE;
    public static final MessageSource VOICE_LINK;
    public final int filter;
    public final int level;
    public final int priority;
    public final String type;

    public static EnumEntries<MessageSource> getEntries() {
        return $ENTRIES;
    }

    public static /* synthetic */ void getFilter$annotations() {
    }

    public static /* synthetic */ void getLevel$annotations() {
    }

    public static /* synthetic */ void getPriority$annotations() {
    }

    public final int getFilter() {
        return this.filter;
    }

    public final int getLevel() {
        return this.level;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final String getType() {
        return this.type;
    }

    public static MessageSource[] values() {
        return (MessageSource[]) $VALUES.clone();
    }

    static {
        MessageSource messageSource = new MessageSource("UNKNOWN", 0, 3, 9, "error", 1);
        UNKNOWN = messageSource;
        MessageSource messageSource2 = new MessageSource("SCREEN_CAPTURE_PERMISSION_ERROR", 1, 1, 1, "error", 1);
        SCREEN_CAPTURE_PERMISSION_ERROR = messageSource2;
        MessageSource messageSource3 = new MessageSource("NET_WORK_ERROR", 2, 1, 2, "error", 1);
        NET_WORK_ERROR = messageSource3;
        MessageSource messageSource4 = new MessageSource("VERIFY_CODE", 3, 1, 3, "error", 1);
        VERIFY_CODE = messageSource4;
        MessageSource messageSource5 = new MessageSource("PAUSE_LIVE_ERROR", 4, 1, 4, "error", 1);
        PAUSE_LIVE_ERROR = messageSource5;
        MessageSource messageSource6 = new MessageSource("VOICE_LINK", 5, 1, 5, "info_link", 1);
        VOICE_LINK = messageSource6;
        MessageSource messageSource7 = new MessageSource("PAUSE_LIVE", 6, 2, 6, "suggestion_default", 1);
        PAUSE_LIVE = messageSource7;
        MessageSource messageSource8 = new MessageSource("LIVE_ILLEGAL", 7, 2, 7, "suggestion_default", 1);
        LIVE_ILLEGAL = messageSource8;
        MessageSource messageSource9 = new MessageSource("MIC_ACCESSIBILITY", 8, 2, 8, "warn", 1);
        MIC_ACCESSIBILITY = messageSource9;
        MessageSource messageSource10 = new MessageSource("MIC_NO_VOICE", 9, 2, 9, "warn", 1);
        MIC_NO_VOICE = messageSource10;
        MessageSource messageSource11 = new MessageSource("HEAD_SET", 10, 2, 10, "warn", 1);
        HEAD_SET = messageSource11;
        MessageSource messageSource12 = new MessageSource("PERFORMANCE_TEMP", 11, 2, 11, "suggestion_default", 3);
        PERFORMANCE_TEMP = messageSource12;
        MessageSource messageSource13 = new MessageSource("LOW_VOLUME", 12, 2, 12, "warn", 1);
        LOW_VOLUME = messageSource13;
        MessageSource messageSource14 = new MessageSource("TEAM_PLAY_NEW_APPLY", 13, 2, 13, "warn", 1);
        TEAM_PLAY_NEW_APPLY = messageSource14;
        MessageSource messageSource15 = new MessageSource("GUIDE_GESTURE_SNAP", 14, 2, 14, "warn", 4);
        GUIDE_GESTURE_SNAP = messageSource15;
        MessageSource messageSource16 = new MessageSource("GUIDE_GESTURE_FULL", 15, 2, 14, "warn", 4);
        GUIDE_GESTURE_FULL = messageSource16;
        MessageSource messageSource17 = new MessageSource("RESTART_HOT", 16, 2, 15, "warn", 1);
        RESTART_HOT = messageSource17;
        MessageSource messageSource18 = new MessageSource("GAME_PROMOTE", 17, 3, 1, "suggestion_promote", 2);
        GAME_PROMOTE = messageSource18;
        MessageSource messageSource19 = new MessageSource("GAME_INTRODUCE", 18, 3, 2, "suggestion_promote", 2);
        GAME_INTRODUCE = messageSource19;
        MessageSource messageSource20 = new MessageSource("INSTALL_GAME_GUIDE", 19, 3, 3, "suggestion_default", 2);
        INSTALL_GAME_GUIDE = messageSource20;
        MessageSource messageSource21 = new MessageSource("GIFT_INFO", 20, 3, 4, "info_gift", 1);
        GIFT_INFO = messageSource21;
        MessageSource messageSource22 = new MessageSource("COMMENT", 21, 3, 5, "info_comment", 1);
        COMMENT = messageSource22;
        MessageSource[] messageSourceArr = {messageSource, messageSource2, messageSource3, messageSource4, messageSource5, messageSource6, messageSource7, messageSource8, messageSource9, messageSource10, messageSource11, messageSource12, messageSource13, messageSource14, messageSource15, messageSource16, messageSource17, messageSource18, messageSource19, messageSource20, messageSource21, messageSource22};
        $VALUES = messageSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(messageSourceArr);
    }

    public static MessageSource valueOf(String str) {
        return (MessageSource) Enum.valueOf(MessageSource.class, str);
    }

    public MessageSource(String str, int i, int i2, int i3, String str2, int i4) {
        this.level = i2;
        this.priority = i3;
        this.type = str2;
        this.filter = i4;
    }
}
