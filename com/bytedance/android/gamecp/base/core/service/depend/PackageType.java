package com.bytedance.android.gamecp.base.core.service.depend;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PackageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PackageType[] $VALUES;
    public static final PackageType BetaPackage;
    public static final PackageType MicroPackage;
    public static final PackageType MutiChannelPackage;
    public static final PackageType OfficialBetaPackage;
    public static final PackageType OfficialPackage;
    public static final PackageType OmniPackage;
    public static final PackageType OuterPackage;
    public static final PackageType SuperPackage;
    public static final PackageType UnKnown;
    public static final PackageType UnionPackage;
    public final int value;

    public static EnumEntries<PackageType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PackageType[] values() {
        return (PackageType[]) $VALUES.clone();
    }

    static {
        PackageType packageType = new PackageType("UnKnown", 0, 0);
        UnKnown = packageType;
        PackageType packageType2 = new PackageType("OfficialPackage", 1, 1);
        OfficialPackage = packageType2;
        PackageType packageType3 = new PackageType("UnionPackage", 2, 2);
        UnionPackage = packageType3;
        PackageType packageType4 = new PackageType("MutiChannelPackage", 3, 3);
        MutiChannelPackage = packageType4;
        PackageType packageType5 = new PackageType("SuperPackage", 4, 4);
        SuperPackage = packageType5;
        PackageType packageType6 = new PackageType("OfficialBetaPackage", 5, 5);
        OfficialBetaPackage = packageType6;
        PackageType packageType7 = new PackageType("MicroPackage", 6, 6);
        MicroPackage = packageType7;
        PackageType packageType8 = new PackageType("BetaPackage", 7, 7);
        BetaPackage = packageType8;
        PackageType packageType9 = new PackageType("OmniPackage", 8, 8);
        OmniPackage = packageType9;
        PackageType packageType10 = new PackageType("OuterPackage", 9, 9);
        OuterPackage = packageType10;
        PackageType[] packageTypeArr = {packageType, packageType2, packageType3, packageType4, packageType5, packageType6, packageType7, packageType8, packageType9, packageType10};
        $VALUES = packageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(packageTypeArr);
    }

    public static PackageType valueOf(String str) {
        return (PackageType) Enum.valueOf(PackageType.class, str);
    }

    public PackageType(String str, int i, int i2) {
        this.value = i2;
    }
}
