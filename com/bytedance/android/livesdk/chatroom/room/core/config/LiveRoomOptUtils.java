package com.bytedance.android.livesdk.chatroom.room.core.config;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.model.LiveRoomOptConfig;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LiveRoomOptUtils {
    public static final LiveRoomOptUtils LIZ = new LiveRoomOptUtils();

    @JvmStatic
    public static final boolean enableRoomLog() {
        LIZ.getClass();
        LiveRoomOptConfig value = new SSettingKey<LiveRoomOptConfig>() { // from class: X.04Pj
            {
                new LiveRoomOptConfig();
                new LiveRoomOptConfig();
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.getEnableRoomLog();
    }
}
