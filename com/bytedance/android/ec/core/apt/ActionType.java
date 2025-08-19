package com.bytedance.android.ec.core.apt;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class ActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActionType[] $VALUES;
    public static final ActionType ClickProduct;
    public static final ActionType Empty;
    public static final ActionType EnterPage;
    public static final ActionType NetWork;

    public static EnumEntries<ActionType> getEntries() {
        return $ENTRIES;
    }

    @Override // java.lang.Enum
    public String toString() {
        return name();
    }

    public static ActionType[] values() {
        return (ActionType[]) $VALUES.clone();
    }

    static {
        ActionType actionType = new ActionType("Empty", 0);
        Empty = actionType;
        ActionType actionType2 = new ActionType("EnterPage", 1);
        EnterPage = actionType2;
        ActionType actionType3 = new ActionType("NetWork", 2);
        NetWork = actionType3;
        ActionType actionType4 = new ActionType("ClickProduct", 3);
        ClickProduct = actionType4;
        ActionType[] actionTypeArr = {actionType, actionType2, actionType3, actionType4};
        $VALUES = actionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionTypeArr);
    }

    public static ActionType valueOf(String str) {
        return (ActionType) Enum.valueOf(ActionType.class, str);
    }

    public ActionType(String str, int i) {
    }
}
