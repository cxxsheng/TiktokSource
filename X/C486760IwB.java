package X;

import android.content.Context;
import android.util.Printer;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpNpthService;
import com.bytedance.bdp.serviceapi.hostimpl.loader.BdpLoaderService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.AppBrandLogger;
import java.io.IOException;
import java.lang.Thread;
import java.lang.reflect.Field;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IwB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C486760IwB {
    public static void LIZ(final Context context) {
        AppBrandLogger.i("MiniAppInitializer", "initInMiniAppProcess");
        BdpPool.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: X.0InW
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                C473370Iaa.LIZ("threadpool-exception", th);
                AppBrandLogger.e("MiniAppInitializer", "uncaughtException", thread, th);
            }
        });
        C0J9U.LJFF(new Runnable() { // from class: X.0IwE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BdpAppMonitor.setDeviceId(HostAppInfoUtil.getInstance().getDeviceId());
            }
        }, C486810IwG.LIZ, true);
        CopyOnWriteArrayList<Printer> copyOnWriteArrayList = C486780IwD.LIZ;
        if (!C486780IwD.LIZIZ) {
            C486780IwD.LIZIZ = true;
            try {
                Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.Looper").getDeclaredField("mLogging");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.util.Printer");
                Printer printer = (Printer) obj;
                if (printer != null && !Intrinsics.areEqual(printer, C486780IwD.LIZLLL)) {
                    C486780IwD.LIZJ = printer;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.mon.mai38", "gcupri6", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.w("MainMessageLoggerManager", e);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().setMessageLogging(C486780IwD.LIZLLL);
        }
        C0J9U.LJFF(new Runnable() { // from class: X.0Ivp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IOException {
                C486560Ivr.LIZ.LIZIZ.bind();
                C12IK.LIZ(context);
                C483820IrR.LIZIZ().initMiniProcessMonitor(ProcessUtils.getCurProcessName(context));
            }
        }, ThreadPools.defaults(), true);
        ((BdpNpthService) BdpManager.getInst().getService(BdpNpthService.class)).addCrashCallback(new C473600Iax(context));
        if (!C0JRY.LIZIZ(HostAppInfoUtil.getHostApplication(), "rtc_config").getBoolean("so_preload", false)) {
            C0J9U.LJFF(new Runnable() { // from class: X.0JCE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        ((BdpLoaderService) BdpManager.getInst().getService(BdpLoaderService.class)).loadSoInHost("libbytertc.so", new BdpLoaderService.LoadCallback() { // from class: X.0JCF
                            @Override // com.bytedance.bdp.serviceapi.hostimpl.loader.BdpLoaderService.LoadCallback
                            public final void complete(boolean z, String str) {
                                AppBrandLogger.i("RtcHelper", "preload libbytertc.so, result:", Boolean.valueOf(z), "msg:", str);
                            }
                        });
                        C0JRY.LIZIZ(HostAppInfoUtil.getHostApplication(), "rtc_config").edit().putBoolean("so_preload", true).apply();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.mi.me.m.rt.RtcHelper$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        AppBrandLogger.eWithThrowable("RtcHelper", "", th);
                    }
                }
            }, ThreadPools.longIO(), true);
        }
    }
}
