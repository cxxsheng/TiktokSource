package com.bytedance.android.live.profit.dress.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ResourceLoadErrorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ResourceLoadErrorType[] $VALUES;
    public static final ResourceLoadErrorType DownloadFailed;
    public static final ResourceLoadErrorType DownloadPartFailed;
    public static final ResourceLoadErrorType DressConfigNotFound;
    public static final ResourceLoadErrorType DressNotFound;
    public static final ResourceLoadErrorType ExistedTypeMismatch;
    public static final ResourceLoadErrorType NoResourceToLoad;
    public static final ResourceLoadErrorType Succeed;
    public static final ResourceLoadErrorType Unknown;
    public final int code;

    public static EnumEntries<ResourceLoadErrorType> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static ResourceLoadErrorType[] values() {
        return (ResourceLoadErrorType[]) $VALUES.clone();
    }

    static {
        ResourceLoadErrorType resourceLoadErrorType = new ResourceLoadErrorType("Succeed", 0, 0);
        Succeed = resourceLoadErrorType;
        ResourceLoadErrorType resourceLoadErrorType2 = new ResourceLoadErrorType("Unknown", 1, 1);
        Unknown = resourceLoadErrorType2;
        ResourceLoadErrorType resourceLoadErrorType3 = new ResourceLoadErrorType("DressNotFound", 2, 2);
        DressNotFound = resourceLoadErrorType3;
        ResourceLoadErrorType resourceLoadErrorType4 = new ResourceLoadErrorType("DressConfigNotFound", 3, 3);
        DressConfigNotFound = resourceLoadErrorType4;
        ResourceLoadErrorType resourceLoadErrorType5 = new ResourceLoadErrorType("DownloadFailed", 4, 4);
        DownloadFailed = resourceLoadErrorType5;
        ResourceLoadErrorType resourceLoadErrorType6 = new ResourceLoadErrorType("DownloadPartFailed", 5, 5);
        DownloadPartFailed = resourceLoadErrorType6;
        ResourceLoadErrorType resourceLoadErrorType7 = new ResourceLoadErrorType("NoResourceToLoad", 6, 1000);
        NoResourceToLoad = resourceLoadErrorType7;
        ResourceLoadErrorType resourceLoadErrorType8 = new ResourceLoadErrorType("ExistedTypeMismatch", 7, 1001);
        ExistedTypeMismatch = resourceLoadErrorType8;
        ResourceLoadErrorType[] resourceLoadErrorTypeArr = {resourceLoadErrorType, resourceLoadErrorType2, resourceLoadErrorType3, resourceLoadErrorType4, resourceLoadErrorType5, resourceLoadErrorType6, resourceLoadErrorType7, resourceLoadErrorType8};
        $VALUES = resourceLoadErrorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(resourceLoadErrorTypeArr);
    }

    public static ResourceLoadErrorType valueOf(String str) {
        return (ResourceLoadErrorType) Enum.valueOf(ResourceLoadErrorType.class, str);
    }

    public ResourceLoadErrorType(String str, int i, int i2) {
        this.code = i2;
    }
}
