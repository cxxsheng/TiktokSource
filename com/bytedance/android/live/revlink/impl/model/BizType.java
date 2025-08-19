package com.bytedance.android.live.revlink.impl.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class BizType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BizType[] $VALUES;
    public static final BizType AnchorLink;
    public static final BizType None;
    public static final BizType OpenGame;
    public static final BizType PK;

    public static EnumEntries<BizType> getEntries() {
        return $ENTRIES;
    }

    public static BizType[] values() {
        return (BizType[]) $VALUES.clone();
    }

    static {
        BizType bizType = new BizType("None", 0);
        None = bizType;
        BizType bizType2 = new BizType("OpenGame", 1);
        OpenGame = bizType2;
        BizType bizType3 = new BizType("PK", 2);
        PK = bizType3;
        BizType bizType4 = new BizType("AnchorLink", 3);
        AnchorLink = bizType4;
        BizType[] bizTypeArr = {bizType, bizType2, bizType3, bizType4};
        $VALUES = bizTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bizTypeArr);
    }

    public static BizType valueOf(String str) {
        return (BizType) Enum.valueOf(BizType.class, str);
    }

    public BizType(String str, int i) {
    }
}
