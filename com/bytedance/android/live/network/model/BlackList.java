package com.bytedance.android.live.network.model;

/* loaded from: classes35.dex */
public class BlackList {
    public static IBlackList LIZ;

    public static IBlackList getBlackList() {
        return LIZ;
    }

    public static void setBlackList(IBlackList iBlackList) {
        LIZ = iBlackList;
    }
}
