package com.bytedance.android.live.revenuelink.connect.params;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class TimeOutType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TimeOutType[] $VALUES;
    public static final TimeOutType Apply_Time_Out;
    public static final TimeOutType Be_Invite_Time_Out;
    public static final TimeOutType Invite_Time_Out;
    public final String type;

    public static EnumEntries<TimeOutType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static TimeOutType[] values() {
        return (TimeOutType[]) $VALUES.clone();
    }

    static {
        TimeOutType timeOutType = new TimeOutType("Invite_Time_Out", 0, "invite_time_out");
        Invite_Time_Out = timeOutType;
        TimeOutType timeOutType2 = new TimeOutType("Apply_Time_Out", 1, "apply_time_out");
        Apply_Time_Out = timeOutType2;
        TimeOutType timeOutType3 = new TimeOutType("Be_Invite_Time_Out", 2, "be_invite_time_out");
        Be_Invite_Time_Out = timeOutType3;
        TimeOutType[] timeOutTypeArr = {timeOutType, timeOutType2, timeOutType3};
        $VALUES = timeOutTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(timeOutTypeArr);
    }

    public static TimeOutType valueOf(String str) {
        return (TimeOutType) Enum.valueOf(TimeOutType.class, str);
    }

    public TimeOutType(String str, int i, String str2) {
        this.type = str2;
    }
}
