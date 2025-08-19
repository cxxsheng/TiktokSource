package com.bytedance.android.livesdk.chatroom.model.interact;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class ThemedCompetitionRole {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ThemedCompetitionRole[] $VALUES;
    public static final ThemedCompetitionRole CONTESTANT;
    public static final ThemedCompetitionRole PERFORMER;
    public static final ThemedCompetitionRole UNKNOWN;
    public final int value;

    public static EnumEntries<ThemedCompetitionRole> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ThemedCompetitionRole[] values() {
        return (ThemedCompetitionRole[]) $VALUES.clone();
    }

    static {
        ThemedCompetitionRole themedCompetitionRole = new ThemedCompetitionRole("UNKNOWN", 0, 0);
        UNKNOWN = themedCompetitionRole;
        ThemedCompetitionRole themedCompetitionRole2 = new ThemedCompetitionRole("PERFORMER", 1, 1);
        PERFORMER = themedCompetitionRole2;
        ThemedCompetitionRole themedCompetitionRole3 = new ThemedCompetitionRole("CONTESTANT", 2, 2);
        CONTESTANT = themedCompetitionRole3;
        ThemedCompetitionRole[] themedCompetitionRoleArr = {themedCompetitionRole, themedCompetitionRole2, themedCompetitionRole3};
        $VALUES = themedCompetitionRoleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(themedCompetitionRoleArr);
    }

    public static ThemedCompetitionRole valueOf(String str) {
        return (ThemedCompetitionRole) Enum.valueOf(ThemedCompetitionRole.class, str);
    }

    public ThemedCompetitionRole(String str, int i, int i2) {
        this.value = i2;
    }
}
