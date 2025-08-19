package com.bytedance.android.livesdk.chatroom.vs_base.metrics;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class ReplayUIMetrics {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReplayUIMetrics[] $VALUES;
    public static final ReplayUIMetrics BACK_GROUND;
    public static final ReplayUIMetrics EXPAND_AREA;
    public static final ReplayUIMetrics TOOLBAR;
    public final String description;

    public static EnumEntries<ReplayUIMetrics> getEntries() {
        return $ENTRIES;
    }

    public static ReplayUIMetrics[] values() {
        return (ReplayUIMetrics[]) $VALUES.clone();
    }

    static {
        ReplayUIMetrics replayUIMetrics = new ReplayUIMetrics("TOOLBAR", 0, "vs底部Tooolbar");
        TOOLBAR = replayUIMetrics;
        ReplayUIMetrics replayUIMetrics2 = new ReplayUIMetrics("EXPAND_AREA", 1, "vs延展区");
        EXPAND_AREA = replayUIMetrics2;
        ReplayUIMetrics replayUIMetrics3 = new ReplayUIMetrics("BACK_GROUND", 2, "录播背景");
        BACK_GROUND = replayUIMetrics3;
        ReplayUIMetrics[] replayUIMetricsArr = {replayUIMetrics, replayUIMetrics2, replayUIMetrics3};
        $VALUES = replayUIMetricsArr;
        $ENTRIES = EnumEntriesKt.enumEntries(replayUIMetricsArr);
    }

    public static ReplayUIMetrics valueOf(String str) {
        return (ReplayUIMetrics) Enum.valueOf(ReplayUIMetrics.class, str);
    }

    public ReplayUIMetrics(String str, int i, String str2) {
        this.description = str2;
    }
}
