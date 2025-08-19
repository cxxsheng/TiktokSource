package com.bytedance.android.livesdk.interactivity.api.monitorV2.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class HighlevelNoMessageMonitorEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HighlevelNoMessageMonitorEnum[] $VALUES;
    public static final HighlevelNoMessageMonitorEnum MemberDropCount;
    public static final HighlevelNoMessageMonitorEnum MemberFilterCount;
    public static final HighlevelNoMessageMonitorEnum MemberReceiveCount;
    public static final HighlevelNoMessageMonitorEnum MemberShowCount;
    public static final HighlevelNoMessageMonitorEnum NotifyDropCount;
    public static final HighlevelNoMessageMonitorEnum NotifyFilterCount;
    public static final HighlevelNoMessageMonitorEnum NotifyReceiveCount;
    public static final HighlevelNoMessageMonitorEnum NotifyShowCount;
    public final String valueNodeName;

    public static EnumEntries<HighlevelNoMessageMonitorEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getValueNodeName() {
        return this.valueNodeName;
    }

    public static HighlevelNoMessageMonitorEnum[] values() {
        return (HighlevelNoMessageMonitorEnum[]) $VALUES.clone();
    }

    static {
        HighlevelNoMessageMonitorEnum highlevelNoMessageMonitorEnum = new HighlevelNoMessageMonitorEnum("MemberReceiveCount", 0, "member_receive_count");
        MemberReceiveCount = highlevelNoMessageMonitorEnum;
        HighlevelNoMessageMonitorEnum highlevelNoMessageMonitorEnum2 = new HighlevelNoMessageMonitorEnum("MemberDropCount", 1, "member_drop_count");
        MemberDropCount = highlevelNoMessageMonitorEnum2;
        HighlevelNoMessageMonitorEnum highlevelNoMessageMonitorEnum3 = new HighlevelNoMessageMonitorEnum("MemberFilterCount", 2, "member_filter_count");
        MemberFilterCount = highlevelNoMessageMonitorEnum3;
        HighlevelNoMessageMonitorEnum highlevelNoMessageMonitorEnum4 = new HighlevelNoMessageMonitorEnum("MemberShowCount", 3, "member_show_count");
        MemberShowCount = highlevelNoMessageMonitorEnum4;
        HighlevelNoMessageMonitorEnum highlevelNoMessageMonitorEnum5 = new HighlevelNoMessageMonitorEnum("NotifyReceiveCount", 4, "notify_receive_count");
        NotifyReceiveCount = highlevelNoMessageMonitorEnum5;
        HighlevelNoMessageMonitorEnum highlevelNoMessageMonitorEnum6 = new HighlevelNoMessageMonitorEnum("NotifyDropCount", 5, "notify_drop_count");
        NotifyDropCount = highlevelNoMessageMonitorEnum6;
        HighlevelNoMessageMonitorEnum highlevelNoMessageMonitorEnum7 = new HighlevelNoMessageMonitorEnum("NotifyFilterCount", 6, "notify_filter_count");
        NotifyFilterCount = highlevelNoMessageMonitorEnum7;
        HighlevelNoMessageMonitorEnum highlevelNoMessageMonitorEnum8 = new HighlevelNoMessageMonitorEnum("NotifyShowCount", 7, "notify_show_count");
        NotifyShowCount = highlevelNoMessageMonitorEnum8;
        HighlevelNoMessageMonitorEnum[] highlevelNoMessageMonitorEnumArr = {highlevelNoMessageMonitorEnum, highlevelNoMessageMonitorEnum2, highlevelNoMessageMonitorEnum3, highlevelNoMessageMonitorEnum4, highlevelNoMessageMonitorEnum5, highlevelNoMessageMonitorEnum6, highlevelNoMessageMonitorEnum7, highlevelNoMessageMonitorEnum8};
        $VALUES = highlevelNoMessageMonitorEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(highlevelNoMessageMonitorEnumArr);
    }

    public static HighlevelNoMessageMonitorEnum valueOf(String str) {
        return (HighlevelNoMessageMonitorEnum) Enum.valueOf(HighlevelNoMessageMonitorEnum.class, str);
    }

    public HighlevelNoMessageMonitorEnum(String str, int i, String str2) {
        this.valueNodeName = str2;
    }
}
