package com.bytedance.android.live.room;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class PermissionGrantStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PermissionGrantStatus[] $VALUES;
    public static final PermissionGrantStatus GRANT_DOING;
    public static final PermissionGrantStatus GRANT_DONE;
    public static final PermissionGrantStatus GRANT_SUCCESS;
    public final int value;

    public static EnumEntries<PermissionGrantStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PermissionGrantStatus[] values() {
        return (PermissionGrantStatus[]) $VALUES.clone();
    }

    static {
        PermissionGrantStatus permissionGrantStatus = new PermissionGrantStatus("GRANT_DONE", 0, 0);
        GRANT_DONE = permissionGrantStatus;
        PermissionGrantStatus permissionGrantStatus2 = new PermissionGrantStatus("GRANT_DOING", 1, 1);
        GRANT_DOING = permissionGrantStatus2;
        PermissionGrantStatus permissionGrantStatus3 = new PermissionGrantStatus("GRANT_SUCCESS", 2, 2);
        GRANT_SUCCESS = permissionGrantStatus3;
        PermissionGrantStatus[] permissionGrantStatusArr = {permissionGrantStatus, permissionGrantStatus2, permissionGrantStatus3};
        $VALUES = permissionGrantStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(permissionGrantStatusArr);
    }

    public static PermissionGrantStatus valueOf(String str) {
        return (PermissionGrantStatus) Enum.valueOf(PermissionGrantStatus.class, str);
    }

    public PermissionGrantStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
