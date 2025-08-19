package com.bytedance.android.livesdk.config.setting;

import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class NewCommonSlotOpt {
    public static final NewCommonSlotOpt LIZ = new NewCommonSlotOpt();

    @JvmStatic
    public static final boolean LIZ() {
        return !LIZIZ();
    }

    public final boolean forceMiniAppStartParams() {
        return LiveInfraSettingKeys.LIVE_NEW_TOOLBAR_FUNCTION_CHANGE.getValue().LIZJ();
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        Boolean value = LiveInfraSettingKeys.LIVE_NEW_COMMON_SLOT.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @JvmStatic
    public static final boolean stopToolbarManager() {
        Boolean value = LiveInfraSettingKeys.LIVE_STOP_TOOLBAR_MANAGER_SHOW_DISMISS.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }
}
