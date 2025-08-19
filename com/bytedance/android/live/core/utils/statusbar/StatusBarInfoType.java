package com.bytedance.android.live.core.utils.statusbar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class StatusBarInfoType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StatusBarInfoType[] $VALUES;
    public static final StatusBarInfoType HIDE_STATUSBAR;
    public static final StatusBarInfoType STATUSBAR_HEIGHT;
    public static final StatusBarInfoType STE_STATUSBAR_HEIGHT;

    public static EnumEntries<StatusBarInfoType> getEntries() {
        return $ENTRIES;
    }

    public static StatusBarInfoType[] values() {
        return (StatusBarInfoType[]) $VALUES.clone();
    }

    static {
        StatusBarInfoType statusBarInfoType = new StatusBarInfoType("STATUSBAR_HEIGHT", 0);
        STATUSBAR_HEIGHT = statusBarInfoType;
        StatusBarInfoType statusBarInfoType2 = new StatusBarInfoType("HIDE_STATUSBAR", 1);
        HIDE_STATUSBAR = statusBarInfoType2;
        StatusBarInfoType statusBarInfoType3 = new StatusBarInfoType("STE_STATUSBAR_HEIGHT", 2);
        STE_STATUSBAR_HEIGHT = statusBarInfoType3;
        StatusBarInfoType[] statusBarInfoTypeArr = {statusBarInfoType, statusBarInfoType2, statusBarInfoType3};
        $VALUES = statusBarInfoTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(statusBarInfoTypeArr);
    }

    public static StatusBarInfoType valueOf(String str) {
        return (StatusBarInfoType) Enum.valueOf(StatusBarInfoType.class, str);
    }

    public StatusBarInfoType(String str, int i) {
    }
}
