package com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AppPrivilege {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AppPrivilege[] $VALUES;
    public static final AppPrivilege BIND_SELF_MOUNT;
    public final String value = "bind_self";

    public static EnumEntries<AppPrivilege> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static AppPrivilege[] values() {
        return (AppPrivilege[]) $VALUES.clone();
    }

    static {
        AppPrivilege appPrivilege = new AppPrivilege();
        BIND_SELF_MOUNT = appPrivilege;
        AppPrivilege[] appPrivilegeArr = {appPrivilege};
        $VALUES = appPrivilegeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(appPrivilegeArr);
    }

    public static AppPrivilege valueOf(String str) {
        return (AppPrivilege) Enum.valueOf(AppPrivilege.class, str);
    }
}
