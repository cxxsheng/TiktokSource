package com.bytedance.android.blender.base.core.ability;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class BlenderFetchParamsSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BlenderFetchParamsSource[] $VALUES;
    public static final BlenderFetchParamsSource CUSTOM;
    public static final BlenderFetchParamsSource GLOBAL_INFO;
    public static final BlenderFetchParamsSource QUERY;
    public static final BlenderFetchParamsSource QUERY_JSON;
    public static final BlenderFetchParamsSource STATIC;
    public static final BlenderFetchParamsSource UNKNOWN;
    public final String value;

    public static EnumEntries<BlenderFetchParamsSource> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static BlenderFetchParamsSource[] values() {
        return (BlenderFetchParamsSource[]) $VALUES.clone();
    }

    static {
        BlenderFetchParamsSource blenderFetchParamsSource = new BlenderFetchParamsSource("UNKNOWN", 0, "unknown");
        UNKNOWN = blenderFetchParamsSource;
        BlenderFetchParamsSource blenderFetchParamsSource2 = new BlenderFetchParamsSource("STATIC", 1, "static");
        STATIC = blenderFetchParamsSource2;
        BlenderFetchParamsSource blenderFetchParamsSource3 = new BlenderFetchParamsSource("QUERY", 2, "query");
        QUERY = blenderFetchParamsSource3;
        BlenderFetchParamsSource blenderFetchParamsSource4 = new BlenderFetchParamsSource("GLOBAL_INFO", 3, "global_info");
        GLOBAL_INFO = blenderFetchParamsSource4;
        BlenderFetchParamsSource blenderFetchParamsSource5 = new BlenderFetchParamsSource("QUERY_JSON", 4, "query-json");
        QUERY_JSON = blenderFetchParamsSource5;
        BlenderFetchParamsSource blenderFetchParamsSource6 = new BlenderFetchParamsSource("CUSTOM", 5, "custom");
        CUSTOM = blenderFetchParamsSource6;
        BlenderFetchParamsSource[] blenderFetchParamsSourceArr = {blenderFetchParamsSource, blenderFetchParamsSource2, blenderFetchParamsSource3, blenderFetchParamsSource4, blenderFetchParamsSource5, blenderFetchParamsSource6};
        $VALUES = blenderFetchParamsSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(blenderFetchParamsSourceArr);
    }

    public static BlenderFetchParamsSource valueOf(String str) {
        return (BlenderFetchParamsSource) Enum.valueOf(BlenderFetchParamsSource.class, str);
    }

    public BlenderFetchParamsSource(String str, int i, String str2) {
        this.value = str2;
    }
}
