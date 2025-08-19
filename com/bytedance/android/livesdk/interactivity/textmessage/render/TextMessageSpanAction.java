package com.bytedance.android.livesdk.interactivity.textmessage.render;

import X.InterfaceC1581150r8g;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class TextMessageSpanAction implements InterfaceC1581150r8g {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TextMessageSpanAction[] $VALUES;
    public static final TextMessageSpanAction CHAT_CONTENT;
    public static final TextMessageSpanAction INVITEE_NAME;
    public static final TextMessageSpanAction INVITOR_NAME;

    public static EnumEntries<TextMessageSpanAction> getEntries() {
        return $ENTRIES;
    }

    public static TextMessageSpanAction[] values() {
        return (TextMessageSpanAction[]) $VALUES.clone();
    }

    static {
        TextMessageSpanAction textMessageSpanAction = new TextMessageSpanAction("CHAT_CONTENT", 0);
        CHAT_CONTENT = textMessageSpanAction;
        TextMessageSpanAction textMessageSpanAction2 = new TextMessageSpanAction("INVITOR_NAME", 1);
        INVITOR_NAME = textMessageSpanAction2;
        TextMessageSpanAction textMessageSpanAction3 = new TextMessageSpanAction("INVITEE_NAME", 2);
        INVITEE_NAME = textMessageSpanAction3;
        TextMessageSpanAction[] textMessageSpanActionArr = {textMessageSpanAction, textMessageSpanAction2, textMessageSpanAction3};
        $VALUES = textMessageSpanActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(textMessageSpanActionArr);
    }

    public static TextMessageSpanAction valueOf(String str) {
        return (TextMessageSpanAction) Enum.valueOf(TextMessageSpanAction.class, str);
    }

    public TextMessageSpanAction(String str, int i) {
    }
}
