package com.bytedance.android.livesdk.gift.platform.core.preview.view;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class PanelOperateStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PanelOperateStatus[] $VALUES;
    public static final PanelOperateStatus Idle;
    public static final PanelOperateStatus Operate;

    public static EnumEntries<PanelOperateStatus> getEntries() {
        return $ENTRIES;
    }

    public static PanelOperateStatus[] values() {
        return (PanelOperateStatus[]) $VALUES.clone();
    }

    static {
        PanelOperateStatus panelOperateStatus = new PanelOperateStatus("Idle", 0);
        Idle = panelOperateStatus;
        PanelOperateStatus panelOperateStatus2 = new PanelOperateStatus("Operate", 1);
        Operate = panelOperateStatus2;
        PanelOperateStatus[] panelOperateStatusArr = {panelOperateStatus, panelOperateStatus2};
        $VALUES = panelOperateStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(panelOperateStatusArr);
    }

    public static PanelOperateStatus valueOf(String str) {
        return (PanelOperateStatus) Enum.valueOf(PanelOperateStatus.class, str);
    }

    public PanelOperateStatus(String str, int i) {
    }
}
