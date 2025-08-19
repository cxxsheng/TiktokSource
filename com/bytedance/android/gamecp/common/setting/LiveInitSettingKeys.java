package com.bytedance.android.gamecp.common.setting;

import X.C1GKI;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.utils.LiveSdkInitHelper;
import com.bytedance.android.gamecp.host_api.util.gson.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes16.dex */
public class LiveInitSettingKeys {
    public static boolean isSettingOpt() {
        return LiveSdkInitHelper.isEnableSettingOpt();
    }

    public static C1GKI get_LIVE_LOGSDK_CONFIG() {
        if (isSettingOpt()) {
            return (C1GKI) getJsonConfig("live_logsdk_config", C1GKI.class, new C1GKI());
        }
        return new SettingKey<C1GKI>() { // from class: X.0aMR
            {
                new C1GKI();
                C1GKI.LIZIZ();
            }
        }.getValue();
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.set.liv87", "gjcon", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return t2;
    }
}
