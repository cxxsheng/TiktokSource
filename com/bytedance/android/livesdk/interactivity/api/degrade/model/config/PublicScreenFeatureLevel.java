package com.bytedance.android.livesdk.interactivity.api.degrade.model.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class PublicScreenFeatureLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PublicScreenFeatureLevel[] $VALUES;
    public static final PublicScreenFeatureLevel LEVEL_DEFAULT;
    public static final PublicScreenFeatureLevel LEVEL_ONE;
    public static final PublicScreenFeatureLevel LEVEL_SMART;
    public final int level;

    public static EnumEntries<PublicScreenFeatureLevel> getEntries() {
        return $ENTRIES;
    }

    public final int getLevel() {
        return this.level;
    }

    public static PublicScreenFeatureLevel[] values() {
        return (PublicScreenFeatureLevel[]) $VALUES.clone();
    }

    static {
        PublicScreenFeatureLevel publicScreenFeatureLevel = new PublicScreenFeatureLevel("LEVEL_DEFAULT", 0, 0);
        LEVEL_DEFAULT = publicScreenFeatureLevel;
        PublicScreenFeatureLevel publicScreenFeatureLevel2 = new PublicScreenFeatureLevel("LEVEL_ONE", 1, 100);
        LEVEL_ONE = publicScreenFeatureLevel2;
        PublicScreenFeatureLevel publicScreenFeatureLevel3 = new PublicScreenFeatureLevel("LEVEL_SMART", 2, 999);
        LEVEL_SMART = publicScreenFeatureLevel3;
        PublicScreenFeatureLevel[] publicScreenFeatureLevelArr = {publicScreenFeatureLevel, publicScreenFeatureLevel2, publicScreenFeatureLevel3};
        $VALUES = publicScreenFeatureLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(publicScreenFeatureLevelArr);
    }

    public static PublicScreenFeatureLevel valueOf(String str) {
        return (PublicScreenFeatureLevel) Enum.valueOf(PublicScreenFeatureLevel.class, str);
    }

    public PublicScreenFeatureLevel(String str, int i, int i2) {
        this.level = i2;
    }
}
