package com.bytedance.android.gamecp.host_api.model.introducecard;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class IntroduceFromType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IntroduceFromType[] $VALUES;
    public static final IntroduceFromType AI;
    public static final IntroduceFromType ENTER;
    public static final IntroduceFromType MESSAGE;
    public static final IntroduceFromType NONE;
    public static final IntroduceFromType RULE;
    public static final IntroduceFromType TIMER;
    public final int type;

    public static EnumEntries<IntroduceFromType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static IntroduceFromType[] values() {
        return (IntroduceFromType[]) $VALUES.clone();
    }

    static {
        IntroduceFromType introduceFromType = new IntroduceFromType("ENTER", 0, 0);
        ENTER = introduceFromType;
        IntroduceFromType introduceFromType2 = new IntroduceFromType("MESSAGE", 1, 1);
        MESSAGE = introduceFromType2;
        IntroduceFromType introduceFromType3 = new IntroduceFromType("TIMER", 2, 2);
        TIMER = introduceFromType3;
        IntroduceFromType introduceFromType4 = new IntroduceFromType("AI", 3, 3);
        AI = introduceFromType4;
        IntroduceFromType introduceFromType5 = new IntroduceFromType("RULE", 4, 4);
        RULE = introduceFromType5;
        IntroduceFromType introduceFromType6 = new IntroduceFromType("NONE", 5, 999);
        NONE = introduceFromType6;
        IntroduceFromType[] introduceFromTypeArr = {introduceFromType, introduceFromType2, introduceFromType3, introduceFromType4, introduceFromType5, introduceFromType6};
        $VALUES = introduceFromTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(introduceFromTypeArr);
    }

    public static IntroduceFromType valueOf(String str) {
        return (IntroduceFromType) Enum.valueOf(IntroduceFromType.class, str);
    }

    public IntroduceFromType(String str, int i, int i2) {
        this.type = i2;
    }
}
