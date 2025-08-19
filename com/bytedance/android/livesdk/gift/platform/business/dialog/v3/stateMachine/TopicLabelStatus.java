package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class TopicLabelStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TopicLabelStatus[] $VALUES;
    public static final TopicLabelStatus ARROW_UP = new TopicLabelStatus("ARROW_UP", 0);
    public static final TopicLabelStatus ARROW_DOWN = new TopicLabelStatus("ARROW_DOWN", 1);
    public static final TopicLabelStatus ARROW_GONE = new TopicLabelStatus("ARROW_GONE", 2);

    public static final /* synthetic */ TopicLabelStatus[] $values() {
        return new TopicLabelStatus[]{ARROW_UP, ARROW_DOWN, ARROW_GONE};
    }

    public static EnumEntries<TopicLabelStatus> getEntries() {
        return $ENTRIES;
    }

    public static TopicLabelStatus[] values() {
        return (TopicLabelStatus[]) $VALUES.clone();
    }

    static {
        TopicLabelStatus[] topicLabelStatusArr$values = $values();
        $VALUES = topicLabelStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(topicLabelStatusArr$values);
    }

    public static TopicLabelStatus valueOf(String str) {
        return (TopicLabelStatus) Enum.valueOf(TopicLabelStatus.class, str);
    }

    public TopicLabelStatus(String str, int i) {
    }
}
