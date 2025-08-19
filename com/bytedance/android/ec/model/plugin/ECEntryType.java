package com.bytedance.android.ec.model.plugin;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class ECEntryType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECEntryType[] $VALUES;
    public static final ECEntryType FROM_JS_BRIDGE;
    public static final ECEntryType FROM_ROUTER;
    public static final ECEntryType FROM_SCHEMA;
    public static final ECEntryType ON_CLICK_EVENT;
    public static final ECEntryType ON_PAGE_CREATE;
    public static final ECEntryType OTHERS;
    public static final ECEntryType PASSIVE_DISPLAY;

    public static EnumEntries<ECEntryType> getEntries() {
        return $ENTRIES;
    }

    public static ECEntryType[] values() {
        return (ECEntryType[]) $VALUES.clone();
    }

    static {
        ECEntryType eCEntryType = new ECEntryType("ON_CLICK_EVENT", 0);
        ON_CLICK_EVENT = eCEntryType;
        ECEntryType eCEntryType2 = new ECEntryType("ON_PAGE_CREATE", 1);
        ON_PAGE_CREATE = eCEntryType2;
        ECEntryType eCEntryType3 = new ECEntryType("FROM_JS_BRIDGE", 2);
        FROM_JS_BRIDGE = eCEntryType3;
        ECEntryType eCEntryType4 = new ECEntryType("FROM_SCHEMA", 3);
        FROM_SCHEMA = eCEntryType4;
        ECEntryType eCEntryType5 = new ECEntryType("FROM_ROUTER", 4);
        FROM_ROUTER = eCEntryType5;
        ECEntryType eCEntryType6 = new ECEntryType("PASSIVE_DISPLAY", 5);
        PASSIVE_DISPLAY = eCEntryType6;
        ECEntryType eCEntryType7 = new ECEntryType("OTHERS", 6);
        OTHERS = eCEntryType7;
        ECEntryType[] eCEntryTypeArr = {eCEntryType, eCEntryType2, eCEntryType3, eCEntryType4, eCEntryType5, eCEntryType6, eCEntryType7};
        $VALUES = eCEntryTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eCEntryTypeArr);
    }

    public static ECEntryType valueOf(String str) {
        return (ECEntryType) Enum.valueOf(ECEntryType.class, str);
    }

    public ECEntryType(String str, int i) {
    }
}
