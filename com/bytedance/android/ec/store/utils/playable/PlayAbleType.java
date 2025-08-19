package com.bytedance.android.ec.store.utils.playable;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class PlayAbleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayAbleType[] $VALUES;
    public static final PlayAbleType MAIN_IMAGE;
    public static final PlayAbleType OTHER;
    public static final PlayAbleType SELL_POINT;
    public static final PlayAbleType VIDEO;

    public static EnumEntries<PlayAbleType> getEntries() {
        return $ENTRIES;
    }

    public static PlayAbleType[] values() {
        return (PlayAbleType[]) $VALUES.clone();
    }

    static {
        PlayAbleType playAbleType = new PlayAbleType("OTHER", 0);
        OTHER = playAbleType;
        PlayAbleType playAbleType2 = new PlayAbleType("VIDEO", 1);
        VIDEO = playAbleType2;
        PlayAbleType playAbleType3 = new PlayAbleType("MAIN_IMAGE", 2);
        MAIN_IMAGE = playAbleType3;
        PlayAbleType playAbleType4 = new PlayAbleType("SELL_POINT", 3);
        SELL_POINT = playAbleType4;
        PlayAbleType[] playAbleTypeArr = {playAbleType, playAbleType2, playAbleType3, playAbleType4};
        $VALUES = playAbleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playAbleTypeArr);
    }

    public static PlayAbleType valueOf(String str) {
        return (PlayAbleType) Enum.valueOf(PlayAbleType.class, str);
    }

    public PlayAbleType(String str, int i) {
    }
}
