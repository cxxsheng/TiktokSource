package com.bytedance.android.ec.store.window.popup.entity;

import X.C615400NyB;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class PopupActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PopupActionType[] $VALUES;
    public static final PopupActionType CLOSE_SELF;
    public static final C615400NyB Companion;
    public static final PopupActionType DELAYED_CLOSE_SELF;
    public static final PopupActionType OPEN_SCHEMA;
    public static final Map<String, PopupActionType> mapping;
    public final String desc;

    public static EnumEntries<PopupActionType> getEntries() {
        return $ENTRIES;
    }

    public static PopupActionType[] values() {
        return (PopupActionType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0NyB] */
    static {
        PopupActionType popupActionType = new PopupActionType("OPEN_SCHEMA", 0, "open_schema");
        OPEN_SCHEMA = popupActionType;
        PopupActionType popupActionType2 = new PopupActionType("CLOSE_SELF", 1, "close_self");
        CLOSE_SELF = popupActionType2;
        PopupActionType popupActionType3 = new PopupActionType("DELAYED_CLOSE_SELF", 2, "delayed_close_self");
        DELAYED_CLOSE_SELF = popupActionType3;
        PopupActionType[] popupActionTypeArr = {popupActionType, popupActionType2, popupActionType3};
        $VALUES = popupActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(popupActionTypeArr);
        Companion = new Object() { // from class: X.0NyB
        };
        PopupActionType[] popupActionTypeArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(popupActionTypeArrValues.length), 16));
        for (PopupActionType popupActionType4 : popupActionTypeArrValues) {
            linkedHashMap.put(popupActionType4.desc, popupActionType4);
        }
        mapping = linkedHashMap;
    }

    public static PopupActionType valueOf(String str) {
        return (PopupActionType) Enum.valueOf(PopupActionType.class, str);
    }

    public PopupActionType(String str, int i, String str2) {
        this.desc = str2;
    }
}
