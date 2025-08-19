package com.bytedance.android.livesdk.gift.platform.business.effect.delete;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class CleanOpportunity {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CleanOpportunity[] $VALUES;
    public static final CleanOpportunity EXIT_LIVE_ROOM;
    public static final CleanOpportunity EXIT_THE_BACKGROUND;
    public static final CleanOpportunity IN_THE_LIVE_ROOM;
    public static final CleanOpportunity MANUAL_CLEAN_IN_ROOM;
    public static final CleanOpportunity UNKNOWN;
    public final int value;

    public static EnumEntries<CleanOpportunity> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CleanOpportunity[] values() {
        return (CleanOpportunity[]) $VALUES.clone();
    }

    static {
        CleanOpportunity cleanOpportunity = new CleanOpportunity("UNKNOWN", 0, 0);
        UNKNOWN = cleanOpportunity;
        CleanOpportunity cleanOpportunity2 = new CleanOpportunity("EXIT_THE_BACKGROUND", 1, 1);
        EXIT_THE_BACKGROUND = cleanOpportunity2;
        CleanOpportunity cleanOpportunity3 = new CleanOpportunity("EXIT_LIVE_ROOM", 2, 2);
        EXIT_LIVE_ROOM = cleanOpportunity3;
        CleanOpportunity cleanOpportunity4 = new CleanOpportunity("IN_THE_LIVE_ROOM", 3, 3);
        IN_THE_LIVE_ROOM = cleanOpportunity4;
        CleanOpportunity cleanOpportunity5 = new CleanOpportunity("MANUAL_CLEAN_IN_ROOM", 4, 4);
        MANUAL_CLEAN_IN_ROOM = cleanOpportunity5;
        CleanOpportunity[] cleanOpportunityArr = {cleanOpportunity, cleanOpportunity2, cleanOpportunity3, cleanOpportunity4, cleanOpportunity5};
        $VALUES = cleanOpportunityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cleanOpportunityArr);
    }

    public static CleanOpportunity valueOf(String str) {
        return (CleanOpportunity) Enum.valueOf(CleanOpportunity.class, str);
    }

    public CleanOpportunity(String str, int i, int i2) {
        this.value = i2;
    }
}
