package com.bytedance.android.live.browser.jsbridge.newmethods;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ShareType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShareType[] $VALUES;
    public static final ShareType Champion;
    public static final ShareType MatchSituation;
    public static final ShareType PaidLivePackage;
    public static final ShareType PaidLiveTicket;
    public static final ShareType Prediction;
    public static final ShareType ReceiveShareTicket;
    public static final ShareType Unknown;
    public final int type;

    public static EnumEntries<ShareType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ShareType[] values() {
        return (ShareType[]) $VALUES.clone();
    }

    static {
        ShareType shareType = new ShareType("Unknown", 0, 0);
        Unknown = shareType;
        ShareType shareType2 = new ShareType("Champion", 1, 1);
        Champion = shareType2;
        ShareType shareType3 = new ShareType("Prediction", 2, 2);
        Prediction = shareType3;
        ShareType shareType4 = new ShareType("MatchSituation", 3, 3);
        MatchSituation = shareType4;
        ShareType shareType5 = new ShareType("PaidLivePackage", 4, 6);
        PaidLivePackage = shareType5;
        ShareType shareType6 = new ShareType("ReceiveShareTicket", 5, 8);
        ReceiveShareTicket = shareType6;
        ShareType shareType7 = new ShareType("PaidLiveTicket", 6, 9);
        PaidLiveTicket = shareType7;
        ShareType[] shareTypeArr = {shareType, shareType2, shareType3, shareType4, shareType5, shareType6, shareType7};
        $VALUES = shareTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shareTypeArr);
    }

    public static ShareType valueOf(String str) {
        return (ShareType) Enum.valueOf(ShareType.class, str);
    }

    public ShareType(String str, int i, int i2) {
        this.type = i2;
    }
}
