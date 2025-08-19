package com.bytedance.android.livesdk.chatroom.replay_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class ReplayCacheConfig {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReplayCacheConfig[] $VALUES;
    public static final ReplayCacheConfig CACHE_API_AND_VIDEO;
    public static final ReplayCacheConfig DISABLE;
    public static final ReplayCacheConfig ONLY_CACHE_API;
    public final int value;

    public static EnumEntries<ReplayCacheConfig> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ReplayCacheConfig[] values() {
        return (ReplayCacheConfig[]) $VALUES.clone();
    }

    static {
        ReplayCacheConfig replayCacheConfig = new ReplayCacheConfig("DISABLE", 0, 0);
        DISABLE = replayCacheConfig;
        ReplayCacheConfig replayCacheConfig2 = new ReplayCacheConfig("ONLY_CACHE_API", 1, 1);
        ONLY_CACHE_API = replayCacheConfig2;
        ReplayCacheConfig replayCacheConfig3 = new ReplayCacheConfig("CACHE_API_AND_VIDEO", 2, 2);
        CACHE_API_AND_VIDEO = replayCacheConfig3;
        ReplayCacheConfig[] replayCacheConfigArr = {replayCacheConfig, replayCacheConfig2, replayCacheConfig3};
        $VALUES = replayCacheConfigArr;
        $ENTRIES = EnumEntriesKt.enumEntries(replayCacheConfigArr);
    }

    public static ReplayCacheConfig valueOf(String str) {
        return (ReplayCacheConfig) Enum.valueOf(ReplayCacheConfig.class, str);
    }

    public ReplayCacheConfig(String str, int i, int i2) {
        this.value = i2;
    }
}
