package com.bytedance.android.live.revlink.link.dynamiclayout.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AnchorHeightFixMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnchorHeightFixMode[] $VALUES;
    public static final AnchorHeightFixMode OriginContainerHeight;
    public static final AnchorHeightFixMode PreviewHeight;
    public static final AnchorHeightFixMode RationTransformHeight;

    public static EnumEntries<AnchorHeightFixMode> getEntries() {
        return $ENTRIES;
    }

    public static AnchorHeightFixMode[] values() {
        return (AnchorHeightFixMode[]) $VALUES.clone();
    }

    static {
        AnchorHeightFixMode anchorHeightFixMode = new AnchorHeightFixMode("OriginContainerHeight", 0);
        OriginContainerHeight = anchorHeightFixMode;
        AnchorHeightFixMode anchorHeightFixMode2 = new AnchorHeightFixMode("RationTransformHeight", 1);
        RationTransformHeight = anchorHeightFixMode2;
        AnchorHeightFixMode anchorHeightFixMode3 = new AnchorHeightFixMode("PreviewHeight", 2);
        PreviewHeight = anchorHeightFixMode3;
        AnchorHeightFixMode[] anchorHeightFixModeArr = {anchorHeightFixMode, anchorHeightFixMode2, anchorHeightFixMode3};
        $VALUES = anchorHeightFixModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(anchorHeightFixModeArr);
    }

    public static AnchorHeightFixMode valueOf(String str) {
        return (AnchorHeightFixMode) Enum.valueOf(AnchorHeightFixMode.class, str);
    }

    public AnchorHeightFixMode(String str, int i) {
    }
}
