package com.bytedance.android.ec.core.monitor.process;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ProcessDomain {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ProcessDomain[] $VALUES;
    public static final ProcessDomain LIVE;

    public static EnumEntries<ProcessDomain> getEntries() {
        return $ENTRIES;
    }

    public static ProcessDomain[] values() {
        return (ProcessDomain[]) $VALUES.clone();
    }

    static {
        ProcessDomain processDomain = new ProcessDomain();
        LIVE = processDomain;
        ProcessDomain[] processDomainArr = {processDomain};
        $VALUES = processDomainArr;
        $ENTRIES = EnumEntriesKt.enumEntries(processDomainArr);
    }

    public static ProcessDomain valueOf(String str) {
        return (ProcessDomain) Enum.valueOf(ProcessDomain.class, str);
    }
}
