package com.bytedance.android.ec.common.api.card;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ExternalCardPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExternalCardPriority[] $VALUES;
    public static final ExternalCardPriority EXPLAIN_CARD_HIGH_PRIORITY;
    public static final ExternalCardPriority EXTERNAL_CARD_HIGH_PRIORITY;
    public final int value;

    public static EnumEntries<ExternalCardPriority> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ExternalCardPriority[] values() {
        return (ExternalCardPriority[]) $VALUES.clone();
    }

    static {
        ExternalCardPriority externalCardPriority = new ExternalCardPriority("EXPLAIN_CARD_HIGH_PRIORITY", 0, 0);
        EXPLAIN_CARD_HIGH_PRIORITY = externalCardPriority;
        ExternalCardPriority externalCardPriority2 = new ExternalCardPriority("EXTERNAL_CARD_HIGH_PRIORITY", 1, 1);
        EXTERNAL_CARD_HIGH_PRIORITY = externalCardPriority2;
        ExternalCardPriority[] externalCardPriorityArr = {externalCardPriority, externalCardPriority2};
        $VALUES = externalCardPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(externalCardPriorityArr);
    }

    public static ExternalCardPriority valueOf(String str) {
        return (ExternalCardPriority) Enum.valueOf(ExternalCardPriority.class, str);
    }

    public ExternalCardPriority(String str, int i, int i2) {
        this.value = i2;
    }
}
