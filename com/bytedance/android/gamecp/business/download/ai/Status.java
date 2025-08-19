package com.bytedance.android.gamecp.business.download.ai;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class Status {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Status[] $VALUES;
    public static final Status DISABLE;
    public static final Status ENABLE;
    public final int code;

    public static EnumEntries<Status> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static Status[] values() {
        return (Status[]) $VALUES.clone();
    }

    static {
        Status status = new Status("ENABLE", 0, 1);
        ENABLE = status;
        Status status2 = new Status("DISABLE", 1, 0);
        DISABLE = status2;
        Status[] statusArr = {status, status2};
        $VALUES = statusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
    }

    public static Status valueOf(String str) {
        return (Status) Enum.valueOf(Status.class, str);
    }

    public Status(String str, int i, int i2) {
        this.code = i2;
    }
}
