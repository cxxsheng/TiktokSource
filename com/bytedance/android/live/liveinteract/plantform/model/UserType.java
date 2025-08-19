package com.bytedance.android.live.liveinteract.plantform.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class UserType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UserType[] $VALUES;
    public static final UserType ANCHOR;
    public static final UserType AUDIENCE;
    public static final UserType GUEST;
    public static final UserType UNKNOWN;
    public final int value;

    public static EnumEntries<UserType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static UserType[] values() {
        return (UserType[]) $VALUES.clone();
    }

    static {
        UserType userType = new UserType("UNKNOWN", 0, 0);
        UNKNOWN = userType;
        UserType userType2 = new UserType("ANCHOR", 1, 1);
        ANCHOR = userType2;
        UserType userType3 = new UserType("AUDIENCE", 2, 2);
        AUDIENCE = userType3;
        UserType userType4 = new UserType("GUEST", 3, 3);
        GUEST = userType4;
        UserType[] userTypeArr = {userType, userType2, userType3, userType4};
        $VALUES = userTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(userTypeArr);
    }

    public static UserType valueOf(String str) {
        return (UserType) Enum.valueOf(UserType.class, str);
    }

    public UserType(String str, int i, int i2) {
        this.value = i2;
    }
}
