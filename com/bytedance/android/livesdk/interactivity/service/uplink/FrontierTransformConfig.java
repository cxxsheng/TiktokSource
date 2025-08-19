package com.bytedance.android.livesdk.interactivity.service.uplink;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class FrontierTransformConfig {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FrontierTransformConfig[] $VALUES;
    public static final FrontierTransformConfig BOE_DOUYIN_DOULITE;
    public static final FrontierTransformConfig BOE_HOTSOON;
    public static final FrontierTransformConfig BOE_OTHER;
    public static final FrontierTransformConfig ONLINE_DOUYIN_DOULITE;
    public static final FrontierTransformConfig ONLINE_HOTSOON;
    public static final FrontierTransformConfig ONLINE_OTHER;
    public final Map<Integer, Integer> configMap;
    public final int defaultValue;

    public static EnumEntries<FrontierTransformConfig> getEntries() {
        return $ENTRIES;
    }

    public final Map<Integer, Integer> getConfigMap() {
        return this.configMap;
    }

    public final int getDefaultValue() {
        return this.defaultValue;
    }

    public static FrontierTransformConfig[] values() {
        return (FrontierTransformConfig[]) $VALUES.clone();
    }

    static {
        FrontierTransformConfig frontierTransformConfig = new FrontierTransformConfig("BOE_DOUYIN_DOULITE", 0, 20115, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(10009, 16778054)));
        BOE_DOUYIN_DOULITE = frontierTransformConfig;
        FrontierTransformConfig frontierTransformConfig2 = new FrontierTransformConfig("BOE_HOTSOON", 1, 20282, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(10009, 16778054)));
        BOE_HOTSOON = frontierTransformConfig2;
        FrontierTransformConfig frontierTransformConfig3 = new FrontierTransformConfig("BOE_OTHER", 2, 20113, MapsKt__MapsKt.emptyMap());
        BOE_OTHER = frontierTransformConfig3;
        FrontierTransformConfig frontierTransformConfig4 = new FrontierTransformConfig("ONLINE_DOUYIN_DOULITE", 3, 20142, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(10009, 33554540)));
        ONLINE_DOUYIN_DOULITE = frontierTransformConfig4;
        FrontierTransformConfig frontierTransformConfig5 = new FrontierTransformConfig("ONLINE_HOTSOON", 4, 20307, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(10009, 33554540)));
        ONLINE_HOTSOON = frontierTransformConfig5;
        FrontierTransformConfig frontierTransformConfig6 = new FrontierTransformConfig("ONLINE_OTHER", 5, 20146, MapsKt__MapsKt.emptyMap());
        ONLINE_OTHER = frontierTransformConfig6;
        FrontierTransformConfig[] frontierTransformConfigArr = {frontierTransformConfig, frontierTransformConfig2, frontierTransformConfig3, frontierTransformConfig4, frontierTransformConfig5, frontierTransformConfig6};
        $VALUES = frontierTransformConfigArr;
        $ENTRIES = EnumEntriesKt.enumEntries(frontierTransformConfigArr);
    }

    public static FrontierTransformConfig valueOf(String str) {
        return (FrontierTransformConfig) Enum.valueOf(FrontierTransformConfig.class, str);
    }

    public FrontierTransformConfig(String str, int i, int i2, Map map) {
        this.configMap = map;
        this.defaultValue = i2;
    }
}
