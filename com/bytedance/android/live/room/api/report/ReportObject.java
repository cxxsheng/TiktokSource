package com.bytedance.android.live.room.api.report;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class ReportObject {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReportObject[] $VALUES;
    public static final ReportObject ChannelLink;
    public static final ReportObject Comment;
    public static final ReportObject DHXT_Link_OR_PK;
    public static final ReportObject DH_Anchor;

    @Deprecated(message = "火山已经融合进抖音")
    public static final ReportObject Hotsoon_Or_Vigo;

    @Deprecated(message = "不再支持Ppx")
    public static final ReportObject PPX;
    public static final ReportObject User;

    @Deprecated(message = "不再支持西头")
    public static final ReportObject XT;

    @Deprecated(message = "不再支持西头")
    public static final ReportObject XT_Anchor_OR_XT_No_Link_PK;

    public static EnumEntries<ReportObject> getEntries() {
        return $ENTRIES;
    }

    public static ReportObject[] values() {
        return (ReportObject[]) $VALUES.clone();
    }

    static {
        ReportObject reportObject = new ReportObject("DHXT_Link_OR_PK", 0);
        DHXT_Link_OR_PK = reportObject;
        ReportObject reportObject2 = new ReportObject("XT_Anchor_OR_XT_No_Link_PK", 1);
        XT_Anchor_OR_XT_No_Link_PK = reportObject2;
        ReportObject reportObject3 = new ReportObject("DH_Anchor", 2);
        DH_Anchor = reportObject3;
        ReportObject reportObject4 = new ReportObject("Comment", 3);
        Comment = reportObject4;
        ReportObject reportObject5 = new ReportObject("ChannelLink", 4);
        ChannelLink = reportObject5;
        ReportObject reportObject6 = new ReportObject("PPX", 5);
        PPX = reportObject6;
        ReportObject reportObject7 = new ReportObject("XT", 6);
        XT = reportObject7;
        ReportObject reportObject8 = new ReportObject("Hotsoon_Or_Vigo", 7);
        Hotsoon_Or_Vigo = reportObject8;
        ReportObject reportObject9 = new ReportObject("User", 8);
        User = reportObject9;
        ReportObject[] reportObjectArr = {reportObject, reportObject2, reportObject3, reportObject4, reportObject5, reportObject6, reportObject7, reportObject8, reportObject9};
        $VALUES = reportObjectArr;
        $ENTRIES = EnumEntriesKt.enumEntries(reportObjectArr);
    }

    public static ReportObject valueOf(String str) {
        return (ReportObject) Enum.valueOf(ReportObject.class, str);
    }

    public ReportObject(String str, int i) {
    }
}
