package com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class TriggerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TriggerType[] $VALUES;
    public static final TriggerType Bind;
    public static final TriggerType Manual;

    public static EnumEntries<TriggerType> getEntries() {
        return $ENTRIES;
    }

    public static TriggerType[] values() {
        return (TriggerType[]) $VALUES.clone();
    }

    static {
        TriggerType triggerType = new TriggerType("Manual", 0);
        Manual = triggerType;
        TriggerType triggerType2 = new TriggerType("Bind", 1);
        Bind = triggerType2;
        TriggerType[] triggerTypeArr = {triggerType, triggerType2};
        $VALUES = triggerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(triggerTypeArr);
    }

    public static TriggerType valueOf(String str) {
        return (TriggerType) Enum.valueOf(TriggerType.class, str);
    }

    public TriggerType(String str, int i) {
    }
}
