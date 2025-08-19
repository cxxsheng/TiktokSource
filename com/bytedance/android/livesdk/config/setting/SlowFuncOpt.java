package com.bytedance.android.livesdk.config.setting;

import X.C1IQY;
import X.C1IQZ;
import X.InterfaceC937890aPA;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.v2.update.SettingIncStrategy;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;

/* loaded from: classes49.dex */
public final class SlowFuncOpt {
    public static C1IQY LIZ;

    @JvmStatic
    public static final boolean isEnableLoadingUi() {
        return LIZ.LIZJ();
    }

    @JvmStatic
    public static final boolean isEnableSettingOpt() {
        if (LIZ.LIZ() != 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isEnableSettingPreload() {
        if (LIZ.LIZ() == 1) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean useToolbarCache() {
        Boolean boolLIZIZ = LIZ.LIZIZ();
        if (boolLIZIZ != null) {
            return boolLIZIZ.booleanValue();
        }
        return false;
    }

    static {
        new SlowFuncOpt();
        LIZ = C1IQZ.LIZ.getValue();
        SettingIncStrategy.LIZ(new InterfaceC937890aPA() { // from class: X.1IQX
            @Override // X.InterfaceC937890aPA
            public final void onSuccess() {
                C1IQY c1iqy = SlowFuncOpt.LIZ;
                SlowFuncOpt.LIZ = C1IQZ.LIZ.getValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update live_enter_room_slow_fun_opt: ");
                sb.append(SlowFuncOpt.LIZ);
                ALogger.i("SlowFuncOpt", StringBuilderCache.release(sb));
            }
        });
    }
}
