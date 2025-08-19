package com.bytedance.android.livesdk.chatroom.model.interact;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class SubtitleEventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SubtitleEventType[] $VALUES;
    public static final SubtitleEventType CLEAR;
    public static final SubtitleEventType CONTENT;
    public static final SubtitleEventType GUEST_SUBTITLE_OPTION;
    public static final SubtitleEventType HIDE;
    public static final SubtitleEventType SHOW_LYRICS;
    public static final SubtitleEventType STATE_START;
    public static final SubtitleEventType STATE_STOP;
    public static final SubtitleEventType UNKNOWN;

    public static EnumEntries<SubtitleEventType> getEntries() {
        return $ENTRIES;
    }

    public static SubtitleEventType[] values() {
        return (SubtitleEventType[]) $VALUES.clone();
    }

    static {
        SubtitleEventType subtitleEventType = new SubtitleEventType("UNKNOWN", 0);
        UNKNOWN = subtitleEventType;
        SubtitleEventType subtitleEventType2 = new SubtitleEventType("CONTENT", 1);
        CONTENT = subtitleEventType2;
        SubtitleEventType subtitleEventType3 = new SubtitleEventType("HIDE", 2);
        HIDE = subtitleEventType3;
        SubtitleEventType subtitleEventType4 = new SubtitleEventType("CLEAR", 3);
        CLEAR = subtitleEventType4;
        SubtitleEventType subtitleEventType5 = new SubtitleEventType("GUEST_SUBTITLE_OPTION", 4);
        GUEST_SUBTITLE_OPTION = subtitleEventType5;
        SubtitleEventType subtitleEventType6 = new SubtitleEventType("SHOW_LYRICS", 5);
        SHOW_LYRICS = subtitleEventType6;
        SubtitleEventType subtitleEventType7 = new SubtitleEventType("STATE_START", 6);
        STATE_START = subtitleEventType7;
        SubtitleEventType subtitleEventType8 = new SubtitleEventType("STATE_STOP", 7);
        STATE_STOP = subtitleEventType8;
        SubtitleEventType[] subtitleEventTypeArr = {subtitleEventType, subtitleEventType2, subtitleEventType3, subtitleEventType4, subtitleEventType5, subtitleEventType6, subtitleEventType7, subtitleEventType8};
        $VALUES = subtitleEventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(subtitleEventTypeArr);
    }

    public static SubtitleEventType valueOf(String str) {
        return (SubtitleEventType) Enum.valueOf(SubtitleEventType.class, str);
    }

    public SubtitleEventType(String str, int i) {
    }
}
