package com.bytedance.android.livesdk.interactivity.api.asr;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class UserActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UserActionType[] $VALUES;
    public static final UserActionType Congrats;
    public static final UserActionType Thanks;
    public static final UserActionType Unknown;
    public static final UserActionType Welcome;

    public static EnumEntries<UserActionType> getEntries() {
        return $ENTRIES;
    }

    public static UserActionType[] values() {
        return (UserActionType[]) $VALUES.clone();
    }

    static {
        UserActionType userActionType = new UserActionType("Unknown", 0);
        Unknown = userActionType;
        UserActionType userActionType2 = new UserActionType("Welcome", 1);
        Welcome = userActionType2;
        UserActionType userActionType3 = new UserActionType("Thanks", 2);
        Thanks = userActionType3;
        UserActionType userActionType4 = new UserActionType("Congrats", 3);
        Congrats = userActionType4;
        UserActionType[] userActionTypeArr = {userActionType, userActionType2, userActionType3, userActionType4};
        $VALUES = userActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(userActionTypeArr);
    }

    public static UserActionType valueOf(String str) {
        return (UserActionType) Enum.valueOf(UserActionType.class, str);
    }

    public UserActionType(String str, int i) {
    }
}
