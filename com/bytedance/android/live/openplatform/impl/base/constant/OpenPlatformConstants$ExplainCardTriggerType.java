package com.bytedance.android.live.openplatform.impl.base.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class OpenPlatformConstants$ExplainCardTriggerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OpenPlatformConstants$ExplainCardTriggerType[] $VALUES;
    public static final OpenPlatformConstants$ExplainCardTriggerType HighIntention;
    public static final OpenPlatformConstants$ExplainCardTriggerType Normal;
    public final int value;

    public static EnumEntries<OpenPlatformConstants$ExplainCardTriggerType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static OpenPlatformConstants$ExplainCardTriggerType[] values() {
        return (OpenPlatformConstants$ExplainCardTriggerType[]) $VALUES.clone();
    }

    static {
        OpenPlatformConstants$ExplainCardTriggerType openPlatformConstants$ExplainCardTriggerType = new OpenPlatformConstants$ExplainCardTriggerType("Normal", 0, 0);
        Normal = openPlatformConstants$ExplainCardTriggerType;
        OpenPlatformConstants$ExplainCardTriggerType openPlatformConstants$ExplainCardTriggerType2 = new OpenPlatformConstants$ExplainCardTriggerType("HighIntention", 1, 1);
        HighIntention = openPlatformConstants$ExplainCardTriggerType2;
        OpenPlatformConstants$ExplainCardTriggerType[] openPlatformConstants$ExplainCardTriggerTypeArr = {openPlatformConstants$ExplainCardTriggerType, openPlatformConstants$ExplainCardTriggerType2};
        $VALUES = openPlatformConstants$ExplainCardTriggerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(openPlatformConstants$ExplainCardTriggerTypeArr);
    }

    public static OpenPlatformConstants$ExplainCardTriggerType valueOf(String str) {
        return (OpenPlatformConstants$ExplainCardTriggerType) Enum.valueOf(OpenPlatformConstants$ExplainCardTriggerType.class, str);
    }

    public OpenPlatformConstants$ExplainCardTriggerType(String str, int i, int i2) {
        this.value = i2;
    }
}
