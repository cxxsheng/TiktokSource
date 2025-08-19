package com.bytedance.android.livesdk.gift.platform.core.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class UserType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UserType[] $VALUES;
    public static final UserType Anchor;
    public static final UserType Audience;
    public static final UserType Guest;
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
        UserType userType = new UserType("Audience", 0, 1);
        Audience = userType;
        UserType userType2 = new UserType("Anchor", 1, 2);
        Anchor = userType2;
        UserType userType3 = new UserType("Guest", 2, 4);
        Guest = userType3;
        UserType[] userTypeArr = {userType, userType2, userType3};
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
