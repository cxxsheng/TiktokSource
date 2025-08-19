package com.bytedance.android.gamecp.host_api.model.introducecard;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class IntroduceRequestType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IntroduceRequestType[] $VALUES;
    public static final IntroduceRequestType AUTO;
    public static final IntroduceRequestType MANUAL;
    public static final IntroduceRequestType RULE;
    public static final IntroduceRequestType TIMER;
    public final long type;

    public static EnumEntries<IntroduceRequestType> getEntries() {
        return $ENTRIES;
    }

    public final long getType() {
        return this.type;
    }

    public static IntroduceRequestType[] values() {
        return (IntroduceRequestType[]) $VALUES.clone();
    }

    static {
        IntroduceRequestType introduceRequestType = new IntroduceRequestType("MANUAL", 0, 0L);
        MANUAL = introduceRequestType;
        IntroduceRequestType introduceRequestType2 = new IntroduceRequestType("TIMER", 1, 1L);
        TIMER = introduceRequestType2;
        IntroduceRequestType introduceRequestType3 = new IntroduceRequestType("AUTO", 2, 2L);
        AUTO = introduceRequestType3;
        IntroduceRequestType introduceRequestType4 = new IntroduceRequestType("RULE", 3, 3L);
        RULE = introduceRequestType4;
        IntroduceRequestType[] introduceRequestTypeArr = {introduceRequestType, introduceRequestType2, introduceRequestType3, introduceRequestType4};
        $VALUES = introduceRequestTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(introduceRequestTypeArr);
    }

    public static IntroduceRequestType valueOf(String str) {
        return (IntroduceRequestType) Enum.valueOf(IntroduceRequestType.class, str);
    }

    public IntroduceRequestType(String str, int i, long j) {
        this.type = j;
    }
}
