package com.bytedance.android.livesdk.interactivity.asr;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class CacheMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CacheMode[] $VALUES;
    public static final CacheMode NUM;
    public static final CacheMode TIME;

    public static EnumEntries<CacheMode> getEntries() {
        return $ENTRIES;
    }

    public static CacheMode[] values() {
        return (CacheMode[]) $VALUES.clone();
    }

    static {
        CacheMode cacheMode = new CacheMode("TIME", 0);
        TIME = cacheMode;
        CacheMode cacheMode2 = new CacheMode("NUM", 1);
        NUM = cacheMode2;
        CacheMode[] cacheModeArr = {cacheMode, cacheMode2};
        $VALUES = cacheModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cacheModeArr);
    }

    public static CacheMode valueOf(String str) {
        return (CacheMode) Enum.valueOf(CacheMode.class, str);
    }

    public CacheMode(String str, int i) {
    }
}
