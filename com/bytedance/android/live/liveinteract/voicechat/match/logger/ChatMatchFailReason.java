package com.bytedance.android.live.liveinteract.voicechat.match.logger;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class ChatMatchFailReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChatMatchFailReason[] $VALUES;
    public static final ChatMatchFailReason CANCEL;
    public static final ChatMatchFailReason NO_MATCH;
    public static final ChatMatchFailReason OCCUPATION;
    public static final ChatMatchFailReason REQUEST_FAIL;
    public final String value;

    public static EnumEntries<ChatMatchFailReason> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ChatMatchFailReason[] values() {
        return (ChatMatchFailReason[]) $VALUES.clone();
    }

    static {
        ChatMatchFailReason chatMatchFailReason = new ChatMatchFailReason("OCCUPATION", 0, "occupation");
        OCCUPATION = chatMatchFailReason;
        ChatMatchFailReason chatMatchFailReason2 = new ChatMatchFailReason("CANCEL", 1, "cancel");
        CANCEL = chatMatchFailReason2;
        ChatMatchFailReason chatMatchFailReason3 = new ChatMatchFailReason("NO_MATCH", 2, "no_match");
        NO_MATCH = chatMatchFailReason3;
        ChatMatchFailReason chatMatchFailReason4 = new ChatMatchFailReason("REQUEST_FAIL", 3, "request_fail");
        REQUEST_FAIL = chatMatchFailReason4;
        ChatMatchFailReason[] chatMatchFailReasonArr = {chatMatchFailReason, chatMatchFailReason2, chatMatchFailReason3, chatMatchFailReason4};
        $VALUES = chatMatchFailReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(chatMatchFailReasonArr);
    }

    public static ChatMatchFailReason valueOf(String str) {
        return (ChatMatchFailReason) Enum.valueOf(ChatMatchFailReason.class, str);
    }

    public ChatMatchFailReason(String str, int i, String str2) {
        this.value = str2;
    }
}
