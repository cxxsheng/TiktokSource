package com.bytedance.android.gamecp.host_api.model.intruducecard2;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class IntroduceMsgType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IntroduceMsgType[] $VALUES;
    public static final IntroduceMsgType REMIND_INTRODUCE;
    public static final IntroduceMsgType STOP_INTRODUCE;
    public static final IntroduceMsgType TRIGGER_PULL_INTRODUCE_CARD;
    public static final IntroduceMsgType UN_KNOW;
    public static final IntroduceMsgType UPDATE_DATA;
    public final int type;

    public static EnumEntries<IntroduceMsgType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static IntroduceMsgType[] values() {
        return (IntroduceMsgType[]) $VALUES.clone();
    }

    static {
        IntroduceMsgType introduceMsgType = new IntroduceMsgType("UN_KNOW", 0, 0);
        UN_KNOW = introduceMsgType;
        IntroduceMsgType introduceMsgType2 = new IntroduceMsgType("TRIGGER_PULL_INTRODUCE_CARD", 1, 1);
        TRIGGER_PULL_INTRODUCE_CARD = introduceMsgType2;
        IntroduceMsgType introduceMsgType3 = new IntroduceMsgType("UPDATE_DATA", 2, 2);
        UPDATE_DATA = introduceMsgType3;
        IntroduceMsgType introduceMsgType4 = new IntroduceMsgType("STOP_INTRODUCE", 3, 3);
        STOP_INTRODUCE = introduceMsgType4;
        IntroduceMsgType introduceMsgType5 = new IntroduceMsgType("REMIND_INTRODUCE", 4, 4);
        REMIND_INTRODUCE = introduceMsgType5;
        IntroduceMsgType[] introduceMsgTypeArr = {introduceMsgType, introduceMsgType2, introduceMsgType3, introduceMsgType4, introduceMsgType5};
        $VALUES = introduceMsgTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(introduceMsgTypeArr);
    }

    public static IntroduceMsgType valueOf(String str) {
        return (IntroduceMsgType) Enum.valueOf(IntroduceMsgType.class, str);
    }

    public IntroduceMsgType(String str, int i, int i2) {
        this.type = i2;
    }
}
