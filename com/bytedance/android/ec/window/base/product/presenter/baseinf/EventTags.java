package com.bytedance.android.ec.window.base.product.presenter.baseinf;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class EventTags {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EventTags[] $VALUES;
    public static final EventTags RECOMMEND_INFO;
    public static final EventTags SECKILL_INFO;

    public static EnumEntries<EventTags> getEntries() {
        return $ENTRIES;
    }

    public static EventTags[] values() {
        return (EventTags[]) $VALUES.clone();
    }

    static {
        EventTags eventTags = new EventTags("SECKILL_INFO", 0);
        SECKILL_INFO = eventTags;
        EventTags eventTags2 = new EventTags("RECOMMEND_INFO", 1);
        RECOMMEND_INFO = eventTags2;
        EventTags[] eventTagsArr = {eventTags, eventTags2};
        $VALUES = eventTagsArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eventTagsArr);
    }

    public static EventTags valueOf(String str) {
        return (EventTags) Enum.valueOf(EventTags.class, str);
    }

    public EventTags(String str, int i) {
    }
}
