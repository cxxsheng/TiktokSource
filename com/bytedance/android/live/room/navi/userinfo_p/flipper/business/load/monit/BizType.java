package com.bytedance.android.live.room.navi.userinfo_p.flipper.business.load.monit;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class BizType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BizType[] $VALUES;
    public static final BizType ANCHOR_BIZ_PANEL;
    public final long value = 1;

    public static EnumEntries<BizType> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static BizType[] values() {
        return (BizType[]) $VALUES.clone();
    }

    static {
        BizType bizType = new BizType();
        ANCHOR_BIZ_PANEL = bizType;
        BizType[] bizTypeArr = {bizType};
        $VALUES = bizTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bizTypeArr);
    }

    public static BizType valueOf(String str) {
        return (BizType) Enum.valueOf(BizType.class, str);
    }
}
