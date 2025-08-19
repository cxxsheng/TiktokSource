package com.bytedance.android.live.liveinteract.interactivesong.logger;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class UserType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UserType[] $VALUES;
    public static final UserType ADMIN;
    public static final UserType ANCHOR;
    public final String value;

    public static EnumEntries<UserType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static UserType[] values() {
        return (UserType[]) $VALUES.clone();
    }

    static {
        UserType userType = new UserType("ANCHOR", 0, "anchor");
        ANCHOR = userType;
        UserType userType2 = new UserType("ADMIN", 1, "admin");
        ADMIN = userType2;
        UserType[] userTypeArr = {userType, userType2};
        $VALUES = userTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(userTypeArr);
    }

    public static UserType valueOf(String str) {
        return (UserType) Enum.valueOf(UserType.class, str);
    }

    public UserType(String str, int i, String str2) {
        this.value = str2;
    }
}
