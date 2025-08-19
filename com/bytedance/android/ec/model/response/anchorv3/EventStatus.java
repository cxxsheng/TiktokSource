package com.bytedance.android.ec.model.response.anchorv3;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class EventStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EventStatus[] $VALUES;
    public final int value;
    public static final EventStatus IN_PROGRESS = new EventStatus("IN_PROGRESS", 0, 1);
    public static final EventStatus DONE = new EventStatus("DONE", 1, 2);
    public static final EventStatus FINISHED = new EventStatus("FINISHED", 2, 3);

    public static final /* synthetic */ EventStatus[] $values() {
        return new EventStatus[]{IN_PROGRESS, DONE, FINISHED};
    }

    public static EnumEntries<EventStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static EventStatus[] values() {
        return (EventStatus[]) $VALUES.clone();
    }

    static {
        EventStatus[] eventStatusArr$values = $values();
        $VALUES = eventStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(eventStatusArr$values);
    }

    public static EventStatus valueOf(String str) {
        return (EventStatus) Enum.valueOf(EventStatus.class, str);
    }

    public EventStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
