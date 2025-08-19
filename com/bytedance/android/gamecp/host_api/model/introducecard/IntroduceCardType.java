package com.bytedance.android.gamecp.host_api.model.introducecard;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class IntroduceCardType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IntroduceCardType[] $VALUES;
    public static final IntroduceCardType GAME;
    public static final IntroduceCardType MINIGAME;
    public static final IntroduceCardType MINIPLAY;
    public static final IntroduceCardType PROP;
    public static final IntroduceCardType RESERVE;
    public final int type;

    public static EnumEntries<IntroduceCardType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static IntroduceCardType[] values() {
        return (IntroduceCardType[]) $VALUES.clone();
    }

    static {
        IntroduceCardType introduceCardType = new IntroduceCardType("GAME", 0, 1);
        GAME = introduceCardType;
        IntroduceCardType introduceCardType2 = new IntroduceCardType("PROP", 1, 2);
        PROP = introduceCardType2;
        IntroduceCardType introduceCardType3 = new IntroduceCardType("RESERVE", 2, 3);
        RESERVE = introduceCardType3;
        IntroduceCardType introduceCardType4 = new IntroduceCardType("MINIGAME", 3, 4);
        MINIGAME = introduceCardType4;
        IntroduceCardType introduceCardType5 = new IntroduceCardType("MINIPLAY", 4, 5);
        MINIPLAY = introduceCardType5;
        IntroduceCardType[] introduceCardTypeArr = {introduceCardType, introduceCardType2, introduceCardType3, introduceCardType4, introduceCardType5};
        $VALUES = introduceCardTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(introduceCardTypeArr);
    }

    public static IntroduceCardType valueOf(String str) {
        return (IntroduceCardType) Enum.valueOf(IntroduceCardType.class, str);
    }

    public IntroduceCardType(String str, int i, int i2) {
        this.type = i2;
    }
}
