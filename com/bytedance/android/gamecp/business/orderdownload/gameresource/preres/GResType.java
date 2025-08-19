package com.bytedance.android.gamecp.business.orderdownload.gameresource.preres;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class GResType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GResType[] $VALUES;
    public static final GResType RES_TYPE_TENCENT;
    public static final GResType RES_TYPE_UNKNOWN;
    public final int type;

    public static EnumEntries<GResType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static GResType[] values() {
        return (GResType[]) $VALUES.clone();
    }

    static {
        GResType gResType = new GResType("RES_TYPE_UNKNOWN", 0, 0);
        RES_TYPE_UNKNOWN = gResType;
        GResType gResType2 = new GResType("RES_TYPE_TENCENT", 1, 1);
        RES_TYPE_TENCENT = gResType2;
        GResType[] gResTypeArr = {gResType, gResType2};
        $VALUES = gResTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gResTypeArr);
    }

    public static GResType valueOf(String str) {
        return (GResType) Enum.valueOf(GResType.class, str);
    }

    public GResType(String str, int i, int i2) {
        this.type = i2;
    }
}
