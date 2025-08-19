package com.bytedance.android.gamecp.base.network;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class NetWorkStatusCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NetWorkStatusCode[] $VALUES;
    public static final NetWorkStatusCode NOT_SUPPORT_FORIGNER;
    public static final NetWorkStatusCode SUCCESS;
    public final int value;

    public static EnumEntries<NetWorkStatusCode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static NetWorkStatusCode[] values() {
        return (NetWorkStatusCode[]) $VALUES.clone();
    }

    static {
        NetWorkStatusCode netWorkStatusCode = new NetWorkStatusCode("SUCCESS", 0, CameraPositionSearchWaitTime.DEFAULT);
        SUCCESS = netWorkStatusCode;
        NetWorkStatusCode netWorkStatusCode2 = new NetWorkStatusCode("NOT_SUPPORT_FORIGNER", 1, 4014671);
        NOT_SUPPORT_FORIGNER = netWorkStatusCode2;
        NetWorkStatusCode[] netWorkStatusCodeArr = {netWorkStatusCode, netWorkStatusCode2};
        $VALUES = netWorkStatusCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(netWorkStatusCodeArr);
    }

    public static NetWorkStatusCode valueOf(String str) {
        return (NetWorkStatusCode) Enum.valueOf(NetWorkStatusCode.class, str);
    }

    public NetWorkStatusCode(String str, int i, int i2) {
        this.value = i2;
    }
}
