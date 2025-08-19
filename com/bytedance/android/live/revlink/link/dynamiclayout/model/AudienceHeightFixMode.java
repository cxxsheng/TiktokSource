package com.bytedance.android.live.revlink.link.dynamiclayout.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AudienceHeightFixMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AudienceHeightFixMode[] $VALUES;
    public static final AudienceHeightFixMode OriginContainerHeight;
    public static final AudienceHeightFixMode RationTransformHeight;

    public static EnumEntries<AudienceHeightFixMode> getEntries() {
        return $ENTRIES;
    }

    public static AudienceHeightFixMode[] values() {
        return (AudienceHeightFixMode[]) $VALUES.clone();
    }

    static {
        AudienceHeightFixMode audienceHeightFixMode = new AudienceHeightFixMode("OriginContainerHeight", 0);
        OriginContainerHeight = audienceHeightFixMode;
        AudienceHeightFixMode audienceHeightFixMode2 = new AudienceHeightFixMode("RationTransformHeight", 1);
        RationTransformHeight = audienceHeightFixMode2;
        AudienceHeightFixMode[] audienceHeightFixModeArr = {audienceHeightFixMode, audienceHeightFixMode2};
        $VALUES = audienceHeightFixModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(audienceHeightFixModeArr);
    }

    public static AudienceHeightFixMode valueOf(String str) {
        return (AudienceHeightFixMode) Enum.valueOf(AudienceHeightFixMode.class, str);
    }

    public AudienceHeightFixMode(String str, int i) {
    }
}
