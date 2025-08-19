package com.bytedance.android.livesdk.gift.biggift.viewModel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CurrentState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CurrentState[] $VALUES;
    public static final CurrentState Combo;
    public static final CurrentState DisMiss;
    public static final CurrentState Init;

    public static EnumEntries<CurrentState> getEntries() {
        return $ENTRIES;
    }

    public static CurrentState[] values() {
        return (CurrentState[]) $VALUES.clone();
    }

    static {
        CurrentState currentState = new CurrentState("Init", 0);
        Init = currentState;
        CurrentState currentState2 = new CurrentState("Combo", 1);
        Combo = currentState2;
        CurrentState currentState3 = new CurrentState("DisMiss", 2);
        DisMiss = currentState3;
        CurrentState[] currentStateArr = {currentState, currentState2, currentState3};
        $VALUES = currentStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(currentStateArr);
    }

    public static CurrentState valueOf(String str) {
        return (CurrentState) Enum.valueOf(CurrentState.class, str);
    }

    public CurrentState(String str, int i) {
    }
}
