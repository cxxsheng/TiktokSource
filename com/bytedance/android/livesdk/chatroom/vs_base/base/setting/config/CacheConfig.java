package com.bytedance.android.livesdk.chatroom.vs_base.base.setting.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class CacheConfig {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CacheConfig[] $VALUES;
    public static final CacheConfig CACHE_API_AND_VIDEO;
    public static final CacheConfig DISABLE;
    public static final CacheConfig ONLY_CACHE_API;
    public final int value;

    public static EnumEntries<CacheConfig> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CacheConfig[] values() {
        return (CacheConfig[]) $VALUES.clone();
    }

    static {
        CacheConfig cacheConfig = new CacheConfig("DISABLE", 0, 0);
        DISABLE = cacheConfig;
        CacheConfig cacheConfig2 = new CacheConfig("ONLY_CACHE_API", 1, 1);
        ONLY_CACHE_API = cacheConfig2;
        CacheConfig cacheConfig3 = new CacheConfig("CACHE_API_AND_VIDEO", 2, 2);
        CACHE_API_AND_VIDEO = cacheConfig3;
        CacheConfig[] cacheConfigArr = {cacheConfig, cacheConfig2, cacheConfig3};
        $VALUES = cacheConfigArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cacheConfigArr);
    }

    public static CacheConfig valueOf(String str) {
        return (CacheConfig) Enum.valueOf(CacheConfig.class, str);
    }

    public CacheConfig(String str, int i, int i2) {
        this.value = i2;
    }
}
