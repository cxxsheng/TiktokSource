package com.bytedance.android.ec.adapter.api.handler.viewinterface;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class ECExternalViewGroupAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECExternalViewGroupAction[] $VALUES;
    public static final ECExternalViewGroupAction Add = new ECExternalViewGroupAction("Add", 0);
    public static final ECExternalViewGroupAction Remove = new ECExternalViewGroupAction("Remove", 1);

    public static final /* synthetic */ ECExternalViewGroupAction[] $values() {
        return new ECExternalViewGroupAction[]{Add, Remove};
    }

    public static EnumEntries<ECExternalViewGroupAction> getEntries() {
        return $ENTRIES;
    }

    public static ECExternalViewGroupAction[] values() {
        return (ECExternalViewGroupAction[]) $VALUES.clone();
    }

    static {
        ECExternalViewGroupAction[] eCExternalViewGroupActionArr$values = $values();
        $VALUES = eCExternalViewGroupActionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(eCExternalViewGroupActionArr$values);
    }

    public static ECExternalViewGroupAction valueOf(String str) {
        return (ECExternalViewGroupAction) Enum.valueOf(ECExternalViewGroupAction.class, str);
    }

    public ECExternalViewGroupAction(String str, int i) {
    }
}
