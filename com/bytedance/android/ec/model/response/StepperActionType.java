package com.bytedance.android.ec.model.response;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class StepperActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StepperActionType[] $VALUES;
    public static final StepperActionType STEPPER_ADD;
    public static final StepperActionType STEPPER_SUB;

    public static EnumEntries<StepperActionType> getEntries() {
        return $ENTRIES;
    }

    public static StepperActionType[] values() {
        return (StepperActionType[]) $VALUES.clone();
    }

    static {
        StepperActionType stepperActionType = new StepperActionType("STEPPER_ADD", 0);
        STEPPER_ADD = stepperActionType;
        StepperActionType stepperActionType2 = new StepperActionType("STEPPER_SUB", 1);
        STEPPER_SUB = stepperActionType2;
        StepperActionType[] stepperActionTypeArr = {stepperActionType, stepperActionType2};
        $VALUES = stepperActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(stepperActionTypeArr);
    }

    public static StepperActionType valueOf(String str) {
        return (StepperActionType) Enum.valueOf(StepperActionType.class, str);
    }

    public StepperActionType(String str, int i) {
    }
}
