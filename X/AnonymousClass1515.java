package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogEventHelper;
import com.bytedance.ug.sdk.luckydog.base.adapter.ILuckyDogAdapterApi;
import com.bytedance.ug.sdk.luckydog.base.business.ILuckyBusinessApi;
import com.bytedance.ug.sdk.luckydog.base.window.ILuckyDogWindowConfig;

/* renamed from: X.1515, reason: invalid class name */
/* loaded from: classes37.dex */
public final class AnonymousClass1515 {
    public static ILuckyBusinessApi LIZ;
    public static ILuckyDogAdapterApi LIZIZ;
    public static ILuckyDogWindowConfig LIZJ;

    public static synchronized ILuckyDogAdapterApi LIZIZ() {
        ILuckyDogAdapterApi iLuckyDogAdapterApi = LIZIZ;
        if (iLuckyDogAdapterApi != null) {
            return iLuckyDogAdapterApi;
        }
        try {
            LIZIZ = (ILuckyDogAdapterApi) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ug.sdk.luckydog.adapter.keep.LuckyDogAdapterImpl").newInstance();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ba.man.DependManager", "getLuckyDogAdapterImpl", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("DependManager", th.getLocalizedMessage(), th);
        }
        if (LIZIZ != null) {
            LuckyDogEventHelper.sendLuckyDogPluginLoadedEvent("LuckyDogAdapterImpl");
        }
        return LIZIZ;
    }

    public static synchronized ILuckyBusinessApi LIZ() {
        ILuckyBusinessApi iLuckyBusinessApi = LIZ;
        if (iLuckyBusinessApi != null) {
            return iLuckyBusinessApi;
        }
        try {
            LIZ = (ILuckyBusinessApi) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ug.sdk.luckydog.business.keep.LuckyBusinessImpl").newInstance();
            LuckyDogLogger.i("DependManager", "getLuckyBusinessImpl() 反射调用成功");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ba.man.DependManager", "getLuckyBusinessImpl", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("DependManager", th.getLocalizedMessage(), th);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            try {
                String name = ILuckyBusinessApi.class.getClassLoader().getClass().getName();
                String name2 = ILuckyBusinessApi.class.getClassLoader().getClass().getName();
                LuckyDogLogger.i("DependManager", "implClassLoaderName: ".concat(name));
                LuckyDogLogger.i("DependManager", "apiClassLoaderName: ".concat(name2));
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.ba.man.DependManager", "getLuckyBusinessImpl", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.e("DependManager", th2.getLocalizedMessage(), th2);
            }
        }
        if (LIZ != null) {
            LuckyDogEventHelper.sendLuckyDogPluginLoadedEvent("LuckyBusinessImpl");
        }
        return LIZ;
    }

    public static synchronized ILuckyDogWindowConfig LIZJ() {
        ILuckyDogWindowConfig iLuckyDogWindowConfig = LIZJ;
        if (iLuckyDogWindowConfig != null) {
            return iLuckyDogWindowConfig;
        }
        try {
            LIZJ = (ILuckyDogWindowConfig) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ug.sdk.luckydog.window.keep.LuckyDogWindowConfig").newInstance();
            LuckyDogLogger.i("DependManager", "getLuckyDogWindowImpl() 反射调用成功");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ba.man.DependManager", "getLuckyDogWindowImpl", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("DependManager", th.getLocalizedMessage(), th);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            try {
                String name = ILuckyDogWindowConfig.class.getClassLoader().getClass().getName();
                String name2 = ILuckyDogWindowConfig.class.getClassLoader().getClass().getName();
                LuckyDogLogger.i("DependManager", "implClassLoaderName: ".concat(name));
                LuckyDogLogger.i("DependManager", "apiClassLoaderName: ".concat(name2));
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.ba.man.DependManager", "getLuckyDogWindowImpl", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.e("DependManager", th2.getLocalizedMessage(), th2);
            }
        }
        if (LIZJ != null) {
            LuckyDogEventHelper.sendLuckyDogPluginLoadedEvent("LuckyDogWindowConfig");
        }
        return LIZJ;
    }
}
