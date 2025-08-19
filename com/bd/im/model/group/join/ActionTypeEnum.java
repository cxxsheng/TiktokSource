package com.bd.im.model.group.join;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ActionTypeEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActionTypeEnum[] $VALUES;
    public static final ActionTypeEnum CREATE_GROUP;
    public static final ActionTypeEnum JOIN_GROUP;
    public static final ActionTypeEnum SCHEMA;
    public final int value;

    public static EnumEntries<ActionTypeEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ActionTypeEnum[] values() {
        return (ActionTypeEnum[]) $VALUES.clone();
    }

    static {
        ActionTypeEnum actionTypeEnum = new ActionTypeEnum("JOIN_GROUP", 0, 0);
        JOIN_GROUP = actionTypeEnum;
        ActionTypeEnum actionTypeEnum2 = new ActionTypeEnum("SCHEMA", 1, 1);
        SCHEMA = actionTypeEnum2;
        ActionTypeEnum actionTypeEnum3 = new ActionTypeEnum("CREATE_GROUP", 2, 2);
        CREATE_GROUP = actionTypeEnum3;
        ActionTypeEnum[] actionTypeEnumArr = {actionTypeEnum, actionTypeEnum2, actionTypeEnum3};
        $VALUES = actionTypeEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionTypeEnumArr);
    }

    public static ActionTypeEnum valueOf(String str) {
        return (ActionTypeEnum) Enum.valueOf(ActionTypeEnum.class, str);
    }

    public ActionTypeEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
