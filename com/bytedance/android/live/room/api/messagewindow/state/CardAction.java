package com.bytedance.android.live.room.api.messagewindow.state;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CardAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CardAction[] $VALUES;
    public static final CardAction DESTROY;
    public static final CardAction DESTROY_WITHOUT_DESTROY;
    public static final CardAction HIDE;
    public static final CardAction REFRESH;

    public static EnumEntries<CardAction> getEntries() {
        return $ENTRIES;
    }

    public static CardAction[] values() {
        return (CardAction[]) $VALUES.clone();
    }

    static {
        CardAction cardAction = new CardAction("REFRESH", 0);
        REFRESH = cardAction;
        CardAction cardAction2 = new CardAction("HIDE", 1);
        HIDE = cardAction2;
        CardAction cardAction3 = new CardAction("DESTROY", 2);
        DESTROY = cardAction3;
        CardAction cardAction4 = new CardAction("DESTROY_WITHOUT_DESTROY", 3);
        DESTROY_WITHOUT_DESTROY = cardAction4;
        CardAction[] cardActionArr = {cardAction, cardAction2, cardAction3, cardAction4};
        $VALUES = cardActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cardActionArr);
    }

    public static CardAction valueOf(String str) {
        return (CardAction) Enum.valueOf(CardAction.class, str);
    }

    public CardAction(String str, int i) {
    }
}
