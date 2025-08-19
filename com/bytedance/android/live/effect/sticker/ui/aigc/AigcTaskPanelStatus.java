package com.bytedance.android.live.effect.sticker.ui.aigc;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class AigcTaskPanelStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AigcTaskPanelStatus[] $VALUES;
    public static final AigcTaskPanelStatus Default;
    public static final AigcTaskPanelStatus Done;
    public static final AigcTaskPanelStatus Ready;
    public static final AigcTaskPanelStatus Running;

    public static EnumEntries<AigcTaskPanelStatus> getEntries() {
        return $ENTRIES;
    }

    public static AigcTaskPanelStatus[] values() {
        return (AigcTaskPanelStatus[]) $VALUES.clone();
    }

    static {
        AigcTaskPanelStatus aigcTaskPanelStatus = new AigcTaskPanelStatus("Default", 0);
        Default = aigcTaskPanelStatus;
        AigcTaskPanelStatus aigcTaskPanelStatus2 = new AigcTaskPanelStatus("Ready", 1);
        Ready = aigcTaskPanelStatus2;
        AigcTaskPanelStatus aigcTaskPanelStatus3 = new AigcTaskPanelStatus("Running", 2);
        Running = aigcTaskPanelStatus3;
        AigcTaskPanelStatus aigcTaskPanelStatus4 = new AigcTaskPanelStatus("Done", 3);
        Done = aigcTaskPanelStatus4;
        AigcTaskPanelStatus[] aigcTaskPanelStatusArr = {aigcTaskPanelStatus, aigcTaskPanelStatus2, aigcTaskPanelStatus3, aigcTaskPanelStatus4};
        $VALUES = aigcTaskPanelStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aigcTaskPanelStatusArr);
    }

    public static AigcTaskPanelStatus valueOf(String str) {
        return (AigcTaskPanelStatus) Enum.valueOf(AigcTaskPanelStatus.class, str);
    }

    public AigcTaskPanelStatus(String str, int i) {
    }
}
