package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class CloseChallengeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CloseChallengeType[] $VALUES;
    public static final CloseChallengeType MULTI_CHORUS_CONFLICT_CHALLENGE;
    public static final CloseChallengeType UNKNOWN;
    public final int value;

    public static EnumEntries<CloseChallengeType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CloseChallengeType[] values() {
        return (CloseChallengeType[]) $VALUES.clone();
    }

    static {
        CloseChallengeType closeChallengeType = new CloseChallengeType("UNKNOWN", 0, 0);
        UNKNOWN = closeChallengeType;
        CloseChallengeType closeChallengeType2 = new CloseChallengeType("MULTI_CHORUS_CONFLICT_CHALLENGE", 1, 1);
        MULTI_CHORUS_CONFLICT_CHALLENGE = closeChallengeType2;
        CloseChallengeType[] closeChallengeTypeArr = {closeChallengeType, closeChallengeType2};
        $VALUES = closeChallengeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(closeChallengeTypeArr);
    }

    public static CloseChallengeType valueOf(String str) {
        return (CloseChallengeType) Enum.valueOf(CloseChallengeType.class, str);
    }

    public CloseChallengeType(String str, int i, int i2) {
        this.value = i2;
    }
}
