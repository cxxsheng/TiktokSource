package com.bytedance.android.live.profit.dress.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ResourceGetErrorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ResourceGetErrorType[] $VALUES;
    public static final ResourceGetErrorType DressIdNotFound;
    public static final ResourceGetErrorType DressTypeMisMatch;
    public static final ResourceGetErrorType StillLoading;
    public static final ResourceGetErrorType Succeed;
    public final int code;

    public static EnumEntries<ResourceGetErrorType> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static ResourceGetErrorType[] values() {
        return (ResourceGetErrorType[]) $VALUES.clone();
    }

    static {
        ResourceGetErrorType resourceGetErrorType = new ResourceGetErrorType("Succeed", 0, 0);
        Succeed = resourceGetErrorType;
        ResourceGetErrorType resourceGetErrorType2 = new ResourceGetErrorType("DressIdNotFound", 1, 1);
        DressIdNotFound = resourceGetErrorType2;
        ResourceGetErrorType resourceGetErrorType3 = new ResourceGetErrorType("DressTypeMisMatch", 2, 2);
        DressTypeMisMatch = resourceGetErrorType3;
        ResourceGetErrorType resourceGetErrorType4 = new ResourceGetErrorType("StillLoading", 3, 3);
        StillLoading = resourceGetErrorType4;
        ResourceGetErrorType[] resourceGetErrorTypeArr = {resourceGetErrorType, resourceGetErrorType2, resourceGetErrorType3, resourceGetErrorType4};
        $VALUES = resourceGetErrorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(resourceGetErrorTypeArr);
    }

    public static ResourceGetErrorType valueOf(String str) {
        return (ResourceGetErrorType) Enum.valueOf(ResourceGetErrorType.class, str);
    }

    public ResourceGetErrorType(String str, int i, int i2) {
        this.code = i2;
    }
}
