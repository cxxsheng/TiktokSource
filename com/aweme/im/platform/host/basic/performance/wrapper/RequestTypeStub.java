package com.aweme.im.platform.host.basic.performance.wrapper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes21.dex */
public final class RequestTypeStub {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RequestTypeStub[] $VALUES;
    public static final RequestTypeStub IDLE;
    public static final RequestTypeStub NORMAL;
    public static final RequestTypeStub P0;
    public static final RequestTypeStub SPARSE;

    public static EnumEntries<RequestTypeStub> getEntries() {
        return $ENTRIES;
    }

    public static RequestTypeStub[] values() {
        return (RequestTypeStub[]) $VALUES.clone();
    }

    static {
        RequestTypeStub requestTypeStub = new RequestTypeStub("P0", 0);
        P0 = requestTypeStub;
        RequestTypeStub requestTypeStub2 = new RequestTypeStub("NORMAL", 1);
        NORMAL = requestTypeStub2;
        RequestTypeStub requestTypeStub3 = new RequestTypeStub("SPARSE", 2);
        SPARSE = requestTypeStub3;
        RequestTypeStub requestTypeStub4 = new RequestTypeStub("IDLE", 3);
        IDLE = requestTypeStub4;
        RequestTypeStub[] requestTypeStubArr = {requestTypeStub, requestTypeStub2, requestTypeStub3, requestTypeStub4};
        $VALUES = requestTypeStubArr;
        $ENTRIES = EnumEntriesKt.enumEntries(requestTypeStubArr);
    }

    public static RequestTypeStub valueOf(String str) {
        return (RequestTypeStub) Enum.valueOf(RequestTypeStub.class, str);
    }

    public RequestTypeStub(String str, int i) {
    }
}
