package com.bytedance.android.livesdk.chatroom.model.interact;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class ThemedCompetitionWinType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ThemedCompetitionWinType[] $VALUES;
    public static final ThemedCompetitionWinType NOT_WIN;
    public static final ThemedCompetitionWinType WIN;
    public final int value;

    public static EnumEntries<ThemedCompetitionWinType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ThemedCompetitionWinType[] values() {
        return (ThemedCompetitionWinType[]) $VALUES.clone();
    }

    static {
        ThemedCompetitionWinType themedCompetitionWinType = new ThemedCompetitionWinType("NOT_WIN", 0, 0);
        NOT_WIN = themedCompetitionWinType;
        ThemedCompetitionWinType themedCompetitionWinType2 = new ThemedCompetitionWinType("WIN", 1, 1);
        WIN = themedCompetitionWinType2;
        ThemedCompetitionWinType[] themedCompetitionWinTypeArr = {themedCompetitionWinType, themedCompetitionWinType2};
        $VALUES = themedCompetitionWinTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(themedCompetitionWinTypeArr);
    }

    public static ThemedCompetitionWinType valueOf(String str) {
        return (ThemedCompetitionWinType) Enum.valueOf(ThemedCompetitionWinType.class, str);
    }

    public ThemedCompetitionWinType(String str, int i, int i2) {
        this.value = i2;
    }
}
