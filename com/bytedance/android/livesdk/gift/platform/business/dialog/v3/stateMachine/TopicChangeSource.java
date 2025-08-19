package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class TopicChangeSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TopicChangeSource[] $VALUES;
    public static final TopicChangeSource SLIDE = new TopicChangeSource("SLIDE", 0);
    public static final TopicChangeSource OTHER = new TopicChangeSource("OTHER", 1);

    public static final /* synthetic */ TopicChangeSource[] $values() {
        return new TopicChangeSource[]{SLIDE, OTHER};
    }

    public static EnumEntries<TopicChangeSource> getEntries() {
        return $ENTRIES;
    }

    public static TopicChangeSource[] values() {
        return (TopicChangeSource[]) $VALUES.clone();
    }

    static {
        TopicChangeSource[] topicChangeSourceArr$values = $values();
        $VALUES = topicChangeSourceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(topicChangeSourceArr$values);
    }

    public static TopicChangeSource valueOf(String str) {
        return (TopicChangeSource) Enum.valueOf(TopicChangeSource.class, str);
    }

    public TopicChangeSource(String str, int i) {
    }
}
