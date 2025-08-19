package com.bytedance.android.ec.hybrid.ui;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ECMediaType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECMediaType[] $VALUES;
    public static final ECMediaType DEEP_FEED;
    public static final ECMediaType INNERLIST;
    public static final ECMediaType LIVE;
    public static final ECMediaType PRODUCT;
    public static final ECMediaType VIDEO;
    public final String type;

    public static EnumEntries<ECMediaType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static ECMediaType[] values() {
        return (ECMediaType[]) $VALUES.clone();
    }

    static {
        ECMediaType eCMediaType = new ECMediaType("VIDEO", 0, UGCMonitor.TYPE_VIDEO);
        VIDEO = eCMediaType;
        ECMediaType eCMediaType2 = new ECMediaType("LIVE", 1, "live");
        LIVE = eCMediaType2;
        ECMediaType eCMediaType3 = new ECMediaType("PRODUCT", 2, "product");
        PRODUCT = eCMediaType3;
        ECMediaType eCMediaType4 = new ECMediaType("INNERLIST", 3, "innerlist");
        INNERLIST = eCMediaType4;
        ECMediaType eCMediaType5 = new ECMediaType("DEEP_FEED", 4, "deepFeed");
        DEEP_FEED = eCMediaType5;
        ECMediaType[] eCMediaTypeArr = {eCMediaType, eCMediaType2, eCMediaType3, eCMediaType4, eCMediaType5};
        $VALUES = eCMediaTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eCMediaTypeArr);
    }

    public static ECMediaType valueOf(String str) {
        return (ECMediaType) Enum.valueOf(ECMediaType.class, str);
    }

    public ECMediaType(String str, int i, String str2) {
        this.type = str2;
    }
}
