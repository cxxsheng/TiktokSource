package com.bytedance.android.livesdk.gift.platform.core.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class SendGiftSourceValue {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SendGiftSourceValue[] $VALUES;
    public static final SendGiftSourceValue Comment;
    public static final SendGiftSourceValue FastGift;
    public static final SendGiftSourceValue GiftDialog;
    public static final SendGiftSourceValue Guide;
    public static final SendGiftSourceValue JsbPage;
    public static final SendGiftSourceValue MessageBoard;
    public static final SendGiftSourceValue RedPacketGiftGuide;
    public static final SendGiftSourceValue Schema;
    public static final SendGiftSourceValue UnKnow;
    public final int value;

    public static EnumEntries<SendGiftSourceValue> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SendGiftSourceValue[] values() {
        return (SendGiftSourceValue[]) $VALUES.clone();
    }

    static {
        SendGiftSourceValue sendGiftSourceValue = new SendGiftSourceValue("FastGift", 0, 1);
        FastGift = sendGiftSourceValue;
        SendGiftSourceValue sendGiftSourceValue2 = new SendGiftSourceValue("GiftDialog", 1, 2);
        GiftDialog = sendGiftSourceValue2;
        SendGiftSourceValue sendGiftSourceValue3 = new SendGiftSourceValue("Guide", 2, 3);
        Guide = sendGiftSourceValue3;
        SendGiftSourceValue sendGiftSourceValue4 = new SendGiftSourceValue("JsbPage", 3, 4);
        JsbPage = sendGiftSourceValue4;
        SendGiftSourceValue sendGiftSourceValue5 = new SendGiftSourceValue("RedPacketGiftGuide", 4, 5);
        RedPacketGiftGuide = sendGiftSourceValue5;
        SendGiftSourceValue sendGiftSourceValue6 = new SendGiftSourceValue("Schema", 5, 6);
        Schema = sendGiftSourceValue6;
        SendGiftSourceValue sendGiftSourceValue7 = new SendGiftSourceValue("Comment", 6, 7);
        Comment = sendGiftSourceValue7;
        SendGiftSourceValue sendGiftSourceValue8 = new SendGiftSourceValue("MessageBoard", 7, 8);
        MessageBoard = sendGiftSourceValue8;
        SendGiftSourceValue sendGiftSourceValue9 = new SendGiftSourceValue("UnKnow", 8, 0);
        UnKnow = sendGiftSourceValue9;
        SendGiftSourceValue[] sendGiftSourceValueArr = {sendGiftSourceValue, sendGiftSourceValue2, sendGiftSourceValue3, sendGiftSourceValue4, sendGiftSourceValue5, sendGiftSourceValue6, sendGiftSourceValue7, sendGiftSourceValue8, sendGiftSourceValue9};
        $VALUES = sendGiftSourceValueArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sendGiftSourceValueArr);
    }

    public static SendGiftSourceValue valueOf(String str) {
        return (SendGiftSourceValue) Enum.valueOf(SendGiftSourceValue.class, str);
    }

    public SendGiftSourceValue(String str, int i, int i2) {
        this.value = i2;
    }
}
