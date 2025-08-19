package com.bytedance.android.live.revlink.impl.pk.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class AutoMatchSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AutoMatchSource[] $VALUES;
    public static final AutoMatchSource APIClientError;
    public static final AutoMatchSource APIServerError;
    public static final AutoMatchSource ConnectApiFailed;
    public static final AutoMatchSource ConnectionInfoInvalid;
    public static final AutoMatchSource Manual;
    public static final AutoMatchSource MatchSuccess;
    public static final AutoMatchSource MaxWaitTimeOut;
    public static final AutoMatchSource NoneOfMyBusiness;
    public static final AutoMatchSource PollingEnd;
    public static final AutoMatchSource ReceiveDoubleInviteWhenMatching;
    public static final AutoMatchSource ReceiveMultiInviteWhenMatching;
    public static final AutoMatchSource ReceivePrecisionMatchMsg;
    public static final AutoMatchSource ReceiveReplyWhenMatching;

    public static EnumEntries<AutoMatchSource> getEntries() {
        return $ENTRIES;
    }

    public static AutoMatchSource[] values() {
        return (AutoMatchSource[]) $VALUES.clone();
    }

    static {
        AutoMatchSource autoMatchSource = new AutoMatchSource("NoneOfMyBusiness", 0);
        NoneOfMyBusiness = autoMatchSource;
        AutoMatchSource autoMatchSource2 = new AutoMatchSource("MaxWaitTimeOut", 1);
        MaxWaitTimeOut = autoMatchSource2;
        AutoMatchSource autoMatchSource3 = new AutoMatchSource("PollingEnd", 2);
        PollingEnd = autoMatchSource3;
        AutoMatchSource autoMatchSource4 = new AutoMatchSource("MatchSuccess", 3);
        MatchSuccess = autoMatchSource4;
        AutoMatchSource autoMatchSource5 = new AutoMatchSource("APIServerError", 4);
        APIServerError = autoMatchSource5;
        AutoMatchSource autoMatchSource6 = new AutoMatchSource("APIClientError", 5);
        APIClientError = autoMatchSource6;
        AutoMatchSource autoMatchSource7 = new AutoMatchSource("ConnectionInfoInvalid", 6);
        ConnectionInfoInvalid = autoMatchSource7;
        AutoMatchSource autoMatchSource8 = new AutoMatchSource("ConnectApiFailed", 7);
        ConnectApiFailed = autoMatchSource8;
        AutoMatchSource autoMatchSource9 = new AutoMatchSource("Manual", 8);
        Manual = autoMatchSource9;
        AutoMatchSource autoMatchSource10 = new AutoMatchSource("ReceiveReplyWhenMatching", 9);
        ReceiveReplyWhenMatching = autoMatchSource10;
        AutoMatchSource autoMatchSource11 = new AutoMatchSource("ReceiveMultiInviteWhenMatching", 10);
        ReceiveMultiInviteWhenMatching = autoMatchSource11;
        AutoMatchSource autoMatchSource12 = new AutoMatchSource("ReceiveDoubleInviteWhenMatching", 11);
        ReceiveDoubleInviteWhenMatching = autoMatchSource12;
        AutoMatchSource autoMatchSource13 = new AutoMatchSource("ReceivePrecisionMatchMsg", 12);
        ReceivePrecisionMatchMsg = autoMatchSource13;
        AutoMatchSource[] autoMatchSourceArr = {autoMatchSource, autoMatchSource2, autoMatchSource3, autoMatchSource4, autoMatchSource5, autoMatchSource6, autoMatchSource7, autoMatchSource8, autoMatchSource9, autoMatchSource10, autoMatchSource11, autoMatchSource12, autoMatchSource13};
        $VALUES = autoMatchSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(autoMatchSourceArr);
    }

    public static AutoMatchSource valueOf(String str) {
        return (AutoMatchSource) Enum.valueOf(AutoMatchSource.class, str);
    }

    public AutoMatchSource(String str, int i) {
    }
}
