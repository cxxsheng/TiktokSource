package com.bytedance.android.livesdk.interactivity.api.degrade.model.config;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class EnterAnimFeatureLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EnterAnimFeatureLevel[] $VALUES;
    public static final EnterAnimFeatureLevel LEVEL_DEFAULT;
    public static final EnterAnimFeatureLevel LEVEL_ONE;
    public static final EnterAnimFeatureLevel LEVEL_SMART;
    public static final EnterAnimFeatureLevel LEVEL_THREE;
    public static final EnterAnimFeatureLevel LEVEL_TWO;
    public final int level;

    public static EnumEntries<EnterAnimFeatureLevel> getEntries() {
        return $ENTRIES;
    }

    public final int getLevel() {
        return this.level;
    }

    public static EnterAnimFeatureLevel[] values() {
        return (EnterAnimFeatureLevel[]) $VALUES.clone();
    }

    static {
        EnterAnimFeatureLevel enterAnimFeatureLevel = new EnterAnimFeatureLevel("LEVEL_DEFAULT", 0, 0);
        LEVEL_DEFAULT = enterAnimFeatureLevel;
        EnterAnimFeatureLevel enterAnimFeatureLevel2 = new EnterAnimFeatureLevel("LEVEL_ONE", 1, 100);
        LEVEL_ONE = enterAnimFeatureLevel2;
        EnterAnimFeatureLevel enterAnimFeatureLevel3 = new EnterAnimFeatureLevel("LEVEL_TWO", 2, CameraPositionSearchWaitTime.DEFAULT);
        LEVEL_TWO = enterAnimFeatureLevel3;
        EnterAnimFeatureLevel enterAnimFeatureLevel4 = new EnterAnimFeatureLevel("LEVEL_THREE", 3, 300);
        LEVEL_THREE = enterAnimFeatureLevel4;
        EnterAnimFeatureLevel enterAnimFeatureLevel5 = new EnterAnimFeatureLevel("LEVEL_SMART", 4, 999);
        LEVEL_SMART = enterAnimFeatureLevel5;
        EnterAnimFeatureLevel[] enterAnimFeatureLevelArr = {enterAnimFeatureLevel, enterAnimFeatureLevel2, enterAnimFeatureLevel3, enterAnimFeatureLevel4, enterAnimFeatureLevel5};
        $VALUES = enterAnimFeatureLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(enterAnimFeatureLevelArr);
    }

    public static EnterAnimFeatureLevel valueOf(String str) {
        return (EnterAnimFeatureLevel) Enum.valueOf(EnterAnimFeatureLevel.class, str);
    }

    public EnterAnimFeatureLevel(String str, int i, int i2) {
        this.level = i2;
    }
}
