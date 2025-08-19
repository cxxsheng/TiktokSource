package com.bytedance.android.gamecp.common.utils;

import X.C936210aMS;
import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class LiveSdkInitHelper {
    public static JSONObject initConfig;

    public static boolean isEnableServiceOpt() {
        return false;
    }

    public static Context getContext() {
        Application application = C936210aMS.LIZ;
        if (application == null) {
            return getApplicationUsingReflection();
        }
        return application;
    }

    public static boolean isEnableLauncherOpt() {
        if (getInitConfig(getContext()) != null) {
            return getInitConfig(getContext()).optBoolean("enable_launcher_opt");
        }
        return false;
    }

    public static boolean isEnableSettingOpt() {
        if (getInitConfig(getContext()) != null) {
            return getInitConfig(getContext()).optBoolean("enable_setting_opt");
        }
        return false;
    }

    public static Application getApplicationUsingReflection() {
        try {
            return (Application) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]), null, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.ut.LiveSdkInitHelper", "getApplicationUsingReflection", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static boolean isEnableServiceOpt(Context context) {
        if (getInitConfig(context) != null) {
            return getInitConfig(context).optBoolean("enable_service_opt");
        }
        return false;
    }

    public static JSONObject getInitConfig(Context context) {
        if (initConfig == null) {
            try {
                initConfig = new JSONObject(KevaSpAopHook.getSharedPreferences(context, "ttlive_sdk_shared_pref_cache", 0).getString("live_sdk_init_duration_opt", ""));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.com.ut.LiveSdkInitHelper", "gincon", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return initConfig;
    }

    public static boolean isEnableLauncherOpt(Context context) {
        if (getInitConfig(context) != null) {
            return getInitConfig(context).optBoolean("enable_launcher_opt");
        }
        return false;
    }

    public static boolean isEnableSettingOpt(Context context) {
        if (getInitConfig(context) != null) {
            return getInitConfig(context).optBoolean("enable_setting_opt");
        }
        return false;
    }
}
