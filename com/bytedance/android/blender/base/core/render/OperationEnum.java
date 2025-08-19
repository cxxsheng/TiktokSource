package com.bytedance.android.blender.base.core.render;

import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class OperationEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OperationEnum[] $VALUES;

    @SerializedName("replace")
    public static final OperationEnum REPLACE;
    public static final OperationEnum UPDATE;
    public final String value;

    public static EnumEntries<OperationEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static OperationEnum[] values() {
        return (OperationEnum[]) $VALUES.clone();
    }

    static {
        OperationEnum operationEnum = new OperationEnum("REPLACE", 0, "replace");
        REPLACE = operationEnum;
        OperationEnum operationEnum2 = new OperationEnum("UPDATE", 1, "update");
        UPDATE = operationEnum2;
        OperationEnum[] operationEnumArr = {operationEnum, operationEnum2};
        $VALUES = operationEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(operationEnumArr);
    }

    public static OperationEnum valueOf(String str) {
        return (OperationEnum) Enum.valueOf(OperationEnum.class, str);
    }

    public OperationEnum(String str, int i, String str2) {
        this.value = str2;
    }
}
