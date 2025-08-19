package com.bytedance.android.live.profit.scoreboard;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class EventName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EventName[] $VALUES;
    public static final EventName ON_ROUND_MESSAGE_FINISH;
    public static final EventName ON_ROUND_MESSAGE_SCORE_CHANGE;
    public static final EventName ON_ROUND_MESSAGE_START;

    public static EnumEntries<EventName> getEntries() {
        return $ENTRIES;
    }

    public static EventName[] values() {
        return (EventName[]) $VALUES.clone();
    }

    static {
        EventName eventName = new EventName("ON_ROUND_MESSAGE_START", 0);
        ON_ROUND_MESSAGE_START = eventName;
        EventName eventName2 = new EventName("ON_ROUND_MESSAGE_FINISH", 1);
        ON_ROUND_MESSAGE_FINISH = eventName2;
        EventName eventName3 = new EventName("ON_ROUND_MESSAGE_SCORE_CHANGE", 2);
        ON_ROUND_MESSAGE_SCORE_CHANGE = eventName3;
        EventName[] eventNameArr = {eventName, eventName2, eventName3};
        $VALUES = eventNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eventNameArr);
    }

    public static EventName valueOf(String str) {
        return (EventName) Enum.valueOf(EventName.class, str);
    }

    public EventName(String str, int i) {
    }
}
