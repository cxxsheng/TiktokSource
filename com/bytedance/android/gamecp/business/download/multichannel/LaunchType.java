package com.bytedance.android.gamecp.business.download.multichannel;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LaunchType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LaunchType[] $VALUES;
    public static final LaunchType NO_SCHEMA;
    public static final LaunchType SCHEMA_PACKAGE;
    public static final LaunchType SCHEMA_SCHEMA;
    public final String type;

    public static EnumEntries<LaunchType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static LaunchType[] values() {
        return (LaunchType[]) $VALUES.clone();
    }

    static {
        LaunchType launchType = new LaunchType("SCHEMA_SCHEMA", 0, ProfileManager.VERSION);
        SCHEMA_SCHEMA = launchType;
        LaunchType launchType2 = new LaunchType("SCHEMA_PACKAGE", 1, "2");
        SCHEMA_PACKAGE = launchType2;
        LaunchType launchType3 = new LaunchType("NO_SCHEMA", 2, "3");
        NO_SCHEMA = launchType3;
        LaunchType[] launchTypeArr = {launchType, launchType2, launchType3};
        $VALUES = launchTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(launchTypeArr);
    }

    public static LaunchType valueOf(String str) {
        return (LaunchType) Enum.valueOf(LaunchType.class, str);
    }

    public LaunchType(String str, int i, String str2) {
        this.type = str2;
    }
}
