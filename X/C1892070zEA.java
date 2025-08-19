package X;

import com.GlobalProxyLancet;
import com.aweme.storage.FileCacheManagerServiceImpl;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.ugc.aweme.IFileCacheManagerService;
import com.ss.android.ugc.aweme.image.experiment.ABFrescoDiskCacheConfig;
import com.ss.android.ugc.aweme.image.experiment.FrescoDiskCacheConfig;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;

/* renamed from: X.0zEA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1892070zEA implements AppStatusManager.AppStatusChangeListener {
    public static final C1892070zEA a = new C1892070zEA();
    public static final TransmitHandler b;
    public static long c;

    @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
    public final void onAppForeground() {
        QmiHandler.removeCallbacksAndMessages2(b, null);
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FrescoDiskCacheManager_<clinit>_mHandler");
        b = transmitHandler;
    }

    public static boolean LIZ() {
        FrescoDiskCacheConfig frescoDiskCacheConfig;
        Boolean enable;
        if (C01BY.LIZ != 40) {
            return false;
        }
        IFileCacheManagerService iFileCacheManagerServiceLJIIJ = FileCacheManagerServiceImpl.LJIIJ();
        if ((iFileCacheManagerServiceLJIIJ != null && iFileCacheManagerServiceLJIIJ.ultraLowAvailStorage()) || (frescoDiskCacheConfig = (FrescoDiskCacheConfig) ABFrescoDiskCacheConfig.LIZIZ.getValue()) == null || (enable = frescoDiskCacheConfig.getEnable()) == null) {
            return false;
        }
        return enable.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZIZ() {
        /*
            com.ss.android.ugc.aweme.IFileCacheManagerService r0 = com.aweme.storage.FileCacheManagerServiceImpl.LJIIJ()
            if (r0 == 0) goto L12
            boolean r1 = r0.ultraLowAvailStorage()
            r0 = 1
            if (r1 != r0) goto L12
        Ld:
            r1 = 40
            if (r0 == 0) goto L14
            return r1
        L12:
            r0 = 0
            goto Ld
        L14:
            boolean r0 = LIZ()
            if (r0 != 0) goto L1d
            int r0 = X.C01BY.LIZ
            return r0
        L1d:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.image.experiment.ABFrescoDiskCacheConfig.LIZIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.image.experiment.FrescoDiskCacheConfig r0 = (com.ss.android.ugc.aweme.image.experiment.FrescoDiskCacheConfig) r0
            java.lang.Integer r0 = r0.getMaxSize()
            if (r0 == 0) goto L2f
            int r1 = r0.intValue()
        L2f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1892070zEA.LIZIZ():int");
    }

    @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
    public final void onAppBackground() {
        long jLongValue;
        int iIntValue;
        Integer delay;
        if (LIZ() && LIZ()) {
            Lazy lazy = ABFrescoDiskCacheConfig.LIZIZ;
            Long clearInterval = ((FrescoDiskCacheConfig) lazy.getValue()).getClearInterval();
            long j = 0;
            if (clearInterval != null && clearInterval.longValue() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - c;
                Long clearInterval2 = ((FrescoDiskCacheConfig) lazy.getValue()).getClearInterval();
                if (clearInterval2 != null) {
                    jLongValue = clearInterval2.longValue();
                } else {
                    jLongValue = 0;
                }
                if (jCurrentTimeMillis > jLongValue * 60 * 1000) {
                    TransmitHandler transmitHandler = b;
                    QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
                    Runnable runnable = new Runnable() { // from class: X.0zDg
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1892070zEA c1892070zEA = C1892070zEA.a;
                            if (C1892070zEA.LIZIZ() <= 40) {
                                return;
                            }
                            Fresco.getImagePipeline().clearMainDiskCacheByPercentage(Double.valueOf((C1892070zEA.LIZIZ() - 40) / C1892070zEA.LIZIZ()));
                            C1892070zEA.c = System.currentTimeMillis();
                        }
                    };
                    FrescoDiskCacheConfig frescoDiskCacheConfig = (FrescoDiskCacheConfig) lazy.getValue();
                    if (frescoDiskCacheConfig != null && (delay = frescoDiskCacheConfig.getDelay()) != null) {
                        iIntValue = delay.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    long j2 = iIntValue * 1000;
                    if (j2 > 0) {
                        j = j2;
                    }
                    transmitHandler.postDelayed(runnable, j);
                }
            }
        }
    }
}
