package com.bytedance.android.live.broadcast.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class UpdateStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateStatus[] $VALUES;
    public static final UpdateStatus PARTIAL_FAILED;
    public static final UpdateStatus REJECTED;
    public static final UpdateStatus SUCCESS;
    public final int value;

    public static EnumEntries<UpdateStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static UpdateStatus[] values() {
        return (UpdateStatus[]) $VALUES.clone();
    }

    static {
        UpdateStatus updateStatus = new UpdateStatus("SUCCESS", 0, 0);
        SUCCESS = updateStatus;
        UpdateStatus updateStatus2 = new UpdateStatus("PARTIAL_FAILED", 1, 1);
        PARTIAL_FAILED = updateStatus2;
        UpdateStatus updateStatus3 = new UpdateStatus("REJECTED", 2, 2);
        REJECTED = updateStatus3;
        UpdateStatus[] updateStatusArr = {updateStatus, updateStatus2, updateStatus3};
        $VALUES = updateStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateStatusArr);
    }

    public static UpdateStatus valueOf(String str) {
        return (UpdateStatus) Enum.valueOf(UpdateStatus.class, str);
    }

    public UpdateStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
