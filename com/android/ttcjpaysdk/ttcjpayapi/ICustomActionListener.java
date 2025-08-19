package com.android.ttcjpaysdk.ttcjpayapi;

import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes51.dex */
public interface ICustomActionListener {
    void onAction(ActionType actionType, Map<String, String> map);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ActionType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ActionType[] $VALUES;
        public static final ActionType CASHIER_IMP = new ActionType("CASHIER_IMP", 0);
        public static final ActionType CASHIER_CONFIRM_CLICK = new ActionType("CASHIER_CONFIRM_CLICK", 1);

        public static final /* synthetic */ ActionType[] $values() {
            return new ActionType[]{CASHIER_IMP, CASHIER_CONFIRM_CLICK};
        }

        public static EnumEntries<ActionType> getEntries() {
            return $ENTRIES;
        }

        public static ActionType[] values() {
            return (ActionType[]) $VALUES.clone();
        }

        static {
            ActionType[] actionTypeArr$values = $values();
            $VALUES = actionTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(actionTypeArr$values);
        }

        public static ActionType valueOf(String str) {
            return (ActionType) Enum.valueOf(ActionType.class, str);
        }

        public ActionType(String str, int i) {
        }
    }
}
