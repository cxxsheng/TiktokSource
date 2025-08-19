package com.bytedance.android.livesdk.link.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ISurvivalInfoRef$AnchorStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ISurvivalInfoRef$AnchorStatus[] $VALUES;
    public static final ISurvivalInfoRef$AnchorStatus Default;
    public static final ISurvivalInfoRef$AnchorStatus Out;

    public static EnumEntries<ISurvivalInfoRef$AnchorStatus> getEntries() {
        return $ENTRIES;
    }

    public static ISurvivalInfoRef$AnchorStatus[] values() {
        return (ISurvivalInfoRef$AnchorStatus[]) $VALUES.clone();
    }

    static {
        ISurvivalInfoRef$AnchorStatus iSurvivalInfoRef$AnchorStatus = new ISurvivalInfoRef$AnchorStatus("Default", 0);
        Default = iSurvivalInfoRef$AnchorStatus;
        ISurvivalInfoRef$AnchorStatus iSurvivalInfoRef$AnchorStatus2 = new ISurvivalInfoRef$AnchorStatus("Out", 1);
        Out = iSurvivalInfoRef$AnchorStatus2;
        ISurvivalInfoRef$AnchorStatus[] iSurvivalInfoRef$AnchorStatusArr = {iSurvivalInfoRef$AnchorStatus, iSurvivalInfoRef$AnchorStatus2};
        $VALUES = iSurvivalInfoRef$AnchorStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iSurvivalInfoRef$AnchorStatusArr);
    }

    public static ISurvivalInfoRef$AnchorStatus valueOf(String str) {
        return (ISurvivalInfoRef$AnchorStatus) Enum.valueOf(ISurvivalInfoRef$AnchorStatus.class, str);
    }

    public ISurvivalInfoRef$AnchorStatus(String str, int i) {
    }
}
