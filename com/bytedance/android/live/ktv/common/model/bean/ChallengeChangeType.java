package com.bytedance.android.live.ktv.common.model.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class ChallengeChangeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChallengeChangeType[] $VALUES;
    public static final ChallengeChangeType AUTO_TURN_ON;
    public static final ChallengeChangeType ONLY_CONFIG_CHANGE;
    public static final ChallengeChangeType SWITCH_TURN_OFF;
    public static final ChallengeChangeType SWITCH_TURN_ON;
    public static final ChallengeChangeType UNKNOW;
    public final int value;

    public static EnumEntries<ChallengeChangeType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ChallengeChangeType[] values() {
        return (ChallengeChangeType[]) $VALUES.clone();
    }

    static {
        ChallengeChangeType challengeChangeType = new ChallengeChangeType("UNKNOW", 0, 0);
        UNKNOW = challengeChangeType;
        ChallengeChangeType challengeChangeType2 = new ChallengeChangeType("AUTO_TURN_ON", 1, 1);
        AUTO_TURN_ON = challengeChangeType2;
        ChallengeChangeType challengeChangeType3 = new ChallengeChangeType("SWITCH_TURN_ON", 2, 2);
        SWITCH_TURN_ON = challengeChangeType3;
        ChallengeChangeType challengeChangeType4 = new ChallengeChangeType("SWITCH_TURN_OFF", 3, 3);
        SWITCH_TURN_OFF = challengeChangeType4;
        ChallengeChangeType challengeChangeType5 = new ChallengeChangeType("ONLY_CONFIG_CHANGE", 4, 4);
        ONLY_CONFIG_CHANGE = challengeChangeType5;
        ChallengeChangeType[] challengeChangeTypeArr = {challengeChangeType, challengeChangeType2, challengeChangeType3, challengeChangeType4, challengeChangeType5};
        $VALUES = challengeChangeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(challengeChangeTypeArr);
    }

    public static ChallengeChangeType valueOf(String str) {
        return (ChallengeChangeType) Enum.valueOf(ChallengeChangeType.class, str);
    }

    public ChallengeChangeType(String str, int i, int i2) {
        this.value = i2;
    }
}
