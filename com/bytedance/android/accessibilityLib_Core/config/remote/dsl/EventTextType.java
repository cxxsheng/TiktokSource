package com.bytedance.android.accessibilityLib_Core.config.remote.dsl;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class EventTextType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EventTextType[] $VALUES;
    public static final EventTextType DEFAULT;
    public static final EventTextType NUMBER;
    public final String value;

    public static EnumEntries<EventTextType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static EventTextType[] values() {
        return (EventTextType[]) $VALUES.clone();
    }

    static {
        EventTextType eventTextType = new EventTextType("NUMBER", 0, "number");
        NUMBER = eventTextType;
        EventTextType eventTextType2 = new EventTextType("DEFAULT", 1, "string");
        DEFAULT = eventTextType2;
        EventTextType[] eventTextTypeArr = {eventTextType, eventTextType2};
        $VALUES = eventTextTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eventTextTypeArr);
    }

    public static EventTextType valueOf(String str) {
        return (EventTextType) Enum.valueOf(EventTextType.class, str);
    }

    public EventTextType(String str, int i, String str2) {
        this.value = str2;
    }
}
