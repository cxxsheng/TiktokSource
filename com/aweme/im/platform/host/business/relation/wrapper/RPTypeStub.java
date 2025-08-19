package com.aweme.im.platform.host.business.relation.wrapper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RPTypeStub {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RPTypeStub[] $VALUES;
    public static final RPTypeStub NIL;
    public static final RPTypeStub RP;
    public static final RPTypeStub RPM;

    public static EnumEntries<RPTypeStub> getEntries() {
        return $ENTRIES;
    }

    public static RPTypeStub[] values() {
        return (RPTypeStub[]) $VALUES.clone();
    }

    static {
        RPTypeStub rPTypeStub = new RPTypeStub("RP", 0);
        RP = rPTypeStub;
        RPTypeStub rPTypeStub2 = new RPTypeStub("RPM", 1);
        RPM = rPTypeStub2;
        RPTypeStub rPTypeStub3 = new RPTypeStub("NIL", 2);
        NIL = rPTypeStub3;
        RPTypeStub[] rPTypeStubArr = {rPTypeStub, rPTypeStub2, rPTypeStub3};
        $VALUES = rPTypeStubArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rPTypeStubArr);
    }

    public static RPTypeStub valueOf(String str) {
        return (RPTypeStub) Enum.valueOf(RPTypeStub.class, str);
    }

    public RPTypeStub(String str, int i) {
    }
}
