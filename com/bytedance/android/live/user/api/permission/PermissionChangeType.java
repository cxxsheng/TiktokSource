package com.bytedance.android.live.user.api.permission;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class PermissionChangeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PermissionChangeType[] $VALUES;
    public static final PermissionChangeType ADD;
    public static final PermissionChangeType DELETE;
    public final String desc;
    public final String type;

    public static EnumEntries<PermissionChangeType> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getType() {
        return this.type;
    }

    public static PermissionChangeType[] values() {
        return (PermissionChangeType[]) $VALUES.clone();
    }

    static {
        PermissionChangeType permissionChangeType = new PermissionChangeType("ADD", 0, "add", "新增");
        ADD = permissionChangeType;
        PermissionChangeType permissionChangeType2 = new PermissionChangeType("DELETE", 1, "delete", "删除");
        DELETE = permissionChangeType2;
        PermissionChangeType[] permissionChangeTypeArr = {permissionChangeType, permissionChangeType2};
        $VALUES = permissionChangeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(permissionChangeTypeArr);
    }

    public static PermissionChangeType valueOf(String str) {
        return (PermissionChangeType) Enum.valueOf(PermissionChangeType.class, str);
    }

    public PermissionChangeType(String str, int i, String str2, String str3) {
        this.type = str2;
        this.desc = str3;
    }
}
