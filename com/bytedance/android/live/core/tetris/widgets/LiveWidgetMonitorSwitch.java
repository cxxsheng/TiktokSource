package com.bytedance.android.live.core.tetris.widgets;

import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.livesdk.config.LiveWidgetMonitorConfig;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;
import kotlin.jvm.JvmStatic;

/* loaded from: classes34.dex */
public final class LiveWidgetMonitorSwitch {
    public static final LiveWidgetMonitorSwitch LIZ = new LiveWidgetMonitorSwitch();
    public static final LiveWidgetMonitorConfig LIZIZ;

    @JvmStatic
    public static final boolean LIZ() {
        LiveWidgetMonitorConfig config = getConfig();
        if (config != null) {
            return config.getEnable();
        }
        return false;
    }

    static {
        LiveWidgetMonitorConfig value;
        if (SlowFuncOpt.isEnableSettingOpt()) {
            value = LiveInfraSettingKeys.LIVE_WIDGET_MONITOR_CONFIG.getValue();
        } else {
            value = null;
        }
        LIZIZ = value;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        LiveWidgetMonitorConfig config;
        if (!LIZ() || (config = getConfig()) == null || !config.getEnableInteractionMonitor()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final LiveWidgetMonitorConfig getConfig() {
        if (SlowFuncOpt.isEnableSettingOpt()) {
            LiveWidgetMonitorConfig liveWidgetMonitorConfig = LIZIZ;
            if (liveWidgetMonitorConfig == null) {
                return LiveInfraSettingKeys.LIVE_WIDGET_MONITOR_CONFIG.getValue();
            }
            return liveWidgetMonitorConfig;
        }
        return LiveInfraSettingKeys.LIVE_WIDGET_MONITOR_CONFIG.getValue();
    }
}
