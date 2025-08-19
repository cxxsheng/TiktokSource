package com.bytedance.android.live.effect.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class ReleaseStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReleaseStatus[] $VALUES;
    public static final ReleaseStatus End;
    public static final ReleaseStatus Start;

    public static EnumEntries<ReleaseStatus> getEntries() {
        return $ENTRIES;
    }

    public static ReleaseStatus[] values() {
        return (ReleaseStatus[]) $VALUES.clone();
    }

    static {
        ReleaseStatus releaseStatus = new ReleaseStatus("Start", 0);
        Start = releaseStatus;
        ReleaseStatus releaseStatus2 = new ReleaseStatus("End", 1);
        End = releaseStatus2;
        ReleaseStatus[] releaseStatusArr = {releaseStatus, releaseStatus2};
        $VALUES = releaseStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(releaseStatusArr);
    }

    public static ReleaseStatus valueOf(String str) {
        return (ReleaseStatus) Enum.valueOf(ReleaseStatus.class, str);
    }

    public ReleaseStatus(String str, int i) {
    }
}
