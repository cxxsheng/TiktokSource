package com.bef.effectsdk;

import android.content.Context;
import com.GlobalProxyLancet;

/* loaded from: classes14.dex */
public class EffectApplicationInfo {
    public static Context appContext;

    public static native int nativeSetHomeDir(String str);

    public static Context getAppContext() {
        return appContext;
    }

    public static void onSetAppContext() {
        Context context = appContext;
        if (context != null) {
            nativeSetHomeDir(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath());
        }
    }

    public static void setAppContext(Context context) {
        appContext = context;
        onSetAppContext();
    }
}
