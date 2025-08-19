package com.bytedance.android.live.broadcast.preview.v2.component.comp.afterview.pre;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PreviewExitMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreviewExitMode[] $VALUES;
    public static final PreviewExitMode CLICK;
    public static final PreviewExitMode RIGHT_SLIDE;
    public final String value;

    public static EnumEntries<PreviewExitMode> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PreviewExitMode[] values() {
        return (PreviewExitMode[]) $VALUES.clone();
    }

    static {
        PreviewExitMode previewExitMode = new PreviewExitMode("CLICK", 0, "click");
        CLICK = previewExitMode;
        PreviewExitMode previewExitMode2 = new PreviewExitMode("RIGHT_SLIDE", 1, "right_slide");
        RIGHT_SLIDE = previewExitMode2;
        PreviewExitMode[] previewExitModeArr = {previewExitMode, previewExitMode2};
        $VALUES = previewExitModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(previewExitModeArr);
    }

    public static PreviewExitMode valueOf(String str) {
        return (PreviewExitMode) Enum.valueOf(PreviewExitMode.class, str);
    }

    public PreviewExitMode(String str, int i, String str2) {
        this.value = str2;
    }
}
