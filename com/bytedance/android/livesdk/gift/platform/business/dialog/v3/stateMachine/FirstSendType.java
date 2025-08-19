package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class FirstSendType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FirstSendType[] $VALUES;
    public static final FirstSendType FALSE = new FirstSendType("FALSE", 0);
    public static final FirstSendType NORMAL_DIALOG = new FirstSendType("NORMAL_DIALOG", 1);
    public static final FirstSendType INCREASE_CARD_DIALOG = new FirstSendType("INCREASE_CARD_DIALOG", 2);

    public static final /* synthetic */ FirstSendType[] $values() {
        return new FirstSendType[]{FALSE, NORMAL_DIALOG, INCREASE_CARD_DIALOG};
    }

    public static EnumEntries<FirstSendType> getEntries() {
        return $ENTRIES;
    }

    public static FirstSendType[] values() {
        return (FirstSendType[]) $VALUES.clone();
    }

    static {
        FirstSendType[] firstSendTypeArr$values = $values();
        $VALUES = firstSendTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(firstSendTypeArr$values);
    }

    public static FirstSendType valueOf(String str) {
        return (FirstSendType) Enum.valueOf(FirstSendType.class, str);
    }

    public FirstSendType(String str, int i) {
    }
}
