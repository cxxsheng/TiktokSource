package com.bytedance.android.gamecp.business.instantplay;

import X.C192196100x;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class SchemeLaunchStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SchemeLaunchStatus[] $VALUES;
    public static final C192196100x Companion;
    public static final SchemeLaunchStatus SCHEME_LAUNCH_FAILED;
    public static final SchemeLaunchStatus SCHEME_LAUNCH_SUCCESS;
    public static final SchemeLaunchStatus SCHEME_LAUNCH_UNKNOWN;
    public final int value;

    public static EnumEntries<SchemeLaunchStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SchemeLaunchStatus[] values() {
        return (SchemeLaunchStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.100x] */
    static {
        SchemeLaunchStatus schemeLaunchStatus = new SchemeLaunchStatus("SCHEME_LAUNCH_UNKNOWN", 0, 0);
        SCHEME_LAUNCH_UNKNOWN = schemeLaunchStatus;
        SchemeLaunchStatus schemeLaunchStatus2 = new SchemeLaunchStatus("SCHEME_LAUNCH_SUCCESS", 1, 1);
        SCHEME_LAUNCH_SUCCESS = schemeLaunchStatus2;
        SchemeLaunchStatus schemeLaunchStatus3 = new SchemeLaunchStatus("SCHEME_LAUNCH_FAILED", 2, 2);
        SCHEME_LAUNCH_FAILED = schemeLaunchStatus3;
        SchemeLaunchStatus[] schemeLaunchStatusArr = {schemeLaunchStatus, schemeLaunchStatus2, schemeLaunchStatus3};
        $VALUES = schemeLaunchStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(schemeLaunchStatusArr);
        Companion = new Object() { // from class: X.100x
        };
    }

    public static SchemeLaunchStatus valueOf(String str) {
        return (SchemeLaunchStatus) Enum.valueOf(SchemeLaunchStatus.class, str);
    }

    public SchemeLaunchStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
