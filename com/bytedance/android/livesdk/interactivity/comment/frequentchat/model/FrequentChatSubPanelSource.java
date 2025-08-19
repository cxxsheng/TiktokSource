package com.bytedance.android.livesdk.interactivity.comment.frequentchat.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class FrequentChatSubPanelSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FrequentChatSubPanelSource[] $VALUES;
    public static final FrequentChatSubPanelSource ADD;
    public static final FrequentChatSubPanelSource EDIT;

    public static EnumEntries<FrequentChatSubPanelSource> getEntries() {
        return $ENTRIES;
    }

    public static FrequentChatSubPanelSource[] values() {
        return (FrequentChatSubPanelSource[]) $VALUES.clone();
    }

    static {
        FrequentChatSubPanelSource frequentChatSubPanelSource = new FrequentChatSubPanelSource("ADD", 0);
        ADD = frequentChatSubPanelSource;
        FrequentChatSubPanelSource frequentChatSubPanelSource2 = new FrequentChatSubPanelSource("EDIT", 1);
        EDIT = frequentChatSubPanelSource2;
        FrequentChatSubPanelSource[] frequentChatSubPanelSourceArr = {frequentChatSubPanelSource, frequentChatSubPanelSource2};
        $VALUES = frequentChatSubPanelSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(frequentChatSubPanelSourceArr);
    }

    public static FrequentChatSubPanelSource valueOf(String str) {
        return (FrequentChatSubPanelSource) Enum.valueOf(FrequentChatSubPanelSource.class, str);
    }

    public FrequentChatSubPanelSource(String str, int i) {
    }
}
