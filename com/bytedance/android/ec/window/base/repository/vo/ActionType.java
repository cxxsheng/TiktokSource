package com.bytedance.android.ec.window.base.repository.vo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActionType[] $VALUES;
    public static final ActionType OPEN_SCHEMA;
    public static final ActionType TOAST;
    public final int type;

    public static EnumEntries<ActionType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ActionType[] values() {
        return (ActionType[]) $VALUES.clone();
    }

    static {
        ActionType actionType = new ActionType("OPEN_SCHEMA", 0, 1);
        OPEN_SCHEMA = actionType;
        ActionType actionType2 = new ActionType("TOAST", 1, 2);
        TOAST = actionType2;
        ActionType[] actionTypeArr = {actionType, actionType2};
        $VALUES = actionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionTypeArr);
    }

    public static ActionType valueOf(String str) {
        return (ActionType) Enum.valueOf(ActionType.class, str);
    }

    public ActionType(String str, int i, int i2) {
        this.type = i2;
    }
}
