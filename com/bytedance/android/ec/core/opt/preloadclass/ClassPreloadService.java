package com.bytedance.android.ec.core.opt.preloadclass;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.preloadclass.ClassPreloadService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.ec.sdk.plugin.IClassPreloadService;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.android.shopping.api.host.IECABHostService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes7.dex */
public final class ClassPreloadService implements IClassPreloadService {
    public final String LIZ = "ClassPreloadService";
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ClassPreloadService$handler$2) new Function0<Handler>() { // from class: com.bytedance.android.ec.core.opt.preloadclass.ClassPreloadService$handler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ClassPreloadService$handler$2_invoke");
            return transmitHandler;
        }
    });
    public int LIZJ;

    public static boolean LIZ() {
        if (PluginHelper.isPluginEnv() && PluginHelper.isPluginLoaded() && PluginHelper.isDependPluginLoaded()) {
            return true;
        }
        return false;
    }

    public static int LIZIZ() {
        IECABHostService iECHostABService;
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
        if (iEShoppingHostService != null && (iECHostABService = iEShoppingHostService.getIECHostABService()) != null) {
            return iECHostABService.getPreloadClassOptAB();
        }
        return 0;
    }

    @Override // com.bytedance.android.ec.sdk.plugin.IClassPreloadService
    public final void tryPreloadClassOnScene() {
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag(this.LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadClassOnScene: 实验value ");
        sb.append(LIZIZ());
        eCLoggerTag.i(StringBuilderCache.release(sb));
        if (!LIZ()) {
            eCLogService.tag(this.LIZ).i("preloadOnClodLaunch: plugin not ready");
        } else if (LIZIZ() == 3) {
            ((Handler) this.LIZIZ.getValue()).postDelayed(new Runnable() { // from class: X.0OLR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZLLL(2);
                }
            }, PageSessionHandleDelay.DEFAULT);
        }
    }

    @Override // com.bytedance.android.ec.sdk.plugin.IClassPreloadService
    public final synchronized void tryPreloadOnClodLaunch() {
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag(this.LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadOnClodLaunch: 实验value ");
        sb.append(LIZIZ());
        eCLoggerTag.i(StringBuilderCache.release(sb));
        if (!LIZ()) {
            eCLogService.tag(this.LIZ).i("preloadOnClodLaunch: plugin not ready");
            return;
        }
        if (LIZIZ() != 0) {
            ((Handler) this.LIZIZ.getValue()).postDelayed(new Runnable() { // from class: X.0OLP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZLLL(1);
                    this.a.getClass();
                    if (ClassPreloadService.LIZIZ() == 1) {
                        this.a.LIZLLL(2);
                    }
                }
            }, 5000L);
        }
        if (LIZIZ() == 2) {
            ((Handler) this.LIZIZ.getValue()).postDelayed(new Runnable() { // from class: X.0OLS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZLLL(2);
                }
            }, 15000L);
        }
    }

    public final synchronized void LIZJ(final int i) {
        this.LIZJ |= i;
        ThreadPlus.submitRunnable(new Runnable() { // from class: X.02O8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ECLogService eCLogService = ECLogService.INSTANCE;
                ECLogService.ECLogger eCLoggerTag = eCLogService.tag(this.a.LIZ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("realPreload: 阶段");
                sb.append(i);
                sb.append(" 开始 ");
                sb.append(this.a.getClass().getClassLoader());
                eCLoggerTag.i(StringBuilderCache.release(sb));
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    int i2 = i;
                    ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag(this.a.LIZ);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("realPreload: 阶段");
                    sb2.append(i);
                    sb2.append(" class数量");
                    sb2.append(0);
                    sb2.append(" 耗时");
                    sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    eCLoggerTag2.i(StringBuilderCache.release(sb2));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.co.op.preloadclass.ClassPreloadService$realPreload$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    ECLogService.ECLogger eCLoggerTag3 = ECLogService.INSTANCE.tag(this.a.LIZ);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("realPreload: ");
                    sb3.append(i);
                    sb3.append(' ');
                    sb3.append(e.getMessage());
                    ILogger.DefaultImpls.e$default(eCLoggerTag3, StringBuilderCache.release(sb3), null, 2, null);
                }
            }
        });
    }

    public final synchronized void LIZLLL(int i) {
        if (!LIZ()) {
            ECLogService.INSTANCE.tag(this.LIZ).i("preloadOnClodLaunch: plugin not ready");
            return;
        }
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag(this.LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPreload: 实验value ");
        sb.append(LIZIZ());
        eCLoggerTag.i(StringBuilderCache.release(sb));
        if (i == 1) {
            if ((this.LIZJ & 1) <= 0) {
                LIZJ(1);
            }
        } else if (i == 2) {
            int i2 = this.LIZJ;
            if ((i2 & 2) <= 0) {
                if ((i2 & 1) > 0) {
                    LIZJ(2);
                } else {
                    QmiHandler.removeCallbacksAndMessages2((Handler) this.LIZIZ.getValue(), null);
                    LIZJ(1);
                    ((Handler) this.LIZIZ.getValue()).postDelayed(new Runnable() { // from class: X.0OLQ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LIZJ(2);
                        }
                    }, 2000L);
                }
            }
        }
    }
}
