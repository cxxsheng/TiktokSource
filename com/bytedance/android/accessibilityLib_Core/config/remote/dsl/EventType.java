package com.bytedance.android.accessibilityLib_Core.config.remote.dsl;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class EventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EventType[] $VALUES;
    public static final EventType CHECK;
    public static final EventType CLICK;
    public static final EventType MAP;
    public static final EventType UNCHECK;
    public static final EventType UNKNOWN;
    public final String value;

    public static EnumEntries<EventType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static EventType[] values() {
        return (EventType[]) $VALUES.clone();
    }

    static {
        EventType eventType = new EventType("CLICK", 0, "click");
        CLICK = eventType;
        EventType eventType2 = new EventType("CHECK", 1, "check");
        CHECK = eventType2;
        EventType eventType3 = new EventType("UNCHECK", 2, "uncheck");
        UNCHECK = eventType3;
        EventType eventType4 = new EventType("MAP", 3, "map");
        MAP = eventType4;
        EventType eventType5 = new EventType("UNKNOWN", 4, "unknown");
        UNKNOWN = eventType5;
        EventType[] eventTypeArr = {eventType, eventType2, eventType3, eventType4, eventType5};
        $VALUES = eventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eventTypeArr);
    }

    public static EventType valueOf(String str) {
        return (EventType) Enum.valueOf(EventType.class, str);
    }

    public EventType(String str, int i, String str2) {
        this.value = str2;
    }
}
