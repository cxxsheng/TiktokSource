package com.bytedance.android.live.broadcast.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class ReProbeFlag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReProbeFlag[] $VALUES;
    public static final ReProbeFlag CHOOSE_BETTER_CDN;
    public static final ReProbeFlag FIRST_START;
    public static final ReProbeFlag NETWORK_CHANGE;
    public static final ReProbeFlag NULL;
    public static final ReProbeFlag PROBE_FAIL;

    public static EnumEntries<ReProbeFlag> getEntries() {
        return $ENTRIES;
    }

    public static ReProbeFlag[] values() {
        return (ReProbeFlag[]) $VALUES.clone();
    }

    static {
        ReProbeFlag reProbeFlag = new ReProbeFlag("FIRST_START", 0);
        FIRST_START = reProbeFlag;
        ReProbeFlag reProbeFlag2 = new ReProbeFlag("NETWORK_CHANGE", 1);
        NETWORK_CHANGE = reProbeFlag2;
        ReProbeFlag reProbeFlag3 = new ReProbeFlag("CHOOSE_BETTER_CDN", 2);
        CHOOSE_BETTER_CDN = reProbeFlag3;
        ReProbeFlag reProbeFlag4 = new ReProbeFlag("PROBE_FAIL", 3);
        PROBE_FAIL = reProbeFlag4;
        ReProbeFlag reProbeFlag5 = new ReProbeFlag("NULL", 4);
        NULL = reProbeFlag5;
        ReProbeFlag[] reProbeFlagArr = {reProbeFlag, reProbeFlag2, reProbeFlag3, reProbeFlag4, reProbeFlag5};
        $VALUES = reProbeFlagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(reProbeFlagArr);
    }

    public static ReProbeFlag valueOf(String str) {
        return (ReProbeFlag) Enum.valueOf(ReProbeFlag.class, str);
    }

    public ReProbeFlag(String str, int i) {
    }
}
