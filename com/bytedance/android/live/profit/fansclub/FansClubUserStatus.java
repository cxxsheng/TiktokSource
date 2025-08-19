package com.bytedance.android.live.profit.fansclub;

import X.C17X7;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class FansClubUserStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FansClubUserStatus[] $VALUES;
    public static final FansClubUserStatus Active;
    public static final C17X7 Companion;
    public static final FansClubUserStatus Inactive;
    public static final FansClubUserStatus Unknown;
    public final int value;

    public static EnumEntries<FansClubUserStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static FansClubUserStatus[] values() {
        return (FansClubUserStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.17X7] */
    static {
        FansClubUserStatus fansClubUserStatus = new FansClubUserStatus("Unknown", 0, 0);
        Unknown = fansClubUserStatus;
        FansClubUserStatus fansClubUserStatus2 = new FansClubUserStatus("Active", 1, 1);
        Active = fansClubUserStatus2;
        FansClubUserStatus fansClubUserStatus3 = new FansClubUserStatus("Inactive", 2, 2);
        Inactive = fansClubUserStatus3;
        FansClubUserStatus[] fansClubUserStatusArr = {fansClubUserStatus, fansClubUserStatus2, fansClubUserStatus3};
        $VALUES = fansClubUserStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fansClubUserStatusArr);
        Companion = new Object() { // from class: X.17X7
        };
    }

    public static FansClubUserStatus valueOf(String str) {
        return (FansClubUserStatus) Enum.valueOf(FansClubUserStatus.class, str);
    }

    public FansClubUserStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
