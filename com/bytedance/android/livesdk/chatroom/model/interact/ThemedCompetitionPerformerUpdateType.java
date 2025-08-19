package com.bytedance.android.livesdk.chatroom.model.interact;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class ThemedCompetitionPerformerUpdateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ThemedCompetitionPerformerUpdateType[] $VALUES;
    public static final ThemedCompetitionPerformerUpdateType SET;
    public static final ThemedCompetitionPerformerUpdateType UNKNOWN;
    public static final ThemedCompetitionPerformerUpdateType UNSET;
    public final int value;

    public static EnumEntries<ThemedCompetitionPerformerUpdateType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ThemedCompetitionPerformerUpdateType[] values() {
        return (ThemedCompetitionPerformerUpdateType[]) $VALUES.clone();
    }

    static {
        ThemedCompetitionPerformerUpdateType themedCompetitionPerformerUpdateType = new ThemedCompetitionPerformerUpdateType("UNKNOWN", 0, 0);
        UNKNOWN = themedCompetitionPerformerUpdateType;
        ThemedCompetitionPerformerUpdateType themedCompetitionPerformerUpdateType2 = new ThemedCompetitionPerformerUpdateType("SET", 1, 1);
        SET = themedCompetitionPerformerUpdateType2;
        ThemedCompetitionPerformerUpdateType themedCompetitionPerformerUpdateType3 = new ThemedCompetitionPerformerUpdateType("UNSET", 2, 2);
        UNSET = themedCompetitionPerformerUpdateType3;
        ThemedCompetitionPerformerUpdateType[] themedCompetitionPerformerUpdateTypeArr = {themedCompetitionPerformerUpdateType, themedCompetitionPerformerUpdateType2, themedCompetitionPerformerUpdateType3};
        $VALUES = themedCompetitionPerformerUpdateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(themedCompetitionPerformerUpdateTypeArr);
    }

    public static ThemedCompetitionPerformerUpdateType valueOf(String str) {
        return (ThemedCompetitionPerformerUpdateType) Enum.valueOf(ThemedCompetitionPerformerUpdateType.class, str);
    }

    public ThemedCompetitionPerformerUpdateType(String str, int i, int i2) {
        this.value = i2;
    }
}
