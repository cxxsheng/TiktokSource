package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class ReceiverUIType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReceiverUIType[] $VALUES;
    public static final ReceiverUIType AllMic = new ReceiverUIType("AllMic", 0);
    public static final ReceiverUIType MultiReceiver = new ReceiverUIType("MultiReceiver", 1);
    public static final ReceiverUIType SingleReceiver = new ReceiverUIType("SingleReceiver", 2);

    public static final /* synthetic */ ReceiverUIType[] $values() {
        return new ReceiverUIType[]{AllMic, MultiReceiver, SingleReceiver};
    }

    public static EnumEntries<ReceiverUIType> getEntries() {
        return $ENTRIES;
    }

    public static ReceiverUIType[] values() {
        return (ReceiverUIType[]) $VALUES.clone();
    }

    static {
        ReceiverUIType[] receiverUITypeArr$values = $values();
        $VALUES = receiverUITypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(receiverUITypeArr$values);
    }

    public static ReceiverUIType valueOf(String str) {
        return (ReceiverUIType) Enum.valueOf(ReceiverUIType.class, str);
    }

    public ReceiverUIType(String str, int i) {
    }
}
