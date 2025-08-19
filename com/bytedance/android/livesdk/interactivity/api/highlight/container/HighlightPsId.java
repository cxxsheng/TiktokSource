package com.bytedance.android.livesdk.interactivity.api.highlight.container;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class HighlightPsId {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HighlightPsId[] $VALUES;
    public static final HighlightPsId Announcement;
    public static final HighlightPsId PSHighlightPin;
    public static final HighlightPsId Pin;
    public final String desc;
    public final String key;

    public static EnumEntries<HighlightPsId> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static HighlightPsId[] values() {
        return (HighlightPsId[]) $VALUES.clone();
    }

    static {
        HighlightPsId highlightPsId = new HighlightPsId("Announcement", 0, "AnnouncementHighlightProcessor", "预告");
        Announcement = highlightPsId;
        HighlightPsId highlightPsId2 = new HighlightPsId("Pin", 1, "PinContainer", "贴纸置顶消息");
        Pin = highlightPsId2;
        HighlightPsId highlightPsId3 = new HighlightPsId("PSHighlightPin", 2, "PSHighlightPinContainer", "公屏强调区置顶消息");
        PSHighlightPin = highlightPsId3;
        HighlightPsId[] highlightPsIdArr = {highlightPsId, highlightPsId2, highlightPsId3};
        $VALUES = highlightPsIdArr;
        $ENTRIES = EnumEntriesKt.enumEntries(highlightPsIdArr);
    }

    public static HighlightPsId valueOf(String str) {
        return (HighlightPsId) Enum.valueOf(HighlightPsId.class, str);
    }

    public HighlightPsId(String str, int i, String str2, String str3) {
        this.key = str2;
        this.desc = str3;
    }
}
