package com.bytedance.android.livesdk.interactivity.api.publicscreen.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class PublicScreenIndividualPriorityState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PublicScreenIndividualPriorityState[] $VALUES;
    public static final PublicScreenIndividualPriorityState DEFAULT;
    public static final PublicScreenIndividualPriorityState HIGH_PROTECT;
    public static final PublicScreenIndividualPriorityState HIT_ALL;
    public static final PublicScreenIndividualPriorityState LOW_DEGRADE;

    public static EnumEntries<PublicScreenIndividualPriorityState> getEntries() {
        return $ENTRIES;
    }

    public static PublicScreenIndividualPriorityState[] values() {
        return (PublicScreenIndividualPriorityState[]) $VALUES.clone();
    }

    static {
        PublicScreenIndividualPriorityState publicScreenIndividualPriorityState = new PublicScreenIndividualPriorityState("DEFAULT", 0);
        DEFAULT = publicScreenIndividualPriorityState;
        PublicScreenIndividualPriorityState publicScreenIndividualPriorityState2 = new PublicScreenIndividualPriorityState("HIGH_PROTECT", 1);
        HIGH_PROTECT = publicScreenIndividualPriorityState2;
        PublicScreenIndividualPriorityState publicScreenIndividualPriorityState3 = new PublicScreenIndividualPriorityState("LOW_DEGRADE", 2);
        LOW_DEGRADE = publicScreenIndividualPriorityState3;
        PublicScreenIndividualPriorityState publicScreenIndividualPriorityState4 = new PublicScreenIndividualPriorityState("HIT_ALL", 3);
        HIT_ALL = publicScreenIndividualPriorityState4;
        PublicScreenIndividualPriorityState[] publicScreenIndividualPriorityStateArr = {publicScreenIndividualPriorityState, publicScreenIndividualPriorityState2, publicScreenIndividualPriorityState3, publicScreenIndividualPriorityState4};
        $VALUES = publicScreenIndividualPriorityStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(publicScreenIndividualPriorityStateArr);
    }

    public static PublicScreenIndividualPriorityState valueOf(String str) {
        return (PublicScreenIndividualPriorityState) Enum.valueOf(PublicScreenIndividualPriorityState.class, str);
    }

    public PublicScreenIndividualPriorityState(String str, int i) {
    }
}
