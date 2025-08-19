package com.bytedance.android.livesdk.interactivity.api.entity;

import X.C1589970rMu;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class PSMessageHeatState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PSMessageHeatState[] $VALUES;
    public static final PSMessageHeatState COLD;
    public static final C1589970rMu Companion;
    public static final PSMessageHeatState HOT;
    public static final PSMessageHeatState NORMAL;
    public final int value;

    public static EnumEntries<PSMessageHeatState> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PSMessageHeatState[] values() {
        return (PSMessageHeatState[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0rMu] */
    static {
        PSMessageHeatState pSMessageHeatState = new PSMessageHeatState("HOT", 0, 3);
        HOT = pSMessageHeatState;
        PSMessageHeatState pSMessageHeatState2 = new PSMessageHeatState("NORMAL", 1, 2);
        NORMAL = pSMessageHeatState2;
        PSMessageHeatState pSMessageHeatState3 = new PSMessageHeatState("COLD", 2, 1);
        COLD = pSMessageHeatState3;
        PSMessageHeatState[] pSMessageHeatStateArr = {pSMessageHeatState, pSMessageHeatState2, pSMessageHeatState3};
        $VALUES = pSMessageHeatStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pSMessageHeatStateArr);
        Companion = new Object() { // from class: X.0rMu
        };
    }

    public static PSMessageHeatState valueOf(String str) {
        return (PSMessageHeatState) Enum.valueOf(PSMessageHeatState.class, str);
    }

    public PSMessageHeatState(String str, int i, int i2) {
        this.value = i2;
    }
}
