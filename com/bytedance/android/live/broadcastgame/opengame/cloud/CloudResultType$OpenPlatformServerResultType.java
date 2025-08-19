package com.bytedance.android.live.broadcastgame.opengame.cloud;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class CloudResultType$OpenPlatformServerResultType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CloudResultType$OpenPlatformServerResultType[] $VALUES;
    public static final CloudResultType$OpenPlatformServerResultType BadAnonymousCloudCode;
    public static final CloudResultType$OpenPlatformServerResultType BadAppId;
    public static final CloudResultType$OpenPlatformServerResultType BadBaseAppId;
    public static final CloudResultType$OpenPlatformServerResultType BadBaseToken;
    public static final CloudResultType$OpenPlatformServerResultType BadCloudCode;
    public static final CloudResultType$OpenPlatformServerResultType BadCloudToken;
    public static final CloudResultType$OpenPlatformServerResultType BadParams;
    public static final CloudResultType$OpenPlatformServerResultType BadSid;
    public static final CloudResultType$OpenPlatformServerResultType NotFaasFunction;
    public static final CloudResultType$OpenPlatformServerResultType SidNotExist;
    public static final CloudResultType$OpenPlatformServerResultType Success;
    public static final CloudResultType$OpenPlatformServerResultType SystemError;
    public static final CloudResultType$OpenPlatformServerResultType UnknownError;
    public final String errMsg;
    public final int errNo;

    public static EnumEntries<CloudResultType$OpenPlatformServerResultType> getEntries() {
        return $ENTRIES;
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    public final int getErrNo() {
        return this.errNo;
    }

    public static CloudResultType$OpenPlatformServerResultType[] values() {
        return (CloudResultType$OpenPlatformServerResultType[]) $VALUES.clone();
    }

    static {
        CloudResultType$OpenPlatformServerResultType cloudResultType$OpenPlatformServerResultType = new CloudResultType$OpenPlatformServerResultType("Success", 0, 0, "success");
        Success = cloudResultType$OpenPlatformServerResultType;
        CloudResultType$OpenPlatformServerResultType cloudResultType$OpenPlatformServerResultType2 = new CloudResultType$OpenPlatformServerResultType("SystemError", 1, 11000, "system error");
        SystemError = cloudResultType$OpenPlatformServerResultType2;
        CloudResultType$OpenPlatformServerResultType cloudResultType$OpenPlatformServerResultType3 = new CloudResultType$OpenPlatformServerResultType("SidNotExist", 2, 13001, "sid not exist");
        SidNotExist = cloudResultType$OpenPlatformServerResultType3;
        CloudResultType$OpenPlatformServerResultType cloudResultType$OpenPlatformServerResultType4 = new CloudResultType$OpenPlatformServerResultType("BadBaseToken", 3, 13002, "bad base token");
        BadBaseToken = cloudResultType$OpenPlatformServerResultType4;
        CloudResultType$OpenPlatformServerResultType cloudResultType$OpenPlatformServerResultType5 = new CloudResultType$OpenPlatformServerResultType("BadCloudCode", 4, 13003, "bad cloud code");
        BadCloudCode = cloudResultType$OpenPlatformServerResultType5;
        CloudResultType$OpenPlatformServerResultType cloudResultType$OpenPlatformServerResultType6 = new CloudResultType$OpenPlatformServerResultType("BadAnonymousCloudCode", 5, 13004, "bad anonymous cloud code");
        BadAnonymousCloudCode = cloudResultType$OpenPlatformServerResultType6;
        CloudResultType$OpenPlatformServerResultType cloudResultType$OpenPlatformServerResultType7 = new CloudResultType$OpenPlatformServerResultType("NotFaasFunction", 6, 13005, "not available faas function");
        NotFaasFunction = cloudResultType$OpenPlatformServerResultType7;
        CloudResultType$OpenPlatformServerResultType cloudResultType$OpenPlatformServerResultType8 = new CloudResultType$OpenPlatformServerResultType("BadParams", 7, 40014, "bad params");
        BadParams = cloudResultType$OpenPlatformServerResultType8;
        CloudResultType$OpenPlatformServerResultType cloudResultType$OpenPlatformServerResultType9 = new CloudResultType$OpenPlatformServerResultType("BadAppId", 8, 40015, "bad appId");
        BadAppId = cloudResultType$OpenPlatformServerResultType9;
        CloudResultType$OpenPlatformServerResultType cloudResultType$OpenPlatformServerResultType10 = new CloudResultType$OpenPlatformServerResultType("BadCloudToken", 9, 40022, "bad cloud token");
        BadCloudToken = cloudResultType$OpenPlatformServerResultType10;
        CloudResultType$OpenPlatformServerResultType cloudResultType$OpenPlatformServerResultType11 = new CloudResultType$OpenPlatformServerResultType("BadSid", 10, 40023, "bad sid");
        BadSid = cloudResultType$OpenPlatformServerResultType11;
        CloudResultType$OpenPlatformServerResultType cloudResultType$OpenPlatformServerResultType12 = new CloudResultType$OpenPlatformServerResultType("BadBaseAppId", 11, 40026, "bad base appId");
        BadBaseAppId = cloudResultType$OpenPlatformServerResultType12;
        CloudResultType$OpenPlatformServerResultType cloudResultType$OpenPlatformServerResultType13 = new CloudResultType$OpenPlatformServerResultType("UnknownError", 12, -1, "unknown error");
        UnknownError = cloudResultType$OpenPlatformServerResultType13;
        CloudResultType$OpenPlatformServerResultType[] cloudResultType$OpenPlatformServerResultTypeArr = {cloudResultType$OpenPlatformServerResultType, cloudResultType$OpenPlatformServerResultType2, cloudResultType$OpenPlatformServerResultType3, cloudResultType$OpenPlatformServerResultType4, cloudResultType$OpenPlatformServerResultType5, cloudResultType$OpenPlatformServerResultType6, cloudResultType$OpenPlatformServerResultType7, cloudResultType$OpenPlatformServerResultType8, cloudResultType$OpenPlatformServerResultType9, cloudResultType$OpenPlatformServerResultType10, cloudResultType$OpenPlatformServerResultType11, cloudResultType$OpenPlatformServerResultType12, cloudResultType$OpenPlatformServerResultType13};
        $VALUES = cloudResultType$OpenPlatformServerResultTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cloudResultType$OpenPlatformServerResultTypeArr);
    }

    public static CloudResultType$OpenPlatformServerResultType valueOf(String str) {
        return (CloudResultType$OpenPlatformServerResultType) Enum.valueOf(CloudResultType$OpenPlatformServerResultType.class, str);
    }

    public CloudResultType$OpenPlatformServerResultType(String str, int i, int i2, String str2) {
        this.errNo = i2;
        this.errMsg = str2;
    }
}
