package com.bytedance.android.gamecp.host_api.model.introducecard;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class IntroduceShowType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IntroduceShowType[] $VALUES;
    public static final IntroduceShowType AUTO;
    public static final IntroduceShowType MANUAL;
    public static final IntroduceShowType RULE;
    public static final IntroduceShowType TEST;
    public static final IntroduceShowType TIMER;
    public final String type;

    public static EnumEntries<IntroduceShowType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static IntroduceShowType[] values() {
        return (IntroduceShowType[]) $VALUES.clone();
    }

    static {
        IntroduceShowType introduceShowType = new IntroduceShowType("MANUAL", 0, "manual");
        MANUAL = introduceShowType;
        IntroduceShowType introduceShowType2 = new IntroduceShowType("AUTO", 1, "auto");
        AUTO = introduceShowType2;
        IntroduceShowType introduceShowType3 = new IntroduceShowType("TIMER", 2, "timer");
        TIMER = introduceShowType3;
        IntroduceShowType introduceShowType4 = new IntroduceShowType("RULE", 3, "rule");
        RULE = introduceShowType4;
        IntroduceShowType introduceShowType5 = new IntroduceShowType("TEST", 4, "test");
        TEST = introduceShowType5;
        IntroduceShowType[] introduceShowTypeArr = {introduceShowType, introduceShowType2, introduceShowType3, introduceShowType4, introduceShowType5};
        $VALUES = introduceShowTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(introduceShowTypeArr);
    }

    public static IntroduceShowType valueOf(String str) {
        return (IntroduceShowType) Enum.valueOf(IntroduceShowType.class, str);
    }

    public IntroduceShowType(String str, int i, String str2) {
        this.type = str2;
    }
}
