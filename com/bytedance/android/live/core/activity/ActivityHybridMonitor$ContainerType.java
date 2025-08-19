package com.bytedance.android.live.core.activity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ActivityHybridMonitor$ContainerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActivityHybridMonitor$ContainerType[] $VALUES;
    public static final ActivityHybridMonitor$ContainerType LYNX;
    public static final ActivityHybridMonitor$ContainerType OTHER;
    public static final ActivityHybridMonitor$ContainerType WEB;
    public final String type;

    public static EnumEntries<ActivityHybridMonitor$ContainerType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static ActivityHybridMonitor$ContainerType[] values() {
        return (ActivityHybridMonitor$ContainerType[]) $VALUES.clone();
    }

    static {
        ActivityHybridMonitor$ContainerType activityHybridMonitor$ContainerType = new ActivityHybridMonitor$ContainerType("WEB", 0, "web");
        WEB = activityHybridMonitor$ContainerType;
        ActivityHybridMonitor$ContainerType activityHybridMonitor$ContainerType2 = new ActivityHybridMonitor$ContainerType("LYNX", 1, "lynx");
        LYNX = activityHybridMonitor$ContainerType2;
        ActivityHybridMonitor$ContainerType activityHybridMonitor$ContainerType3 = new ActivityHybridMonitor$ContainerType("OTHER", 2, "other");
        OTHER = activityHybridMonitor$ContainerType3;
        ActivityHybridMonitor$ContainerType[] activityHybridMonitor$ContainerTypeArr = {activityHybridMonitor$ContainerType, activityHybridMonitor$ContainerType2, activityHybridMonitor$ContainerType3};
        $VALUES = activityHybridMonitor$ContainerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(activityHybridMonitor$ContainerTypeArr);
    }

    public static ActivityHybridMonitor$ContainerType valueOf(String str) {
        return (ActivityHybridMonitor$ContainerType) Enum.valueOf(ActivityHybridMonitor$ContainerType.class, str);
    }

    public ActivityHybridMonitor$ContainerType(String str, int i, String str2) {
        this.type = str2;
    }
}
