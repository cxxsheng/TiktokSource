package com.bytedance.android.live.profit.fansclub;

import X.C17X8;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class GuardStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GuardStatus[] $VALUES;
    public static final GuardStatus ActiveGuard;
    public static final C17X8 Companion;
    public static final GuardStatus InactiveGuard;
    public static final GuardStatus NoGuard;
    public static final GuardStatus NotParticipateGuard;
    public final int value;

    public static EnumEntries<GuardStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static GuardStatus[] values() {
        return (GuardStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.17X8] */
    static {
        GuardStatus guardStatus = new GuardStatus("NoGuard", 0, -1);
        NoGuard = guardStatus;
        GuardStatus guardStatus2 = new GuardStatus("NotParticipateGuard", 1, 0);
        NotParticipateGuard = guardStatus2;
        GuardStatus guardStatus3 = new GuardStatus("ActiveGuard", 2, 1);
        ActiveGuard = guardStatus3;
        GuardStatus guardStatus4 = new GuardStatus("InactiveGuard", 3, 2);
        InactiveGuard = guardStatus4;
        GuardStatus[] guardStatusArr = {guardStatus, guardStatus2, guardStatus3, guardStatus4};
        $VALUES = guardStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(guardStatusArr);
        Companion = new Object() { // from class: X.17X8
        };
    }

    public static GuardStatus valueOf(String str) {
        return (GuardStatus) Enum.valueOf(GuardStatus.class, str);
    }

    public GuardStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
