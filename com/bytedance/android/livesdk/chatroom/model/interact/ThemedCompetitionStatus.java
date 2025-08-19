package com.bytedance.android.livesdk.chatroom.model.interact;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class ThemedCompetitionStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ThemedCompetitionStatus[] $VALUES;
    public static final ThemedCompetitionStatus FINISH;
    public static final ThemedCompetitionStatus SHOW_RESULT;
    public static final ThemedCompetitionStatus START;
    public static final ThemedCompetitionStatus UNKNOWN;
    public final int value;

    public static EnumEntries<ThemedCompetitionStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ThemedCompetitionStatus[] values() {
        return (ThemedCompetitionStatus[]) $VALUES.clone();
    }

    static {
        ThemedCompetitionStatus themedCompetitionStatus = new ThemedCompetitionStatus("UNKNOWN", 0, 0);
        UNKNOWN = themedCompetitionStatus;
        ThemedCompetitionStatus themedCompetitionStatus2 = new ThemedCompetitionStatus("START", 1, 1);
        START = themedCompetitionStatus2;
        ThemedCompetitionStatus themedCompetitionStatus3 = new ThemedCompetitionStatus("FINISH", 2, 2);
        FINISH = themedCompetitionStatus3;
        ThemedCompetitionStatus themedCompetitionStatus4 = new ThemedCompetitionStatus("SHOW_RESULT", 3, 3);
        SHOW_RESULT = themedCompetitionStatus4;
        ThemedCompetitionStatus[] themedCompetitionStatusArr = {themedCompetitionStatus, themedCompetitionStatus2, themedCompetitionStatus3, themedCompetitionStatus4};
        $VALUES = themedCompetitionStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(themedCompetitionStatusArr);
    }

    public static ThemedCompetitionStatus valueOf(String str) {
        return (ThemedCompetitionStatus) Enum.valueOf(ThemedCompetitionStatus.class, str);
    }

    public ThemedCompetitionStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
