package com.bytedance.android.ec.core.monitor.listener;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class BuyNowNextPage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BuyNowNextPage[] $VALUES;
    public static final BuyNowNextPage AUCTION_PRODUCT;
    public static final BuyNowNextPage MEMBER_SAMPLE_APPLY;
    public static final BuyNowNextPage SCARCE_BUY;
    public static final BuyNowNextPage THIRD_PARTY;
    public static final BuyNowNextPage VIRTUAL;
    public final String value;

    public static EnumEntries<BuyNowNextPage> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static BuyNowNextPage[] values() {
        return (BuyNowNextPage[]) $VALUES.clone();
    }

    static {
        BuyNowNextPage buyNowNextPage = new BuyNowNextPage("THIRD_PARTY", 0, "third_party");
        THIRD_PARTY = buyNowNextPage;
        BuyNowNextPage buyNowNextPage2 = new BuyNowNextPage("VIRTUAL", 1, "virtual");
        VIRTUAL = buyNowNextPage2;
        BuyNowNextPage buyNowNextPage3 = new BuyNowNextPage("SCARCE_BUY", 2, "scarce_buy");
        SCARCE_BUY = buyNowNextPage3;
        BuyNowNextPage buyNowNextPage4 = new BuyNowNextPage("MEMBER_SAMPLE_APPLY", 3, "member_sample_apply");
        MEMBER_SAMPLE_APPLY = buyNowNextPage4;
        BuyNowNextPage buyNowNextPage5 = new BuyNowNextPage("AUCTION_PRODUCT", 4, "auction_product");
        AUCTION_PRODUCT = buyNowNextPage5;
        BuyNowNextPage[] buyNowNextPageArr = {buyNowNextPage, buyNowNextPage2, buyNowNextPage3, buyNowNextPage4, buyNowNextPage5};
        $VALUES = buyNowNextPageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(buyNowNextPageArr);
    }

    public static BuyNowNextPage valueOf(String str) {
        return (BuyNowNextPage) Enum.valueOf(BuyNowNextPage.class, str);
    }

    public BuyNowNextPage(String str, int i, String str2) {
        this.value = str2;
    }
}
