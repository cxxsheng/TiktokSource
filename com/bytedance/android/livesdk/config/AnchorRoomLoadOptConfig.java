package com.bytedance.android.livesdk.config;

import kotlin.jvm.JvmStatic;

/* loaded from: classes34.dex */
public final class AnchorRoomLoadOptConfig {
    public static final AnchorRoomLoadOptConfig INSTANCE = new AnchorRoomLoadOptConfig();
    public static boolean LIZ;

    public final boolean isAnchor() {
        return LIZ;
    }

    @JvmStatic
    public static final boolean openOpt() {
        if (new SSettingKey<Integer>() { // from class: X.04U0
        }.getValue().intValue() > 0 && LIZ) {
            return true;
        }
        return false;
    }
}
