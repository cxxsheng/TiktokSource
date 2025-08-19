package com.bytedance.android.ec.model.clientai;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class UserFeatureDataType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UserFeatureDataType[] $VALUES;
    public static final UserFeatureDataType KV_NUMERIC;
    public static final UserFeatureDataType KV_STRING;
    public static final UserFeatureDataType SEQ_DIC;
    public static final UserFeatureDataType SEQ_NUMERIC;
    public static final UserFeatureDataType SEQ_STRING;

    public static EnumEntries<UserFeatureDataType> getEntries() {
        return $ENTRIES;
    }

    public static UserFeatureDataType[] values() {
        return (UserFeatureDataType[]) $VALUES.clone();
    }

    static {
        UserFeatureDataType userFeatureDataType = new UserFeatureDataType("KV_STRING", 0);
        KV_STRING = userFeatureDataType;
        UserFeatureDataType userFeatureDataType2 = new UserFeatureDataType("KV_NUMERIC", 1);
        KV_NUMERIC = userFeatureDataType2;
        UserFeatureDataType userFeatureDataType3 = new UserFeatureDataType("SEQ_STRING", 2);
        SEQ_STRING = userFeatureDataType3;
        UserFeatureDataType userFeatureDataType4 = new UserFeatureDataType("SEQ_NUMERIC", 3);
        SEQ_NUMERIC = userFeatureDataType4;
        UserFeatureDataType userFeatureDataType5 = new UserFeatureDataType("SEQ_DIC", 4);
        SEQ_DIC = userFeatureDataType5;
        UserFeatureDataType[] userFeatureDataTypeArr = {userFeatureDataType, userFeatureDataType2, userFeatureDataType3, userFeatureDataType4, userFeatureDataType5};
        $VALUES = userFeatureDataTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(userFeatureDataTypeArr);
    }

    public static UserFeatureDataType valueOf(String str) {
        return (UserFeatureDataType) Enum.valueOf(UserFeatureDataType.class, str);
    }

    public UserFeatureDataType(String str, int i) {
    }
}
