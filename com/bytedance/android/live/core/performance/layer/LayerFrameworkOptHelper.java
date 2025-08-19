package com.bytedance.android.live.core.performance.layer;

import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;

/* loaded from: classes34.dex */
public final class LayerFrameworkOptHelper {
    public static final LayerFrameworkOptHelper LIZ = new LayerFrameworkOptHelper();

    public static boolean LIZ() {
        return LiveInfraSettingKeys.LIVE_LAYER_FRAMEWORK_OPT.getValue().LIZ();
    }

    public static boolean LIZIZ() {
        if (LIZ() && LiveInfraSettingKeys.LIVE_LAYER_FRAMEWORK_OPT.getValue().LIZLLL()) {
            return true;
        }
        return false;
    }

    public final boolean enableElementOpt() {
        if (LIZ() && LiveInfraSettingKeys.LIVE_LAYER_FRAMEWORK_OPT.getValue().LIZIZ()) {
            return true;
        }
        return false;
    }

    public final boolean enableElementSettingOpt() {
        if (LIZ() && LiveInfraSettingKeys.LIVE_LAYER_FRAMEWORK_OPT.getValue().LIZJ()) {
            return true;
        }
        return false;
    }
}
