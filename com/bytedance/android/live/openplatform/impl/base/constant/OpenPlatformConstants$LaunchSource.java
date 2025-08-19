package com.bytedance.android.live.openplatform.impl.base.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class OpenPlatformConstants$LaunchSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OpenPlatformConstants$LaunchSource[] $VALUES;
    public static final OpenPlatformConstants$LaunchSource Panel;
    public static final OpenPlatformConstants$LaunchSource Scan;
    public final long value;

    public static EnumEntries<OpenPlatformConstants$LaunchSource> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static OpenPlatformConstants$LaunchSource[] values() {
        return (OpenPlatformConstants$LaunchSource[]) $VALUES.clone();
    }

    static {
        OpenPlatformConstants$LaunchSource openPlatformConstants$LaunchSource = new OpenPlatformConstants$LaunchSource("Panel", 0, 1L);
        Panel = openPlatformConstants$LaunchSource;
        OpenPlatformConstants$LaunchSource openPlatformConstants$LaunchSource2 = new OpenPlatformConstants$LaunchSource("Scan", 1, 2L);
        Scan = openPlatformConstants$LaunchSource2;
        OpenPlatformConstants$LaunchSource[] openPlatformConstants$LaunchSourceArr = {openPlatformConstants$LaunchSource, openPlatformConstants$LaunchSource2};
        $VALUES = openPlatformConstants$LaunchSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(openPlatformConstants$LaunchSourceArr);
    }

    public static OpenPlatformConstants$LaunchSource valueOf(String str) {
        return (OpenPlatformConstants$LaunchSource) Enum.valueOf(OpenPlatformConstants$LaunchSource.class, str);
    }

    public OpenPlatformConstants$LaunchSource(String str, int i, long j) {
        this.value = j;
    }
}
