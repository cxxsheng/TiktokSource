package com.bytedance.android.live.revlink.impl.pk.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RingDrawable {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RingDrawable[] $VALUES;
    public static final RingDrawable ttlive_ic_pk_random_normal_circle;

    public static EnumEntries<RingDrawable> getEntries() {
        return $ENTRIES;
    }

    public static RingDrawable[] values() {
        return (RingDrawable[]) $VALUES.clone();
    }

    static {
        RingDrawable ringDrawable = new RingDrawable();
        ttlive_ic_pk_random_normal_circle = ringDrawable;
        RingDrawable[] ringDrawableArr = {ringDrawable};
        $VALUES = ringDrawableArr;
        $ENTRIES = EnumEntriesKt.enumEntries(ringDrawableArr);
    }

    public static RingDrawable valueOf(String str) {
        return (RingDrawable) Enum.valueOf(RingDrawable.class, str);
    }
}
