package com.bytedance.android.live.lynx.monitor;

import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LynxMonitor {
    public static final boolean LIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class FallbackType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FallbackType[] $VALUES;
        public static final FallbackType INIT_FAILED;
        public static final FallbackType LOAD_FAILED;
        public static final FallbackType MISS_GECKO;
        public static final FallbackType PLUGIN_NOT_INSTALLED;
        public static final FallbackType UNKNOWN;
        public final String type;

        public static EnumEntries<FallbackType> getEntries() {
            return $ENTRIES;
        }

        public final String getType() {
            return this.type;
        }

        public static FallbackType[] values() {
            return (FallbackType[]) $VALUES.clone();
        }

        static {
            FallbackType fallbackType = new FallbackType("INIT_FAILED", 0, "LynxInitFailed");
            INIT_FAILED = fallbackType;
            FallbackType fallbackType2 = new FallbackType("LOAD_FAILED", 1, "OnLoadFailed");
            LOAD_FAILED = fallbackType2;
            FallbackType fallbackType3 = new FallbackType("MISS_GECKO", 2, "MissGecko");
            MISS_GECKO = fallbackType3;
            FallbackType fallbackType4 = new FallbackType("UNKNOWN", 3, "UNKNOWN");
            UNKNOWN = fallbackType4;
            FallbackType fallbackType5 = new FallbackType("PLUGIN_NOT_INSTALLED", 4, "PLUGIN_NOT_INSTALLED");
            PLUGIN_NOT_INSTALLED = fallbackType5;
            FallbackType[] fallbackTypeArr = {fallbackType, fallbackType2, fallbackType3, fallbackType4, fallbackType5};
            $VALUES = fallbackTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(fallbackTypeArr);
        }

        public static FallbackType valueOf(String str) {
            return (FallbackType) Enum.valueOf(FallbackType.class, str);
        }

        public FallbackType(String str, int i, String str2) {
            this.type = str2;
        }
    }

    static {
        Boolean boolLIZ = AnnieConfigSettingKeys.LIVE_HYBRID_USE_MONITOR_SAMPLE_RATE.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        LIZ = boolLIZ.booleanValue();
    }
}
