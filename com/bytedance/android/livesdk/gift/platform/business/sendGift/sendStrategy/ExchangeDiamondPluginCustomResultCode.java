package com.bytedance.android.livesdk.gift.platform.business.sendGift.sendStrategy;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class ExchangeDiamondPluginCustomResultCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExchangeDiamondPluginCustomResultCode[] $VALUES;
    public static final ExchangeDiamondPluginCustomResultCode ExchangeCancel;
    public static final ExchangeDiamondPluginCustomResultCode ExchangeFailed;
    public static final ExchangeDiamondPluginCustomResultCode SendGiftSuccess;
    public final int value;

    public static EnumEntries<ExchangeDiamondPluginCustomResultCode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ExchangeDiamondPluginCustomResultCode[] values() {
        return (ExchangeDiamondPluginCustomResultCode[]) $VALUES.clone();
    }

    static {
        ExchangeDiamondPluginCustomResultCode exchangeDiamondPluginCustomResultCode = new ExchangeDiamondPluginCustomResultCode("SendGiftSuccess", 0, 1);
        SendGiftSuccess = exchangeDiamondPluginCustomResultCode;
        ExchangeDiamondPluginCustomResultCode exchangeDiamondPluginCustomResultCode2 = new ExchangeDiamondPluginCustomResultCode("ExchangeCancel", 1, 2);
        ExchangeCancel = exchangeDiamondPluginCustomResultCode2;
        ExchangeDiamondPluginCustomResultCode exchangeDiamondPluginCustomResultCode3 = new ExchangeDiamondPluginCustomResultCode("ExchangeFailed", 2, 3);
        ExchangeFailed = exchangeDiamondPluginCustomResultCode3;
        ExchangeDiamondPluginCustomResultCode[] exchangeDiamondPluginCustomResultCodeArr = {exchangeDiamondPluginCustomResultCode, exchangeDiamondPluginCustomResultCode2, exchangeDiamondPluginCustomResultCode3};
        $VALUES = exchangeDiamondPluginCustomResultCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(exchangeDiamondPluginCustomResultCodeArr);
    }

    public static ExchangeDiamondPluginCustomResultCode valueOf(String str) {
        return (ExchangeDiamondPluginCustomResultCode) Enum.valueOf(ExchangeDiamondPluginCustomResultCode.class, str);
    }

    public ExchangeDiamondPluginCustomResultCode(String str, int i, int i2) {
        this.value = i2;
    }
}
