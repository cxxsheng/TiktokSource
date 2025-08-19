package com.bytedance.android.live.room.api.experience.perf;

import X.C1621040sB1;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class LivePerfBizLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LivePerfBizLevel[] $VALUES;
    public static final C1621040sB1 Companion;
    public static final LivePerfBizLevel Default;
    public static final LivePerfBizLevel P0;
    public static final LivePerfBizLevel P1;
    public static final LivePerfBizLevel P2;
    public static final LivePerfBizLevel Unknown;
    public final int level;

    public static EnumEntries<LivePerfBizLevel> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final LivePerfBizLevel mapPerfBizLevel(int i) {
        Companion.getClass();
        return C1621040sB1.LIZ(i);
    }

    public final int getLevel() {
        return this.level;
    }

    public static LivePerfBizLevel[] values() {
        return (LivePerfBizLevel[]) $VALUES.clone();
    }

    static {
        LivePerfBizLevel livePerfBizLevel = new LivePerfBizLevel("Unknown", 0, -1996);
        Unknown = livePerfBizLevel;
        LivePerfBizLevel livePerfBizLevel2 = new LivePerfBizLevel("Default", 1, -1);
        Default = livePerfBizLevel2;
        LivePerfBizLevel livePerfBizLevel3 = new LivePerfBizLevel("P0", 2, 0);
        P0 = livePerfBizLevel3;
        LivePerfBizLevel livePerfBizLevel4 = new LivePerfBizLevel("P1", 3, 1);
        P1 = livePerfBizLevel4;
        LivePerfBizLevel livePerfBizLevel5 = new LivePerfBizLevel("P2", 4, 2);
        P2 = livePerfBizLevel5;
        LivePerfBizLevel[] livePerfBizLevelArr = {livePerfBizLevel, livePerfBizLevel2, livePerfBizLevel3, livePerfBizLevel4, livePerfBizLevel5};
        $VALUES = livePerfBizLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(livePerfBizLevelArr);
        Companion = new C1621040sB1();
    }

    public static LivePerfBizLevel valueOf(String str) {
        return (LivePerfBizLevel) Enum.valueOf(LivePerfBizLevel.class, str);
    }

    public LivePerfBizLevel(String str, int i, int i2) {
        this.level = i2;
    }
}
