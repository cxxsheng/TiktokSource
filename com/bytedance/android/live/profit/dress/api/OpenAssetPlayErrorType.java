package com.bytedance.android.live.profit.dress.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class OpenAssetPlayErrorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OpenAssetPlayErrorType[] $VALUES;
    public static final OpenAssetPlayErrorType AssetNotFound;
    public static final OpenAssetPlayErrorType DressIdNotFound;
    public static final OpenAssetPlayErrorType Other;
    public static final OpenAssetPlayErrorType PlayError;
    public static final OpenAssetPlayErrorType SomeIsNull;
    public static final OpenAssetPlayErrorType Success;
    public static final OpenAssetPlayErrorType Unknown;
    public static final OpenAssetPlayErrorType UserInfoRenderFailed;
    public final int value;

    public static EnumEntries<OpenAssetPlayErrorType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static OpenAssetPlayErrorType[] values() {
        return (OpenAssetPlayErrorType[]) $VALUES.clone();
    }

    static {
        OpenAssetPlayErrorType openAssetPlayErrorType = new OpenAssetPlayErrorType("Success", 0, 0);
        Success = openAssetPlayErrorType;
        OpenAssetPlayErrorType openAssetPlayErrorType2 = new OpenAssetPlayErrorType("Unknown", 1, 1);
        Unknown = openAssetPlayErrorType2;
        OpenAssetPlayErrorType openAssetPlayErrorType3 = new OpenAssetPlayErrorType("DressIdNotFound", 2, 2);
        DressIdNotFound = openAssetPlayErrorType3;
        OpenAssetPlayErrorType openAssetPlayErrorType4 = new OpenAssetPlayErrorType("AssetNotFound", 3, 3);
        AssetNotFound = openAssetPlayErrorType4;
        OpenAssetPlayErrorType openAssetPlayErrorType5 = new OpenAssetPlayErrorType("PlayError", 4, 4);
        PlayError = openAssetPlayErrorType5;
        OpenAssetPlayErrorType openAssetPlayErrorType6 = new OpenAssetPlayErrorType("Other", 5, 1000);
        Other = openAssetPlayErrorType6;
        OpenAssetPlayErrorType openAssetPlayErrorType7 = new OpenAssetPlayErrorType("SomeIsNull", 6, 1001);
        SomeIsNull = openAssetPlayErrorType7;
        OpenAssetPlayErrorType openAssetPlayErrorType8 = new OpenAssetPlayErrorType("UserInfoRenderFailed", 7, 1003);
        UserInfoRenderFailed = openAssetPlayErrorType8;
        OpenAssetPlayErrorType[] openAssetPlayErrorTypeArr = {openAssetPlayErrorType, openAssetPlayErrorType2, openAssetPlayErrorType3, openAssetPlayErrorType4, openAssetPlayErrorType5, openAssetPlayErrorType6, openAssetPlayErrorType7, openAssetPlayErrorType8};
        $VALUES = openAssetPlayErrorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(openAssetPlayErrorTypeArr);
    }

    public static OpenAssetPlayErrorType valueOf(String str) {
        return (OpenAssetPlayErrorType) Enum.valueOf(OpenAssetPlayErrorType.class, str);
    }

    public OpenAssetPlayErrorType(String str, int i, int i2) {
        this.value = i2;
    }
}
