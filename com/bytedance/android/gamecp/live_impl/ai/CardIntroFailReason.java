package com.bytedance.android.gamecp.live_impl.ai;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class CardIntroFailReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CardIntroFailReason[] $VALUES;
    public static final CardIntroFailReason APP_INSTALLED;
    public static final CardIntroFailReason AUTO_INTRO_DISABLED;
    public static final CardIntroFailReason AUTO_INTRO_SPAN;
    public static final CardIntroFailReason CARD_SHOWING;
    public static final CardIntroFailReason MANUAL_INTRO_SPAN;
    public static final CardIntroFailReason NOT_INTRODUCING_MANUALLY;
    public static final CardIntroFailReason TIMES_LIMIT;
    public final String msg;

    public static EnumEntries<CardIntroFailReason> getEntries() {
        return $ENTRIES;
    }

    public final String getMsg() {
        return this.msg;
    }

    public static CardIntroFailReason[] values() {
        return (CardIntroFailReason[]) $VALUES.clone();
    }

    static {
        CardIntroFailReason cardIntroFailReason = new CardIntroFailReason("AUTO_INTRO_DISABLED", 0, "auto_intro_disabled");
        AUTO_INTRO_DISABLED = cardIntroFailReason;
        CardIntroFailReason cardIntroFailReason2 = new CardIntroFailReason("CARD_SHOWING", 1, "card_showing");
        CARD_SHOWING = cardIntroFailReason2;
        CardIntroFailReason cardIntroFailReason3 = new CardIntroFailReason("MANUAL_INTRO_SPAN", 2, "manual_intro_span");
        MANUAL_INTRO_SPAN = cardIntroFailReason3;
        CardIntroFailReason cardIntroFailReason4 = new CardIntroFailReason("AUTO_INTRO_SPAN", 3, "auto_intro_span");
        AUTO_INTRO_SPAN = cardIntroFailReason4;
        CardIntroFailReason cardIntroFailReason5 = new CardIntroFailReason("TIMES_LIMIT", 4, "times_limit");
        TIMES_LIMIT = cardIntroFailReason5;
        CardIntroFailReason cardIntroFailReason6 = new CardIntroFailReason("APP_INSTALLED", 5, "app_installed");
        APP_INSTALLED = cardIntroFailReason6;
        CardIntroFailReason cardIntroFailReason7 = new CardIntroFailReason("NOT_INTRODUCING_MANUALLY", 6, "not_introducing_manually");
        NOT_INTRODUCING_MANUALLY = cardIntroFailReason7;
        CardIntroFailReason[] cardIntroFailReasonArr = {cardIntroFailReason, cardIntroFailReason2, cardIntroFailReason3, cardIntroFailReason4, cardIntroFailReason5, cardIntroFailReason6, cardIntroFailReason7};
        $VALUES = cardIntroFailReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cardIntroFailReasonArr);
    }

    public static CardIntroFailReason valueOf(String str) {
        return (CardIntroFailReason) Enum.valueOf(CardIntroFailReason.class, str);
    }

    public CardIntroFailReason(String str, int i, String str2) {
        this.msg = str2;
    }
}
