package com.bytedance.android.livesdk.interactivity.zdanmaku.layout.danmakuline;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes27.dex */
public interface IHeatChangeController {
    DanmakuHeat LIZ();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DanmakuHeat {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DanmakuHeat[] $VALUES;
        public static final DanmakuHeat HIGH;
        public static final DanmakuHeat HIGH_MAX;
        public static final DanmakuHeat LOW;
        public static final DanmakuHeat MEDIUM;
        public static final DanmakuHeat NORMAL;

        public static EnumEntries<DanmakuHeat> getEntries() {
            return $ENTRIES;
        }

        public static DanmakuHeat[] values() {
            return (DanmakuHeat[]) $VALUES.clone();
        }

        static {
            DanmakuHeat danmakuHeat = new DanmakuHeat("LOW", 0);
            LOW = danmakuHeat;
            DanmakuHeat danmakuHeat2 = new DanmakuHeat("MEDIUM", 1);
            MEDIUM = danmakuHeat2;
            DanmakuHeat danmakuHeat3 = new DanmakuHeat("HIGH", 2);
            HIGH = danmakuHeat3;
            DanmakuHeat danmakuHeat4 = new DanmakuHeat("NORMAL", 3);
            NORMAL = danmakuHeat4;
            DanmakuHeat danmakuHeat5 = new DanmakuHeat("HIGH_MAX", 4);
            HIGH_MAX = danmakuHeat5;
            DanmakuHeat[] danmakuHeatArr = {danmakuHeat, danmakuHeat2, danmakuHeat3, danmakuHeat4, danmakuHeat5};
            $VALUES = danmakuHeatArr;
            $ENTRIES = EnumEntriesKt.enumEntries(danmakuHeatArr);
        }

        public static DanmakuHeat valueOf(String str) {
            return (DanmakuHeat) Enum.valueOf(DanmakuHeat.class, str);
        }

        public DanmakuHeat(String str, int i) {
        }
    }
}
