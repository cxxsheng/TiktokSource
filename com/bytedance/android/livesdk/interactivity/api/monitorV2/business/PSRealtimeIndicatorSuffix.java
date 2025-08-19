package com.bytedance.android.livesdk.interactivity.api.monitorV2.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PSRealtimeIndicatorSuffix {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PSRealtimeIndicatorSuffix[] $VALUES;
    public static final PSRealtimeIndicatorSuffix PRIORITY_SHOW_DELAY;
    public static final PSRealtimeIndicatorSuffix RECEIVE_COUNT;
    public static final PSRealtimeIndicatorSuffix SHOW_COUNT;
    public static final PSRealtimeIndicatorSuffix SHOW_DELAY;
    public final String indicator;

    public static EnumEntries<PSRealtimeIndicatorSuffix> getEntries() {
        return $ENTRIES;
    }

    public final String getIndicator() {
        return this.indicator;
    }

    public static PSRealtimeIndicatorSuffix[] values() {
        return (PSRealtimeIndicatorSuffix[]) $VALUES.clone();
    }

    static {
        PSRealtimeIndicatorSuffix pSRealtimeIndicatorSuffix = new PSRealtimeIndicatorSuffix("RECEIVE_COUNT", 0, "_receive_count");
        RECEIVE_COUNT = pSRealtimeIndicatorSuffix;
        PSRealtimeIndicatorSuffix pSRealtimeIndicatorSuffix2 = new PSRealtimeIndicatorSuffix("SHOW_COUNT", 1, "_show_count");
        SHOW_COUNT = pSRealtimeIndicatorSuffix2;
        PSRealtimeIndicatorSuffix pSRealtimeIndicatorSuffix3 = new PSRealtimeIndicatorSuffix("SHOW_DELAY", 2, "_show_delay_avg");
        SHOW_DELAY = pSRealtimeIndicatorSuffix3;
        PSRealtimeIndicatorSuffix pSRealtimeIndicatorSuffix4 = new PSRealtimeIndicatorSuffix("PRIORITY_SHOW_DELAY", 3, "_priority_show_delay");
        PRIORITY_SHOW_DELAY = pSRealtimeIndicatorSuffix4;
        PSRealtimeIndicatorSuffix[] pSRealtimeIndicatorSuffixArr = {pSRealtimeIndicatorSuffix, pSRealtimeIndicatorSuffix2, pSRealtimeIndicatorSuffix3, pSRealtimeIndicatorSuffix4};
        $VALUES = pSRealtimeIndicatorSuffixArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pSRealtimeIndicatorSuffixArr);
    }

    public static PSRealtimeIndicatorSuffix valueOf(String str) {
        return (PSRealtimeIndicatorSuffix) Enum.valueOf(PSRealtimeIndicatorSuffix.class, str);
    }

    public PSRealtimeIndicatorSuffix(String str, int i, String str2) {
        this.indicator = str2;
    }
}
