package com.bytedance.android.ec.live.api.commerce;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes3.dex */
public class LiveECCommerce {
    public static IHostCommerceService getCommerceInstanceWithReflect() {
        try {
            return (IHostCommerceService) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.livesdk.livecommerce.ECLiveCommerce").getDeclaredMethod("getCommerceService", new Class[0]), null, new Object[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.l.api.com2.liv737", "gcom7ins1wref1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }
}
