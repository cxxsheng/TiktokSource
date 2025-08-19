package com.bytedance.android.live.broadcastgame.opengame.cloud;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class CloudResultType$ClientResultType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CloudResultType$ClientResultType[] $VALUES;
    public static final CloudResultType$ClientResultType NetworkError;
    public static final CloudResultType$ClientResultType NetworkTimeOut;
    public static final CloudResultType$ClientResultType NetworkUnavailable;
    public static final CloudResultType$ClientResultType NotLogin;
    public static final CloudResultType$ClientResultType ServerError;
    public static final CloudResultType$ClientResultType Success;
    public final String errMsg;
    public final int errNo;

    public static EnumEntries<CloudResultType$ClientResultType> getEntries() {
        return $ENTRIES;
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    public final int getErrNo() {
        return this.errNo;
    }

    public static CloudResultType$ClientResultType[] values() {
        return (CloudResultType$ClientResultType[]) $VALUES.clone();
    }

    static {
        CloudResultType$ClientResultType cloudResultType$ClientResultType = new CloudResultType$ClientResultType("Success", 0, "success", 0);
        Success = cloudResultType$ClientResultType;
        CloudResultType$ClientResultType cloudResultType$ClientResultType2 = new CloudResultType$ClientResultType("NetworkUnavailable", 1, "Network Error Occur:%s, status code = %s", 40000);
        NetworkUnavailable = cloudResultType$ClientResultType2;
        CloudResultType$ClientResultType cloudResultType$ClientResultType3 = new CloudResultType$ClientResultType("NetworkError", 2, "Network Error Occur:%s, errNo = %s", 40000);
        NetworkError = cloudResultType$ClientResultType3;
        CloudResultType$ClientResultType cloudResultType$ClientResultType4 = new CloudResultType$ClientResultType("NotLogin", 3, "User Doesn't Login", 40006);
        NotLogin = cloudResultType$ClientResultType4;
        CloudResultType$ClientResultType cloudResultType$ClientResultType5 = new CloudResultType$ClientResultType("NetworkTimeOut", 4, "Network Request Timeout", 40015);
        NetworkTimeOut = cloudResultType$ClientResultType5;
        CloudResultType$ClientResultType cloudResultType$ClientResultType6 = new CloudResultType$ClientResultType("ServerError", 5, "Internal Error Occur, server error:%s, errNo = %s", 50001);
        ServerError = cloudResultType$ClientResultType6;
        CloudResultType$ClientResultType[] cloudResultType$ClientResultTypeArr = {cloudResultType$ClientResultType, cloudResultType$ClientResultType2, cloudResultType$ClientResultType3, cloudResultType$ClientResultType4, cloudResultType$ClientResultType5, cloudResultType$ClientResultType6};
        $VALUES = cloudResultType$ClientResultTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cloudResultType$ClientResultTypeArr);
    }

    public static CloudResultType$ClientResultType valueOf(String str) {
        return (CloudResultType$ClientResultType) Enum.valueOf(CloudResultType$ClientResultType.class, str);
    }

    public CloudResultType$ClientResultType(String str, int i, String str2, int i2) {
        this.errMsg = str2;
        this.errNo = i2;
    }
}
