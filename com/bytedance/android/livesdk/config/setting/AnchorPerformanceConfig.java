package com.bytedance.android.livesdk.config.setting;

import X.C1146604Tt;
import com.bytedance.android.livesdk.config.SSettingKey;
import kotlin.jvm.JvmStatic;

/* loaded from: classes13.dex */
public final class AnchorPerformanceConfig {
    static {
        new AnchorPerformanceConfig();
    }

    @JvmStatic
    public static final String stopScene() {
        return new SSettingKey<String>() { // from class: X.0Ul8
        }.getValue();
    }

    @JvmStatic
    public static final boolean open() {
        if (C1146604Tt.LIZ.getValue().intValue() > 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean openStall() {
        Integer value = C1146604Tt.LIZ.getValue();
        if (value != null && value.intValue() == 2) {
            return true;
        }
        return false;
    }
}
