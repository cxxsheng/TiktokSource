package com.bytedance.android.livesdk.config;

import X.C1GKH;
import X.C1GYW;
import X.C907680ZcR;
import X.C907690ZcS;
import X.C911510Zic;
import X.C914750Znq;
import X.C914760Znr;
import X.C914800Znv;
import X.C914930Zo8;
import X.C917970Zt2;
import X.C935360aL5;
import X.C935500aLJ;
import X.C935670aLa;
import X.C935940aM1;
import X.C935970aM4;
import X.C935990aM6;
import X.C936000aM7;
import X.C936090aMG;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.commonui.LIVE_PLAYER_LAYOUT_FIX_STATUSBAR;
import com.bytedance.android.live.core.privacy.av.api.PrivacyConfig;
import com.bytedance.android.live.feature.config.LiveFeatureConfig;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livehostapi.LiveSdkInitHelper;
import com.bytedance.android.livesdk.config.ai.LiveAIConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes16.dex */
public class LiveInitSettingKeys {
    public static Boolean useLivePlayerLayoutV1;

    public static boolean isSettingOpt() {
        return false;
    }

    public static Boolean get_LIVE_DEGRADE_STRATEGY_SDK_ENABLE() {
        if (!LiveFlavorUtils.isDouyin) {
            return Boolean.FALSE;
        }
        return new SSettingKey<Boolean>() { // from class: X.0aMH
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static long launchTaskDelayTime() {
        return C914750Znq.LIZ.getValue().LIZ();
    }

    public static List<C936090aMG> noDelayTaskTimeInfos() {
        return C914750Znq.LIZ.getValue().LIZIZ();
    }

    public static Boolean enableInitFeedOpt() {
        return Boolean.valueOf(C914750Znq.LIZ.getValue().LIZJ());
    }

    public static Boolean enableInitLauncherOpt() {
        return Boolean.valueOf(C914750Znq.LIZ.getValue().LIZLLL());
    }

    public static Boolean enableInitServiceOpt() {
        return Boolean.valueOf(C914750Znq.LIZ.getValue().LJ());
    }

    public static Boolean enableInitSettingOpt() {
        return Boolean.valueOf(C914750Znq.LIZ.getValue().LJFF());
    }

    public static List<String> get_CJ_SCHEMA_RISK_INFO_HOSTS() {
        if (isSettingOpt()) {
            return (List) getJsonConfig("cj_schema_risk_info_hosts", ArrayList.class, new ArrayList());
        }
        return (List) C914760Znr.LIZ.getValue();
    }

    public static boolean get_ENABLE_ASSET_DOWNLOAD_INFO_LOG() {
        if (isSettingOpt()) {
            return getBooleanValue("enable_record_download_info", false);
        }
        return new SSettingKey<Boolean>() { // from class: X.0aMF
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue();
    }

    public static LiveAIConfig get_LIVE_AI_CONFIG() {
        if (isSettingOpt()) {
            return (LiveAIConfig) getJsonConfig("live_ai_config", LiveAIConfig.class, new LiveAIConfig());
        }
        return C911510Zic.LIZ.getValue();
    }

    public static PrivacyConfig get_LIVE_AUDIO_AND_VIDEO_PRIVACY_CONFIG() {
        if (isSettingOpt()) {
            return (PrivacyConfig) getJsonConfig("live_audio_and_video_privacy_config", PrivacyConfig.class, new PrivacyConfig());
        }
        return C936000aM7.LIZ.getValue();
    }

    public static String get_LIVE_CERT_CAMERA_EXPLAIN() {
        if (isSettingOpt()) {
            return LiveConfigSimplifySettingKeys.LIVE_CERT_CAMERA_EXPLAIN.getValue();
        }
        return LiveConfigSimplifySettingKeys.LIVE_CERT_CAMERA_EXPLAIN.getValue();
    }

    public static boolean get_LIVE_CERT_ENABLE_SHOW_MASK() {
        if (isSettingOpt()) {
            return LiveConfigSimplifySettingKeys.LIVE_CERT_ENABLE_SHOW_MASK.getValue().booleanValue();
        }
        return LiveConfigSimplifySettingKeys.LIVE_CERT_ENABLE_SHOW_MASK.getValue().booleanValue();
    }

    public static String get_LIVE_CERT_MICROPHONE_EXPLAIN() {
        if (isSettingOpt()) {
            return LiveConfigSimplifySettingKeys.LIVE_CERT_MICROPHONE_EXPLAIN.getValue();
        }
        return LiveConfigSimplifySettingKeys.LIVE_CERT_MICROPHONE_EXPLAIN.getValue();
    }

    public static String get_LIVE_CERT_STORAGW_EXPLAIN() {
        if (isSettingOpt()) {
            return LiveConfigSimplifySettingKeys.LIVE_CERT_STORAGW_EXPLAIN.getValue();
        }
        return LiveConfigSimplifySettingKeys.LIVE_CERT_STORAGW_EXPLAIN.getValue();
    }

    public static C914800Znv get_LIVE_DRAWER_ENTRANCE_REDESIGN() {
        if (isSettingOpt()) {
            return LiveSimplifySettingKeys.LIVE_DRAWER_ENTRANCE_REDESIGN.getValue();
        }
        return LiveSimplifySettingKeys.LIVE_DRAWER_ENTRANCE_REDESIGN.getValue();
    }

    public static boolean get_LIVE_ENABLE_BMF_PLUGIN() {
        if (isSettingOpt()) {
            return getBooleanValue("live_enable_download_bmf_so_plugin", false);
        }
        return new SSettingKey<Boolean>() { // from class: X.0aMD
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue();
    }

    public static boolean get_LIVE_ENABLE_PULL_STREAM_SO_PLUGIN() {
        if (isSettingOpt()) {
            return getBooleanValue("live_enable_pull_stream_so_plugin", false);
        }
        return new SSettingKey<Boolean>() { // from class: X.0aMB
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue();
    }

    public static float get_LIVE_EQUAL_TALK_ROOM_TOP_MARGIN_RATIO() {
        if (isSettingOpt()) {
            return getFloatValue("live_equal_talk_room_top_margin_ratio", 0.2019f);
        }
        return LIVE_EQUAL_TALK_ROOM_TOP_MARGIN_RATIO.INSTANCE.getValue().floatValue();
    }

    public static LiveFeatureConfig get_LIVE_FEATURE_CONFIG() {
        if (isSettingOpt()) {
            return (LiveFeatureConfig) getJsonConfig("live_feature_config", LiveFeatureConfig.class, new LiveFeatureConfig());
        }
        return C917970Zt2.LIZ.getValue();
    }

    public static int get_LIVE_GIFT_PANEL_STYLE() {
        if (isSettingOpt()) {
            return getIntValue("live_gift_panel_style", 2);
        }
        return new SSettingKey<Integer>() { // from class: X.0Znp
            {
                String[] strArr = {"0:- 线上对照", "1:- 仅tab上移", "2:- 仅tab上移+上下划", "3:- tab上移+上下划 + 下划时隐藏tab栏", "4:- 仅上下划", "5:- 上下划+ 下划时隐藏原下方tab栏"};
            }
        }.getValue().intValue();
    }

    public static int get_LIVE_HEADSET_SWITCH() {
        if (isSettingOpt()) {
            return getIntValue("live_headset_service_use_switch", 0);
        }
        return LIVE_HEADSET_SERVICE_USE_SWITCH.INSTANCE.getValue().intValue();
    }

    public static C935940aM1 get_LIVE_HOT_ROOM_PERFORMANCE_SETTING() {
        if (isSettingOpt()) {
            return (C935940aM1) getJsonConfig("live_hot_room_performance_setting", C935940aM1.class, new C935940aM1());
        }
        return new SSettingKey<C935940aM1>() { // from class: X.0aM8
            {
                new C935940aM1();
                new C935940aM1();
            }
        }.getValue();
    }

    public static Boolean get_LIVE_HYBRID_USE_MONITOR_SAMPLE_RATE() {
        if (LiveFlavorUtils.isDylite && isSettingOpt()) {
            return Boolean.TRUE;
        }
        return AnnieConfigSettingKeys.LIVE_HYBRID_USE_MONITOR_SAMPLE_RATE.LIZ();
    }

    public static boolean get_LIVE_IO_PRE_START() {
        if (isSettingOpt()) {
            return getBooleanValue("live_io_pre_start", false);
        }
        return C935990aM6.LIZ.getValue().booleanValue();
    }

    public static boolean get_LIVE_LITE_ENABLE_PLUGIN_ENV_LOAD() {
        if (isSettingOpt()) {
            return getBooleanValue("live_lite_enable_plugin_env_load", false);
        }
        return new SSettingKey<Boolean>() { // from class: X.0aME
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue();
    }

    public static C1GKH get_LIVE_LOGSDK_CONFIG() {
        if (isSettingOpt()) {
            return (C1GKH) getJsonConfig("live_logsdk_config", C1GKH.class, new C1GKH());
        }
        return C914930Zo8.LIZ.getValue();
    }

    public static List<String> get_LIVE_LOG_SDK_SPM_BLACK_LIST() {
        if (isSettingOpt()) {
            return (List) getJsonConfig("live_log_sdk_spm_black_list", ArrayList.class, new ArrayList());
        }
        return (List) new SSettingKey<List<? extends String>>() { // from class: X.0Ayj
            {
                new ArrayList();
                new ArrayList();
            }
        }.getValue();
    }

    public static boolean get_LIVE_PAD_BACKUP_DISABLE_OPT() {
        if (isSettingOpt()) {
            return getBooleanValue("ttlive_pad_opt_disable_control", false);
        }
        return new SSettingKey<Boolean>() { // from class: X.0aMC
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue();
    }

    public static C935670aLa get_LIVE_PERFORMANCE_RESOURCE_CONFIG() {
        if (isSettingOpt()) {
            return (C935670aLa) getJsonConfig("live_performance_resource_config", C935670aLa.class, new C935670aLa());
        }
        return new SSettingKey<C935670aLa>() { // from class: X.0aM9
            {
                new C935670aLa();
                new C935670aLa();
            }
        }.getValue();
    }

    public static C935360aL5 get_LIVE_PERFORMANCE_SETTING() {
        if (isSettingOpt()) {
            return (C935360aL5) getJsonConfig("live_performance_setting", C935360aL5.class, new C935360aL5());
        }
        return C935500aLJ.LIZ.getValue();
    }

    public static boolean get_LIVE_PLAYER_LAYOUT_FIX_STATUSBAR() {
        if (isSettingOpt()) {
            return getBooleanValue("live_player_layout_fix_statusbar", false);
        }
        return LIVE_PLAYER_LAYOUT_FIX_STATUSBAR.INSTANCE.getValue().booleanValue();
    }

    public static boolean get_LIVE_PLAYER_STRATEGY_SWITCH() {
        if (isSettingOpt()) {
            return getBooleanValue("LIVE_PLAYER_STRATEGY_SERVICE_SWITCH", false);
        }
        return new SSettingKey<Boolean>() { // from class: X.0OoR
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue();
    }

    public static boolean get_LIVE_SETTINGS_MONITOR() {
        if (isSettingOpt()) {
            return getBooleanValue("live_enable_setting_monitor", false);
        }
        return new SSettingKey<Boolean>() { // from class: X.0Zur
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue();
    }

    public static int get_LIVE_STREAM_STRATEGY_OPTIMIZER() {
        if (isSettingOpt()) {
            return getIntValue("live_stream_strategy_sdk_enable", 1);
        }
        return new SSettingKey<Integer>() { // from class: X.0aM3
            {
                String[] strArr = {"0:不开启", "1:开启"};
            }
        }.getValue().intValue();
    }

    public static boolean get_LIVE_WEBVIEW_USE_MONITOR() {
        if (isSettingOpt()) {
            return getBooleanValue("live_webview_use_monitor", true);
        }
        return new SSettingKey<Boolean>() { // from class: X.0aMA
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue();
    }

    public static C1GYW get_LIVW_WEBVIEW_MONITOR_CONFIG() {
        if (isSettingOpt()) {
            return (C1GYW) getJsonConfig("webcast_monitor_config", C1GYW.class, new C1GYW());
        }
        return C935970aM4.LIZ.getValue();
    }

    public static boolean get_ROOM_INJECT_FRAMEWORK_DEBUG() {
        if (isSettingOpt()) {
            return LiveConfigSimplifySettingKeys.ROOM_INJECT_FRAMEWORK_DEBUG.getValue().booleanValue();
        }
        return LiveConfigSimplifySettingKeys.ROOM_INJECT_FRAMEWORK_DEBUG.getValue().booleanValue();
    }

    public static String get_WEBVIEW_MONITOR_SLARDAR_SWITCH_SET() {
        if (isSettingOpt()) {
            return getStringValue("tt_live_webview_monitor_config_slardar_android", "");
        }
        return new SSettingKey<String>() { // from class: X.0Znw
        }.getValue();
    }

    public static boolean get_LIVE_PLAYER_LAYOUT_V1_ENABLE() {
        Boolean bool = useLivePlayerLayoutV1;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (isSettingOpt()) {
            useLivePlayerLayoutV1 = Boolean.valueOf(getBooleanValue("live_player_layout_opt_v1", false));
        } else {
            useLivePlayerLayoutV1 = LIVE_PLAYER_LAYOUT_OPT_V1.INSTANCE.getValue();
        }
        return useLivePlayerLayoutV1.booleanValue();
    }

    public static boolean get_LIVE_ROI_SR_ENABLE() {
        if (isSettingOpt()) {
            return ((C907680ZcR) getJsonConfig("live_player_roi_sr_config", C907680ZcR.class, new C907680ZcR())).LIZ;
        }
        return C907690ZcS.LIZ.getValue().LIZ;
    }

    public static boolean getBooleanValue(String str, boolean z) {
        try {
            Context context = LiveSdkInitHelper.getContext();
            if (context != null) {
                return KevaSpAopHook.getSharedPreferences(context, "ttlive_sdk_shared_pref_cache", 0).getBoolean(str, z);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.con1.liv87", "gboova", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return z;
    }

    public static float getFloatValue(String str, float f) {
        try {
            Context context = LiveSdkInitHelper.getContext();
            if (context != null) {
                return KevaSpAopHook.getSharedPreferences(context, "ttlive_sdk_shared_pref_cache", 0).getFloat(str, f);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.con1.liv87", "gflva", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return f;
    }

    public static int getIntValue(String str, int i) {
        try {
            Context context = LiveSdkInitHelper.getContext();
            if (context != null) {
                return KevaSpAopHook.getSharedPreferences(context, "ttlive_sdk_shared_pref_cache", 0).getInt(str, i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.con1.liv87", "gint3va", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return i;
    }

    public static String getStringValue(String str, String str2) {
        try {
            Context context = LiveSdkInitHelper.getContext();
            if (context != null) {
                return KevaSpAopHook.getSharedPreferences(context, "ttlive_sdk_shared_pref_cache", 0).getString(str, str2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.con1.liv87", "gstrva", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return str2;
    }

    public static <T> T getJsonConfig(String str, Class<T> cls, T t2) {
        try {
            Context context = LiveSdkInitHelper.getContext();
            if (context != null) {
                T t3 = (T) GsonHelper.get().fromJson(KevaSpAopHook.getSharedPreferences(context, "ttlive_sdk_shared_pref_cache", 0).getString(str, ""), (Class) cls);
                if (t3 != null) {
                    return t3;
                }
                return t2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.con1.liv87", "gjcon", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return t2;
    }
}
