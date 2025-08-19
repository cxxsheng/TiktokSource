package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class BusinessSwitchState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BusinessSwitchState[] $VALUES;
    public static final BusinessSwitchState MULTI_CHORUS;
    public static final BusinessSwitchState NOT_SING;
    public static final BusinessSwitchState UNKNOWN;
    public final int value;

    public static EnumEntries<BusinessSwitchState> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static BusinessSwitchState[] values() {
        return (BusinessSwitchState[]) $VALUES.clone();
    }

    static {
        BusinessSwitchState businessSwitchState = new BusinessSwitchState("UNKNOWN", 0, 0);
        UNKNOWN = businessSwitchState;
        BusinessSwitchState businessSwitchState2 = new BusinessSwitchState("MULTI_CHORUS", 1, 1);
        MULTI_CHORUS = businessSwitchState2;
        BusinessSwitchState businessSwitchState3 = new BusinessSwitchState("NOT_SING", 2, 2);
        NOT_SING = businessSwitchState3;
        BusinessSwitchState[] businessSwitchStateArr = {businessSwitchState, businessSwitchState2, businessSwitchState3};
        $VALUES = businessSwitchStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(businessSwitchStateArr);
    }

    public static BusinessSwitchState valueOf(String str) {
        return (BusinessSwitchState) Enum.valueOf(BusinessSwitchState.class, str);
    }

    public BusinessSwitchState(String str, int i, int i2) {
        this.value = i2;
    }
}
