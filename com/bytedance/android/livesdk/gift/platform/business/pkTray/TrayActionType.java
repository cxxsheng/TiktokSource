package com.bytedance.android.livesdk.gift.platform.business.pkTray;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class TrayActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TrayActionType[] $VALUES;
    public static final TrayActionType DEFAULT;
    public static final TrayActionType Enter;
    public static final TrayActionType Exit;
    public static final TrayActionType Update;

    public static EnumEntries<TrayActionType> getEntries() {
        return $ENTRIES;
    }

    public static TrayActionType[] values() {
        return (TrayActionType[]) $VALUES.clone();
    }

    static {
        TrayActionType trayActionType = new TrayActionType("DEFAULT", 0);
        DEFAULT = trayActionType;
        TrayActionType trayActionType2 = new TrayActionType("Enter", 1);
        Enter = trayActionType2;
        TrayActionType trayActionType3 = new TrayActionType("Exit", 2);
        Exit = trayActionType3;
        TrayActionType trayActionType4 = new TrayActionType("Update", 3);
        Update = trayActionType4;
        TrayActionType[] trayActionTypeArr = {trayActionType, trayActionType2, trayActionType3, trayActionType4};
        $VALUES = trayActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(trayActionTypeArr);
    }

    public static TrayActionType valueOf(String str) {
        return (TrayActionType) Enum.valueOf(TrayActionType.class, str);
    }

    public TrayActionType(String str, int i) {
    }
}
