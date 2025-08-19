package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class CardType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CardType[] $VALUES;
    public static final CardType Buff;
    public static final CardType DIY;
    public static final CardType None;

    public static EnumEntries<CardType> getEntries() {
        return $ENTRIES;
    }

    public static CardType[] values() {
        return (CardType[]) $VALUES.clone();
    }

    static {
        CardType cardType = new CardType("None", 0);
        None = cardType;
        CardType cardType2 = new CardType("DIY", 1);
        DIY = cardType2;
        CardType cardType3 = new CardType("Buff", 2);
        Buff = cardType3;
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
