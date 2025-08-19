package com.bytedance.android.live.liveinteract.plantform.dynamicframe.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class SubtitleUpdateType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SubtitleUpdateType[] $VALUES;
    public static final SubtitleUpdateType OPEN_SUBTITLE_SETTING_PANEL;
    public static final SubtitleUpdateType UNKNOWN;

    public static EnumEntries<SubtitleUpdateType> getEntries() {
        return $ENTRIES;
    }

    public static SubtitleUpdateType[] values() {
        return (SubtitleUpdateType[]) $VALUES.clone();
    }

    static {
        SubtitleUpdateType subtitleUpdateType = new SubtitleUpdateType("UNKNOWN", 0);
        UNKNOWN = subtitleUpdateType;
        SubtitleUpdateType subtitleUpdateType2 = new SubtitleUpdateType("OPEN_SUBTITLE_SETTING_PANEL", 1);
        OPEN_SUBTITLE_SETTING_PANEL = subtitleUpdateType2;
        SubtitleUpdateType[] subtitleUpdateTypeArr = {subtitleUpdateType, subtitleUpdateType2};
        $VALUES = subtitleUpdateTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(subtitleUpdateTypeArr);
    }

    public static SubtitleUpdateType valueOf(String str) {
        return (SubtitleUpdateType) Enum.valueOf(SubtitleUpdateType.class, str);
    }

    public SubtitleUpdateType(String str, int i) {
    }
}
