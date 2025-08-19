package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class ComboState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ComboState[] $VALUES;
    public static final ComboState IDLE = new ComboState("IDLE", 0);
    public static final ComboState ON_SINGLE_CLICK = new ComboState("ON_SINGLE_CLICK", 1);
    public static final ComboState ON_LONG_CLICK = new ComboState("ON_LONG_CLICK", 2);
    public static final ComboState ON_COUNT_DOWN = new ComboState("ON_COUNT_DOWN", 3);

    public static final /* synthetic */ ComboState[] $values() {
        return new ComboState[]{IDLE, ON_SINGLE_CLICK, ON_LONG_CLICK, ON_COUNT_DOWN};
    }

    public static EnumEntries<ComboState> getEntries() {
        return $ENTRIES;
    }

    public static ComboState[] values() {
        return (ComboState[]) $VALUES.clone();
    }

    static {
        ComboState[] comboStateArr$values = $values();
        $VALUES = comboStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(comboStateArr$values);
    }

    public static ComboState valueOf(String str) {
        return (ComboState) Enum.valueOf(ComboState.class, str);
    }

    public ComboState(String str, int i) {
    }
}
