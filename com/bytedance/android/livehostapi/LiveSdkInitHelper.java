package com.bytedance.android.livehostapi;

import X.C442650HHg;
import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.config.LIVE_PROTO_DECODERS_INJECT_WITH_SERVICE_INIT;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* loaded from: classes8.dex */
public class LiveSdkInitHelper {
    public static final Method enableInitFeedOpt;
    public static final Method enableInitLauncherOpt;
    public static final Method enableInitServiceOpt;
    public static final Method enableInitSettingOpt;
    public static volatile Boolean feedOpt;
    public static volatile Boolean injectWithServiceInit;
    public static volatile Boolean launcherOpt;
    public static volatile Boolean optGetSwitch;
    public static volatile Boolean readSettingOpt;
    public static volatile Boolean serviceOpt;
    public static volatile Boolean settingOpt;

    public static Context getContext() {
        if (C442650HHg.LIZ() == null) {
            return getApplicationUsingReflection();
        }
        return C442650HHg.LIZ();
    }

    public static Class<?> getLiveInitSettingKeys() {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.livesdk.config.LiveInitSettingKeys");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.liv33.LiveSdkInitHelper", "getLiveInitSettingKeys", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static boolean isEnableFeedOpt() {
        if (isOptGetSwitch()) {
            Boolean boolValueOf = feedOpt;
            if (boolValueOf == null) {
                boolValueOf = Boolean.valueOf(isEnableFeedOptInner());
                feedOpt = boolValueOf;
            }
            return boolValueOf.booleanValue();
        }
        return isEnableFeedOptInner();
    }

    public static boolean isEnableFeedOptInner() {
        Method method = enableInitFeedOpt;
        if (method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[0])).booleanValue();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.liv33.LiveSdkInitHelper", "isEnableFeedOptInner", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static boolean isEnableLauncherOpt() {
        if (isOptGetSwitch()) {
            Boolean boolValueOf = launcherOpt;
            if (boolValueOf == null) {
                boolValueOf = Boolean.valueOf(isEnableLauncherOptInner());
                launcherOpt = boolValueOf;
            }
            return boolValueOf.booleanValue();
        }
        return isEnableLauncherOptInner();
    }

    public static boolean isEnableLauncherOptInner() {
        Method method = enableInitLauncherOpt;
        if (method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[0])).booleanValue();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.liv33.LiveSdkInitHelper", "isEnableLauncherOptInner", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static boolean isEnableServiceOpt() {
        if (isOptGetSwitch()) {
            Boolean boolValueOf = serviceOpt;
            if (boolValueOf == null) {
                boolValueOf = Boolean.valueOf(isEnableServiceOptInner());
                serviceOpt = boolValueOf;
            }
            return boolValueOf.booleanValue();
        }
        return isEnableServiceOptInner();
    }

    public static boolean isEnableServiceOptInner() {
        Method method = enableInitServiceOpt;
        if (method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[0])).booleanValue();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.liv33.LiveSdkInitHelper", "isEnableServiceOptInner", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static boolean isEnableSettingOpt() {
        if (isOptGetSwitch()) {
            Boolean boolValueOf = settingOpt;
            if (boolValueOf == null) {
                boolValueOf = Boolean.valueOf(isEnableSettingOptInner());
                settingOpt = boolValueOf;
            }
            return boolValueOf.booleanValue();
        }
        return isEnableSettingOptInner();
    }

    public static boolean isEnableSettingOptInner() {
        Method method = enableInitSettingOpt;
        if (method != null) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[0])).booleanValue();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.liv33.LiveSdkInitHelper", "isEnableSettingOptInner", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static boolean isOptGetSwitch() {
        Boolean value = optGetSwitch;
        if (value == null) {
            value = new SSettingKey<Boolean>() { // from class: X.0OkR
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue();
            optGetSwitch = value;
        }
        return value.booleanValue();
    }

    static {
        Class<?> liveInitSettingKeys = getLiveInitSettingKeys();
        enableInitSettingOpt = getMethod(liveInitSettingKeys, "enableInitSettingOpt");
        enableInitLauncherOpt = getMethod(liveInitSettingKeys, "enableInitLauncherOpt");
        enableInitServiceOpt = getMethod(liveInitSettingKeys, "enableInitServiceOpt");
        enableInitFeedOpt = getMethod(liveInitSettingKeys, "enableInitFeedOpt");
    }

    public static Application getApplicationUsingReflection() {
        try {
            return (Application) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]), null, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv33.LiveSdkInitHelper", "getApplicationUsingReflection", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static boolean isInjectWithServiceInit() {
        Boolean value = readSettingOpt;
        if (value == null) {
            value = new SSettingKey<Boolean>() { // from class: X.0Ooj
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue();
            readSettingOpt = value;
            injectWithServiceInit = LIVE_PROTO_DECODERS_INJECT_WITH_SERVICE_INIT.INSTANCE.getValue();
        }
        if (value.booleanValue() && injectWithServiceInit.booleanValue()) {
            return true;
        }
        return false;
    }

    public static Method getMethod(Class<?> cls, String str) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, new Class[0]);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.liv33.LiveSdkInitHelper", "gmet", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
