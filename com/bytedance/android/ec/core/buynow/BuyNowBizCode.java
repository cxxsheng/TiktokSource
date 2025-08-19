package com.bytedance.android.ec.core.buynow;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class BuyNowBizCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BuyNowBizCode[] $VALUES;
    public static final BuyNowBizCode BUY;
    public static final BuyNowBizCode CONTINUE_PAY;
    public static final BuyNowBizCode YATA_SKUBUY;
    public final String value;

    public static EnumEntries<BuyNowBizCode> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static BuyNowBizCode[] values() {
        return (BuyNowBizCode[]) $VALUES.clone();
    }

    static {
        BuyNowBizCode buyNowBizCode = new BuyNowBizCode("YATA_SKUBUY", 0, "yata_skubuy");
        YATA_SKUBUY = buyNowBizCode;
        BuyNowBizCode buyNowBizCode2 = new BuyNowBizCode("BUY", 1, "yata_buynow");
        BUY = buyNowBizCode2;
        BuyNowBizCode buyNowBizCode3 = new BuyNowBizCode("CONTINUE_PAY", 2, "yata_continue_pay");
        CONTINUE_PAY = buyNowBizCode3;
        BuyNowBizCode[] buyNowBizCodeArr = {buyNowBizCode, buyNowBizCode2, buyNowBizCode3};
        $VALUES = buyNowBizCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buyNowBizCodeArr);
    }

    public static BuyNowBizCode valueOf(String str) {
        return (BuyNowBizCode) Enum.valueOf(BuyNowBizCode.class, str);
    }

    public BuyNowBizCode(String str, int i, String str2) {
        this.value = str2;
    }
}
