package com.bytedance.android.ec.common.impl.entranceinfo.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class EntranceInfoWriteAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntranceInfoWriteAction[] $VALUES;
    public static final EntranceInfoWriteAction CHANGE;
    public static final EntranceInfoWriteAction PUT;
    public static final EntranceInfoWriteAction REMOVE;
    public final int value;

    public static EnumEntries<EntranceInfoWriteAction> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static EntranceInfoWriteAction[] values() {
        return (EntranceInfoWriteAction[]) $VALUES.clone();
    }

    static {
        EntranceInfoWriteAction entranceInfoWriteAction = new EntranceInfoWriteAction("PUT", 0, 1);
        PUT = entranceInfoWriteAction;
        EntranceInfoWriteAction entranceInfoWriteAction2 = new EntranceInfoWriteAction("REMOVE", 1, 2);
        REMOVE = entranceInfoWriteAction2;
        EntranceInfoWriteAction entranceInfoWriteAction3 = new EntranceInfoWriteAction("CHANGE", 2, 3);
        CHANGE = entranceInfoWriteAction3;
        EntranceInfoWriteAction[] entranceInfoWriteActionArr = {entranceInfoWriteAction, entranceInfoWriteAction2, entranceInfoWriteAction3};
        $VALUES = entranceInfoWriteActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entranceInfoWriteActionArr);
    }

    public static EntranceInfoWriteAction valueOf(String str) {
        return (EntranceInfoWriteAction) Enum.valueOf(EntranceInfoWriteAction.class, str);
    }

    public EntranceInfoWriteAction(String str, int i, int i2) {
        this.value = i2;
    }
}
