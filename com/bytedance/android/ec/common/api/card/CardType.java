package com.bytedance.android.ec.common.api.card;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class CardType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CardType[] $VALUES;
    public static final CardType COUPON_CARD;
    public static final CardType EXPLAIN_CARD;
    public static final CardType RELATED_CARD;

    public static EnumEntries<CardType> getEntries() {
        return $ENTRIES;
    }

    public static CardType[] values() {
        return (CardType[]) $VALUES.clone();
    }

    static {
        CardType cardType = new CardType("EXPLAIN_CARD", 0);
        EXPLAIN_CARD = cardType;
        CardType cardType2 = new CardType("COUPON_CARD", 1);
        COUPON_CARD = cardType2;
        CardType cardType3 = new CardType("RELATED_CARD", 2);
        RELATED_CARD = cardType3;
        CardType[] cardTypeArr = {cardType, cardType2, cardType3};
        $VALUES = cardTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cardTypeArr);
    }

    public static CardType valueOf(String str) {
        return (CardType) Enum.valueOf(CardType.class, str);
    }

    public CardType(String str, int i) {
    }
}
