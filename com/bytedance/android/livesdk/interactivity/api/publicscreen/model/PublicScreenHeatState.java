package com.bytedance.android.livesdk.interactivity.api.publicscreen.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PublicScreenHeatState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PublicScreenHeatState[] $VALUES;
    public static final PublicScreenHeatState COLD;
    public static final PublicScreenHeatState DEFAULT;
    public static final PublicScreenHeatState HOT;

    public static EnumEntries<PublicScreenHeatState> getEntries() {
        return $ENTRIES;
    }

    public static PublicScreenHeatState[] values() {
        return (PublicScreenHeatState[]) $VALUES.clone();
    }

    static {
        PublicScreenHeatState publicScreenHeatState = new PublicScreenHeatState("DEFAULT", 0);
        DEFAULT = publicScreenHeatState;
        PublicScreenHeatState publicScreenHeatState2 = new PublicScreenHeatState("HOT", 1);
        HOT = publicScreenHeatState2;
        PublicScreenHeatState publicScreenHeatState3 = new PublicScreenHeatState("COLD", 2);
        COLD = publicScreenHeatState3;
        PublicScreenHeatState[] publicScreenHeatStateArr = {publicScreenHeatState, publicScreenHeatState2, publicScreenHeatState3};
        $VALUES = publicScreenHeatStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(publicScreenHeatStateArr);
    }

    public static PublicScreenHeatState valueOf(String str) {
        return (PublicScreenHeatState) Enum.valueOf(PublicScreenHeatState.class, str);
    }

    public PublicScreenHeatState(String str, int i) {
    }
}
