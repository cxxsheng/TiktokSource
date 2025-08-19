package com.bd.im.model.group.join;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class CellTemplateValueType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CellTemplateValueType[] $VALUES;
    public static final CellTemplateValueType MENTION_USER_ID_TYPE;
    public static final CellTemplateValueType NORMAL_HINT_TYPE;
    public static final CellTemplateValueType USER_ID_TYPE;
    public final int value;

    public static EnumEntries<CellTemplateValueType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CellTemplateValueType[] values() {
        return (CellTemplateValueType[]) $VALUES.clone();
    }

    static {
        CellTemplateValueType cellTemplateValueType = new CellTemplateValueType("USER_ID_TYPE", 0, 1);
        USER_ID_TYPE = cellTemplateValueType;
        CellTemplateValueType cellTemplateValueType2 = new CellTemplateValueType("MENTION_USER_ID_TYPE", 1, 2);
        MENTION_USER_ID_TYPE = cellTemplateValueType2;
        CellTemplateValueType cellTemplateValueType3 = new CellTemplateValueType("NORMAL_HINT_TYPE", 2, 3);
        NORMAL_HINT_TYPE = cellTemplateValueType3;
        CellTemplateValueType[] cellTemplateValueTypeArr = {cellTemplateValueType, cellTemplateValueType2, cellTemplateValueType3};
        $VALUES = cellTemplateValueTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cellTemplateValueTypeArr);
    }

    public static CellTemplateValueType valueOf(String str) {
        return (CellTemplateValueType) Enum.valueOf(CellTemplateValueType.class, str);
    }

    public CellTemplateValueType(String str, int i, int i2) {
        this.value = i2;
    }
}
