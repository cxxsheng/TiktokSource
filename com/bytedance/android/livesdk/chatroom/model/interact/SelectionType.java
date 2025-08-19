package com.bytedance.android.livesdk.chatroom.model.interact;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class SelectionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SelectionType[] $VALUES;
    public static final SelectionType NORMAL;
    public static final SelectionType SCORING;
    public static final SelectionType UNKNOWN;
    public final int value;

    public static EnumEntries<SelectionType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SelectionType[] values() {
        return (SelectionType[]) $VALUES.clone();
    }

    static {
        SelectionType selectionType = new SelectionType("UNKNOWN", 0, 0);
        UNKNOWN = selectionType;
        SelectionType selectionType2 = new SelectionType("NORMAL", 1, 1);
        NORMAL = selectionType2;
        SelectionType selectionType3 = new SelectionType("SCORING", 2, 2);
        SCORING = selectionType3;
        SelectionType[] selectionTypeArr = {selectionType, selectionType2, selectionType3};
        $VALUES = selectionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(selectionTypeArr);
    }

    public static SelectionType valueOf(String str) {
        return (SelectionType) Enum.valueOf(SelectionType.class, str);
    }

    public SelectionType(String str, int i, int i2) {
        this.value = i2;
    }
}
