package com.bytedance.android.blender.base.core.preload;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class LynxViewLoadType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LynxViewLoadType[] $VALUES;
    public static final LynxViewLoadType DEFAULT;
    public static final LynxViewLoadType TEMPLATE_BUNDLE;

    public static EnumEntries<LynxViewLoadType> getEntries() {
        return $ENTRIES;
    }

    public static LynxViewLoadType[] values() {
        return (LynxViewLoadType[]) $VALUES.clone();
    }

    static {
        LynxViewLoadType lynxViewLoadType = new LynxViewLoadType("DEFAULT", 0);
        DEFAULT = lynxViewLoadType;
        LynxViewLoadType lynxViewLoadType2 = new LynxViewLoadType("TEMPLATE_BUNDLE", 1);
        TEMPLATE_BUNDLE = lynxViewLoadType2;
        LynxViewLoadType[] lynxViewLoadTypeArr = {lynxViewLoadType, lynxViewLoadType2};
        $VALUES = lynxViewLoadTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lynxViewLoadTypeArr);
    }

    public static LynxViewLoadType valueOf(String str) {
        return (LynxViewLoadType) Enum.valueOf(LynxViewLoadType.class, str);
    }

    public LynxViewLoadType(String str, int i) {
    }
}
