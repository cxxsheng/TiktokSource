package com.bytedance.android.live.room.incentiveinfo.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class BizContentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BizContentType[] $VALUES;
    public static final BizContentType HOT_INFO;
    public static final BizContentType IMAGE;
    public static final BizContentType NUMBER;
    public static final BizContentType TEXT;
    public static final BizContentType UNKNOW;
    public final int value;

    public static EnumEntries<BizContentType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static BizContentType[] values() {
        return (BizContentType[]) $VALUES.clone();
    }

    static {
        BizContentType bizContentType = new BizContentType("UNKNOW", 0, 0);
        UNKNOW = bizContentType;
        BizContentType bizContentType2 = new BizContentType("NUMBER", 1, 1);
        NUMBER = bizContentType2;
        BizContentType bizContentType3 = new BizContentType("TEXT", 2, 2);
        TEXT = bizContentType3;
        BizContentType bizContentType4 = new BizContentType("IMAGE", 3, 3);
        IMAGE = bizContentType4;
        BizContentType bizContentType5 = new BizContentType("HOT_INFO", 4, 4);
        HOT_INFO = bizContentType5;
        BizContentType[] bizContentTypeArr = {bizContentType, bizContentType2, bizContentType3, bizContentType4, bizContentType5};
        $VALUES = bizContentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bizContentTypeArr);
    }

    public static BizContentType valueOf(String str) {
        return (BizContentType) Enum.valueOf(BizContentType.class, str);
    }

    public BizContentType(String str, int i, int i2) {
        this.value = i2;
    }
}
