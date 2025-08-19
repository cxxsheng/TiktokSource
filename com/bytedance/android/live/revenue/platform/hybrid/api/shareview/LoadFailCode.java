package com.bytedance.android.live.revenue.platform.hybrid.api.shareview;

import X.C714140Rt3;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.ranges.RangesKt___RangesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class LoadFailCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadFailCode[] $VALUES;
    public static final LoadFailCode CompLoadFailed;
    public static final C714140Rt3 Companion;
    public static final LoadFailCode SharerCreateFailed;
    public static final LoadFailCode SharerNotSupported;
    public static final LoadFailCode SharerReleased;
    public static final LoadFailCode Unknown;
    public static final Map<Integer, LoadFailCode> map;
    public final int code;

    public static EnumEntries<LoadFailCode> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static LoadFailCode[] values() {
        return (LoadFailCode[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0Rt3] */
    static {
        LoadFailCode loadFailCode = new LoadFailCode("Unknown", 0, 0);
        Unknown = loadFailCode;
        LoadFailCode loadFailCode2 = new LoadFailCode("CompLoadFailed", 1, 1);
        CompLoadFailed = loadFailCode2;
        LoadFailCode loadFailCode3 = new LoadFailCode("SharerCreateFailed", 2, 2);
        SharerCreateFailed = loadFailCode3;
        LoadFailCode loadFailCode4 = new LoadFailCode("SharerNotSupported", 3, 3);
        SharerNotSupported = loadFailCode4;
        LoadFailCode loadFailCode5 = new LoadFailCode("SharerReleased", 4, 4);
        SharerReleased = loadFailCode5;
        LoadFailCode[] loadFailCodeArr = {loadFailCode, loadFailCode2, loadFailCode3, loadFailCode4, loadFailCode5};
        $VALUES = loadFailCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadFailCodeArr);
        Companion = new Object() { // from class: X.0Rt3
        };
        LoadFailCode[] loadFailCodeArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(loadFailCodeArrValues.length), 16));
        for (LoadFailCode loadFailCode6 : loadFailCodeArrValues) {
            linkedHashMap.put(Integer.valueOf(loadFailCode6.code), loadFailCode6);
        }
        map = linkedHashMap;
    }

    public static LoadFailCode valueOf(String str) {
        return (LoadFailCode) Enum.valueOf(LoadFailCode.class, str);
    }

    public LoadFailCode(String str, int i, int i2) {
        this.code = i2;
    }
}
