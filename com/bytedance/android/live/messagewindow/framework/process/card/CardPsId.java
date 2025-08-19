package com.bytedance.android.live.messagewindow.framework.process.card;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class CardPsId {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CardPsId[] $VALUES;
    public static final CardPsId AttachContainer;
    public static final CardPsId CardStart;
    public static final CardPsId DetachContainer;
    public static final CardPsId DismissDebounce;
    public static final CardPsId HideCard;
    public static final CardPsId InterceptShow;
    public static final CardPsId LogCardRecordsPs;
    public static final CardPsId MarkEnd;
    public static final CardPsId NotifyCardShow;
    public static final CardPsId Pk;
    public static final CardPsId PrepareAbility;
    public static final CardPsId ShowDebounce;
    public static final CardPsId SuspendCard;
    public static final CardPsId SuspendDebounce;
    public static final CardPsId TransitionAnim;

    public static EnumEntries<CardPsId> getEntries() {
        return $ENTRIES;
    }

    public static CardPsId[] values() {
        return (CardPsId[]) $VALUES.clone();
    }

    static {
        CardPsId cardPsId = new CardPsId("ShowDebounce", 0);
        ShowDebounce = cardPsId;
        CardPsId cardPsId2 = new CardPsId("PrepareAbility", 1);
        PrepareAbility = cardPsId2;
        CardPsId cardPsId3 = new CardPsId("InterceptShow", 2);
        InterceptShow = cardPsId3;
        CardPsId cardPsId4 = new CardPsId("Pk", 3);
        Pk = cardPsId4;
        CardPsId cardPsId5 = new CardPsId("CardStart", 4);
        CardStart = cardPsId5;
        CardPsId cardPsId6 = new CardPsId("AttachContainer", 5);
        AttachContainer = cardPsId6;
        CardPsId cardPsId7 = new CardPsId("TransitionAnim", 6);
        TransitionAnim = cardPsId7;
        CardPsId cardPsId8 = new CardPsId("MarkEnd", 7);
        MarkEnd = cardPsId8;
        CardPsId cardPsId9 = new CardPsId("DismissDebounce", 8);
        DismissDebounce = cardPsId9;
        CardPsId cardPsId10 = new CardPsId("DetachContainer", 9);
        DetachContainer = cardPsId10;
        CardPsId cardPsId11 = new CardPsId("SuspendDebounce", 10);
        SuspendDebounce = cardPsId11;
        CardPsId cardPsId12 = new CardPsId("HideCard", 11);
        HideCard = cardPsId12;
        CardPsId cardPsId13 = new CardPsId("NotifyCardShow", 12);
        NotifyCardShow = cardPsId13;
        CardPsId cardPsId14 = new CardPsId("SuspendCard", 13);
        SuspendCard = cardPsId14;
        CardPsId cardPsId15 = new CardPsId("LogCardRecordsPs", 14);
        LogCardRecordsPs = cardPsId15;
        CardPsId[] cardPsIdArr = {cardPsId, cardPsId2, cardPsId3, cardPsId4, cardPsId5, cardPsId6, cardPsId7, cardPsId8, cardPsId9, cardPsId10, cardPsId11, cardPsId12, cardPsId13, cardPsId14, cardPsId15};
        $VALUES = cardPsIdArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cardPsIdArr);
    }

    public static CardPsId valueOf(String str) {
        return (CardPsId) Enum.valueOf(CardPsId.class, str);
    }

    public CardPsId(String str, int i) {
    }
}
