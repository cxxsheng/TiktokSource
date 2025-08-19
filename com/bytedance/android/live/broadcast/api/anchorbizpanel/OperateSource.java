package com.bytedance.android.live.broadcast.api.anchorbizpanel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class OperateSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OperateSource[] $VALUES;
    public static final OperateSource GESTURE;
    public static final OperateSource PROFILE_ABNORMAL_REMIND;
    public static final OperateSource PROFILE_DATA;
    public final String value;

    public static EnumEntries<OperateSource> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static OperateSource[] values() {
        return (OperateSource[]) $VALUES.clone();
    }

    static {
        OperateSource operateSource = new OperateSource("GESTURE", 0, "gesture");
        GESTURE = operateSource;
        OperateSource operateSource2 = new OperateSource("PROFILE_DATA", 1, "profile_data");
        PROFILE_DATA = operateSource2;
        OperateSource operateSource3 = new OperateSource("PROFILE_ABNORMAL_REMIND", 2, "profile_abnormal_remind");
        PROFILE_ABNORMAL_REMIND = operateSource3;
        OperateSource[] operateSourceArr = {operateSource, operateSource2, operateSource3};
        $VALUES = operateSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(operateSourceArr);
    }

    public static OperateSource valueOf(String str) {
        return (OperateSource) Enum.valueOf(OperateSource.class, str);
    }

    public OperateSource(String str, int i, String str2) {
        this.value = str2;
    }
}
