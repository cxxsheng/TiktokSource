package com.bytedance.android.live.recharge.exchange.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class AutoExchangeStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AutoExchangeStatus[] $VALUES;
    public static final AutoExchangeStatus Closed;
    public static final AutoExchangeStatus Open;
    public static final AutoExchangeStatus UnKnown;
    public static final AutoExchangeStatus UnSync;
    public final int value;

    public static EnumEntries<AutoExchangeStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AutoExchangeStatus[] values() {
        return (AutoExchangeStatus[]) $VALUES.clone();
    }

    static {
        AutoExchangeStatus autoExchangeStatus = new AutoExchangeStatus("UnKnown", 0, -1);
        UnKnown = autoExchangeStatus;
        AutoExchangeStatus autoExchangeStatus2 = new AutoExchangeStatus("UnSync", 1, 0);
        UnSync = autoExchangeStatus2;
        AutoExchangeStatus autoExchangeStatus3 = new AutoExchangeStatus("Closed", 2, 1);
        Closed = autoExchangeStatus3;
        AutoExchangeStatus autoExchangeStatus4 = new AutoExchangeStatus("Open", 3, 2);
        Open = autoExchangeStatus4;
        AutoExchangeStatus[] autoExchangeStatusArr = {autoExchangeStatus, autoExchangeStatus2, autoExchangeStatus3, autoExchangeStatus4};
        $VALUES = autoExchangeStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(autoExchangeStatusArr);
    }

    public static AutoExchangeStatus valueOf(String str) {
        return (AutoExchangeStatus) Enum.valueOf(AutoExchangeStatus.class, str);
    }

    public AutoExchangeStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
