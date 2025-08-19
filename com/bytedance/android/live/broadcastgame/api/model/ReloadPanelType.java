package com.bytedance.android.live.broadcastgame.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ReloadPanelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReloadPanelType[] $VALUES;
    public static final ReloadPanelType FROM_CAHCE;
    public static final ReloadPanelType FROM_SEVER;
    public static final ReloadPanelType NOT_RELOAD;

    public static EnumEntries<ReloadPanelType> getEntries() {
        return $ENTRIES;
    }

    public static ReloadPanelType[] values() {
        return (ReloadPanelType[]) $VALUES.clone();
    }

    static {
        ReloadPanelType reloadPanelType = new ReloadPanelType("FROM_CAHCE", 0);
        FROM_CAHCE = reloadPanelType;
        ReloadPanelType reloadPanelType2 = new ReloadPanelType("FROM_SEVER", 1);
        FROM_SEVER = reloadPanelType2;
        ReloadPanelType reloadPanelType3 = new ReloadPanelType("NOT_RELOAD", 2);
        NOT_RELOAD = reloadPanelType3;
        ReloadPanelType[] reloadPanelTypeArr = {reloadPanelType, reloadPanelType2, reloadPanelType3};
        $VALUES = reloadPanelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(reloadPanelTypeArr);
    }

    public static ReloadPanelType valueOf(String str) {
        return (ReloadPanelType) Enum.valueOf(ReloadPanelType.class, str);
    }

    public ReloadPanelType(String str, int i) {
    }
}
