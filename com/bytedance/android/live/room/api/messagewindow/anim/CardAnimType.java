package com.bytedance.android.live.room.api.messagewindow.anim;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class CardAnimType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CardAnimType[] $VALUES;
    public static final CardAnimType ENTER;
    public static final CardAnimType EXIT;
    public static final CardAnimType UPDATE;

    public static EnumEntries<CardAnimType> getEntries() {
        return $ENTRIES;
    }

    public static CardAnimType[] values() {
        return (CardAnimType[]) $VALUES.clone();
    }

    static {
        CardAnimType cardAnimType = new CardAnimType("ENTER", 0);
        ENTER = cardAnimType;
        CardAnimType cardAnimType2 = new CardAnimType("UPDATE", 1);
        UPDATE = cardAnimType2;
        CardAnimType cardAnimType3 = new CardAnimType("EXIT", 2);
        EXIT = cardAnimType3;
        CardAnimType[] cardAnimTypeArr = {cardAnimType, cardAnimType2, cardAnimType3};
        $VALUES = cardAnimTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cardAnimTypeArr);
    }

    public static CardAnimType valueOf(String str) {
        return (CardAnimType) Enum.valueOf(CardAnimType.class, str);
    }

    public CardAnimType(String str, int i) {
    }
}
