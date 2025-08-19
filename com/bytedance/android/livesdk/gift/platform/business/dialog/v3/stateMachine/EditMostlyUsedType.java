package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class EditMostlyUsedType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EditMostlyUsedType[] $VALUES;
    public static final EditMostlyUsedType ADD = new EditMostlyUsedType("ADD", 0);
    public static final EditMostlyUsedType REMOVE = new EditMostlyUsedType("REMOVE", 1);

    public static final /* synthetic */ EditMostlyUsedType[] $values() {
        return new EditMostlyUsedType[]{ADD, REMOVE};
    }

    public static EnumEntries<EditMostlyUsedType> getEntries() {
        return $ENTRIES;
    }

    public static EditMostlyUsedType[] values() {
        return (EditMostlyUsedType[]) $VALUES.clone();
    }

    static {
        EditMostlyUsedType[] editMostlyUsedTypeArr$values = $values();
        $VALUES = editMostlyUsedTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(editMostlyUsedTypeArr$values);
    }

    public static EditMostlyUsedType valueOf(String str) {
        return (EditMostlyUsedType) Enum.valueOf(EditMostlyUsedType.class, str);
    }

    public EditMostlyUsedType(String str, int i) {
    }
}
