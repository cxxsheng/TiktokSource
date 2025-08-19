package com.bytedance.android.gamecp.business.orderdownload.order.multistrategy;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class TriggerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TriggerType[] $VALUES;
    public static final TriggerType GAME;
    public static final TriggerType ON_FOREGROUND;
    public static final TriggerType RES;
    public final String type;

    public static EnumEntries<TriggerType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static TriggerType[] values() {
        return (TriggerType[]) $VALUES.clone();
    }

    static {
        TriggerType triggerType = new TriggerType("GAME", 0, "game");
        GAME = triggerType;
        TriggerType triggerType2 = new TriggerType("RES", 1, "res");
        RES = triggerType2;
        TriggerType triggerType3 = new TriggerType("ON_FOREGROUND", 2, "onForeground");
        ON_FOREGROUND = triggerType3;
        TriggerType[] triggerTypeArr = {triggerType, triggerType2, triggerType3};
        $VALUES = triggerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(triggerTypeArr);
    }

    public static TriggerType valueOf(String str) {
        return (TriggerType) Enum.valueOf(TriggerType.class, str);
    }

    public TriggerType(String str, int i, String str2) {
        this.type = str2;
    }
}
