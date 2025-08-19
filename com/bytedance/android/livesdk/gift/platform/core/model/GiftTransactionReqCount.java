package com.bytedance.android.livesdk.gift.platform.core.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class GiftTransactionReqCount {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GiftTransactionReqCount[] $VALUES;
    public static final GiftTransactionReqCount TransactionBlock;
    public static final GiftTransactionReqCount TransactionNull;
    public final int value;

    public static EnumEntries<GiftTransactionReqCount> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static GiftTransactionReqCount[] values() {
        return (GiftTransactionReqCount[]) $VALUES.clone();
    }

    static {
        GiftTransactionReqCount giftTransactionReqCount = new GiftTransactionReqCount("TransactionBlock", 0, -1);
        TransactionBlock = giftTransactionReqCount;
        GiftTransactionReqCount giftTransactionReqCount2 = new GiftTransactionReqCount("TransactionNull", 1, -2);
        TransactionNull = giftTransactionReqCount2;
        GiftTransactionReqCount[] giftTransactionReqCountArr = {giftTransactionReqCount, giftTransactionReqCount2};
        $VALUES = giftTransactionReqCountArr;
        $ENTRIES = EnumEntriesKt.enumEntries(giftTransactionReqCountArr);
    }

    public static GiftTransactionReqCount valueOf(String str) {
        return (GiftTransactionReqCount) Enum.valueOf(GiftTransactionReqCount.class, str);
    }

    public GiftTransactionReqCount(String str, int i, int i2) {
        this.value = i2;
    }
}
