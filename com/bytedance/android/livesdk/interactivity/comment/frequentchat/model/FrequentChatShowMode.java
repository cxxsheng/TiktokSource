package com.bytedance.android.livesdk.interactivity.comment.frequentchat.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class FrequentChatShowMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FrequentChatShowMode[] $VALUES;
    public static final FrequentChatShowMode EDIT;
    public static final FrequentChatShowMode READ;
    public static final FrequentChatShowMode SORT;

    public static EnumEntries<FrequentChatShowMode> getEntries() {
        return $ENTRIES;
    }

    public static FrequentChatShowMode[] values() {
        return (FrequentChatShowMode[]) $VALUES.clone();
    }

    static {
        FrequentChatShowMode frequentChatShowMode = new FrequentChatShowMode("READ", 0);
        READ = frequentChatShowMode;
        FrequentChatShowMode frequentChatShowMode2 = new FrequentChatShowMode("EDIT", 1);
        EDIT = frequentChatShowMode2;
        FrequentChatShowMode frequentChatShowMode3 = new FrequentChatShowMode("SORT", 2);
        SORT = frequentChatShowMode3;
        FrequentChatShowMode[] frequentChatShowModeArr = {frequentChatShowMode, frequentChatShowMode2, frequentChatShowMode3};
        $VALUES = frequentChatShowModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(frequentChatShowModeArr);
    }

    public static FrequentChatShowMode valueOf(String str) {
        return (FrequentChatShowMode) Enum.valueOf(FrequentChatShowMode.class, str);
    }

    public FrequentChatShowMode(String str, int i) {
    }
}
