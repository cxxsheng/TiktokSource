package com.bytedance.android.livesdk.gift.platform.core.model;

import X.C1646110spS;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class ReceiverType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReceiverType[] $VALUES;
    public static final ReceiverType AllMic;
    public static final ReceiverType Anchor;
    public static final ReceiverType Audience;
    public static final C1646110spS Companion;
    public static final ReceiverType GroupLive;
    public static final ReceiverType Guest;
    public static final ReceiverType MicTeamAnchor;
    public static final ReceiverType OtherAnchor;
    public final int value;

    public static EnumEntries<ReceiverType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ReceiverType[] values() {
        return (ReceiverType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0spS] */
    static {
        ReceiverType receiverType = new ReceiverType("Audience", 0, 1);
        Audience = receiverType;
        ReceiverType receiverType2 = new ReceiverType("Anchor", 1, 2);
        Anchor = receiverType2;
        ReceiverType receiverType3 = new ReceiverType("OtherAnchor", 2, 3);
        OtherAnchor = receiverType3;
        ReceiverType receiverType4 = new ReceiverType("Guest", 3, 4);
        Guest = receiverType4;
        ReceiverType receiverType5 = new ReceiverType("MicTeamAnchor", 4, 5);
        MicTeamAnchor = receiverType5;
        ReceiverType receiverType6 = new ReceiverType("AllMic", 5, 6);
        AllMic = receiverType6;
        ReceiverType receiverType7 = new ReceiverType("GroupLive", 6, 7);
        GroupLive = receiverType7;
        ReceiverType[] receiverTypeArr = {receiverType, receiverType2, receiverType3, receiverType4, receiverType5, receiverType6, receiverType7};
        $VALUES = receiverTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(receiverTypeArr);
        Companion = new Object() { // from class: X.0spS
        };
    }

    public static ReceiverType valueOf(String str) {
        return (ReceiverType) Enum.valueOf(ReceiverType.class, str);
    }

    public ReceiverType(String str, int i, int i2) {
        this.value = i2;
    }
}
