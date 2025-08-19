package com.bytedance.android.live.config.setting;

import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.livesdk.config.LIVE_DYNAMIC_TOOLBAR_MODIFY_LINKMIC;
import com.bytedance.android.livesdk.config.SSettingKey;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class ToolbarDynamicConfig {
    public static final ToolbarDynamicConfig INSTANCE = new ToolbarDynamicConfig();

    @JvmStatic
    public static final boolean isLinkmicOpen() {
        Boolean value = LIVE_DYNAMIC_TOOLBAR_MODIFY_LINKMIC.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @JvmStatic
    public static final boolean isRoomChannelDynamic() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0OnG
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @JvmStatic
    public static final boolean isV1Open() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0OnH
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    public final boolean isLinkmicOpenV2() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0Oma
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @JvmStatic
    public static final boolean useNewLoad(boolean z) {
        if (z) {
            return false;
        }
        Boolean value = LiveInfraSettingKeys.LIVE_DYNAMIC_TOOLBAR_MODIFY_PERMUTATION.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }
}
