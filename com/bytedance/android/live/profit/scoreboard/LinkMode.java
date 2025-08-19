package com.bytedance.android.live.profit.scoreboard;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class LinkMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LinkMode[] $VALUES;
    public static final LinkMode SINGlE;
    public static final LinkMode TWIN;
    public static final LinkMode UN_KNOW;

    public static EnumEntries<LinkMode> getEntries() {
        return $ENTRIES;
    }

    public static LinkMode[] values() {
        return (LinkMode[]) $VALUES.clone();
    }

    static {
        LinkMode linkMode = new LinkMode("UN_KNOW", 0);
        UN_KNOW = linkMode;
        LinkMode linkMode2 = new LinkMode("SINGlE", 1);
        SINGlE = linkMode2;
        LinkMode linkMode3 = new LinkMode("TWIN", 2);
        TWIN = linkMode3;
        LinkMode[] linkModeArr = {linkMode, linkMode2, linkMode3};
        $VALUES = linkModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(linkModeArr);
    }

    public static LinkMode valueOf(String str) {
        return (LinkMode) Enum.valueOf(LinkMode.class, str);
    }

    public LinkMode(String str, int i) {
    }
}
