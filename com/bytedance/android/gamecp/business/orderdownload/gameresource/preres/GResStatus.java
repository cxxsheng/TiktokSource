package com.bytedance.android.gamecp.business.orderdownload.gameresource.preres;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class GResStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GResStatus[] $VALUES;
    public static final GResStatus NOT_STARTED;
    public static final GResStatus OFF_LINE;
    public static final GResStatus ON_LINE;
    public static final GResStatus STATUS_UNKNOWN;
    public final int status;

    public static EnumEntries<GResStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static GResStatus[] values() {
        return (GResStatus[]) $VALUES.clone();
    }

    static {
        GResStatus gResStatus = new GResStatus("STATUS_UNKNOWN", 0, 0);
        STATUS_UNKNOWN = gResStatus;
        GResStatus gResStatus2 = new GResStatus("NOT_STARTED", 1, 1);
        NOT_STARTED = gResStatus2;
        GResStatus gResStatus3 = new GResStatus("ON_LINE", 2, 2);
        ON_LINE = gResStatus3;
        GResStatus gResStatus4 = new GResStatus("OFF_LINE", 3, 3);
        OFF_LINE = gResStatus4;
        GResStatus[] gResStatusArr = {gResStatus, gResStatus2, gResStatus3, gResStatus4};
        $VALUES = gResStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gResStatusArr);
    }

    public static GResStatus valueOf(String str) {
        return (GResStatus) Enum.valueOf(GResStatus.class, str);
    }

    public GResStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
