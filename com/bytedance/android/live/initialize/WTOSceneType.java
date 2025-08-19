package com.bytedance.android.live.initialize;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class WTOSceneType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WTOSceneType[] $VALUES;
    public final String tag;
    public static final WTOSceneType CURRENT = new WTOSceneType("CURRENT", 0, "CURRENT");
    public static final WTOSceneType PRELOAD = new WTOSceneType("PRELOAD", 1, "PRELOAD");
    public static final WTOSceneType COMMON = new WTOSceneType("COMMON", 2, "COMMON");

    public static final /* synthetic */ WTOSceneType[] $values() {
        return new WTOSceneType[]{CURRENT, PRELOAD, COMMON};
    }

    public static EnumEntries<WTOSceneType> getEntries() {
        return $ENTRIES;
    }

    public final String getTag() {
        return this.tag;
    }

    public static WTOSceneType[] values() {
        return (WTOSceneType[]) $VALUES.clone();
    }

    static {
        WTOSceneType[] wTOSceneTypeArr$values = $values();
        $VALUES = wTOSceneTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(wTOSceneTypeArr$values);
    }

    public static WTOSceneType valueOf(String str) {
        return (WTOSceneType) Enum.valueOf(WTOSceneType.class, str);
    }

    public WTOSceneType(String str, int i, String str2) {
        this.tag = str2;
    }
}
