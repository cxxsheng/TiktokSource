package com.bytedance.android.livesdk.interactivity.api.degrade.model.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class PortraitDanmakuFeatureLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PortraitDanmakuFeatureLevel[] $VALUES;
    public static final PortraitDanmakuFeatureLevel LEVEL_DEFAULT;
    public static final PortraitDanmakuFeatureLevel LEVEL_ONE;
    public final int level;

    public static EnumEntries<PortraitDanmakuFeatureLevel> getEntries() {
        return $ENTRIES;
    }

    public final int getLevel() {
        return this.level;
    }

    public static PortraitDanmakuFeatureLevel[] values() {
        return (PortraitDanmakuFeatureLevel[]) $VALUES.clone();
    }

    static {
        PortraitDanmakuFeatureLevel portraitDanmakuFeatureLevel = new PortraitDanmakuFeatureLevel("LEVEL_DEFAULT", 0, 0);
        LEVEL_DEFAULT = portraitDanmakuFeatureLevel;
        PortraitDanmakuFeatureLevel portraitDanmakuFeatureLevel2 = new PortraitDanmakuFeatureLevel("LEVEL_ONE", 1, 100);
        LEVEL_ONE = portraitDanmakuFeatureLevel2;
        PortraitDanmakuFeatureLevel[] portraitDanmakuFeatureLevelArr = {portraitDanmakuFeatureLevel, portraitDanmakuFeatureLevel2};
        $VALUES = portraitDanmakuFeatureLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(portraitDanmakuFeatureLevelArr);
    }

    public static PortraitDanmakuFeatureLevel valueOf(String str) {
        return (PortraitDanmakuFeatureLevel) Enum.valueOf(PortraitDanmakuFeatureLevel.class, str);
    }

    public PortraitDanmakuFeatureLevel(String str, int i, int i2) {
        this.level = i2;
    }
}
