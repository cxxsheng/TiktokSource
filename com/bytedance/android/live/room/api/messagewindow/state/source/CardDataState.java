package com.bytedance.android.live.room.api.messagewindow.state.source;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CardDataState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CardDataState[] $VALUES;
    public static final CardDataState INIT;
    public static final CardDataState SHOW;

    public static EnumEntries<CardDataState> getEntries() {
        return $ENTRIES;
    }

    public static CardDataState[] values() {
        return (CardDataState[]) $VALUES.clone();
    }

    static {
        CardDataState cardDataState = new CardDataState("INIT", 0);
        INIT = cardDataState;
        CardDataState cardDataState2 = new CardDataState("SHOW", 1);
        SHOW = cardDataState2;
        CardDataState[] cardDataStateArr = {cardDataState, cardDataState2};
        $VALUES = cardDataStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cardDataStateArr);
    }

    public static CardDataState valueOf(String str) {
        return (CardDataState) Enum.valueOf(CardDataState.class, str);
    }

    public CardDataState(String str, int i) {
    }
}
