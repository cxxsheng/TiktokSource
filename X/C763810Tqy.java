package X;

import O.O;
import android.app.Application;
import android.os.Looper;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import dmt.av.video.loader.TELibraryLoaderManager;
import java.util.concurrent.Callable;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tqy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C763810Tqy {
    public static volatile boolean LIZ;
    public static final ReentrantLock LIZIZ = new ReentrantLock();
    public static Application LIZJ;

    public static void LIZIZ() {
        try {
            NLE.LIZ.LIZIZ(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameConsumerJni");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameJni");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.por1.in.nle4", "lonlelib4", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJII(C1145460fnx.LIZIZ, "NLE", O.C("[NLESDKLoader:loadNLELibs] e: ", e.getMessage()));
        }
    }

    public static void LIZJ() {
        C1G59.LJIILJJIL(C1145460fnx.LIZIZ, "NLE", "[NLESDKLoader:waitForNLESDKInit] start in Thread " + ThreadMethodProxy.currentThread());
        LIZJ = C2317371Fga.LIZ;
        if (ABManager.getInstance().getBooleanValue(true, "async_init_vesdk", 31744, true)) {
            if (!LIZ) {
                LIZ();
            }
        } else if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            if (LIZ) {
                return;
            }
            LIZ();
        } else {
            try {
                Task.call(new Callable() { // from class: X.0Tqz
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        if (!C763810Tqy.LIZ) {
                            C763810Tqy.LIZ();
                            return null;
                        }
                        return null;
                    }
                }, Task.UI_THREAD_EXECUTOR).waitForCompletion();
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.por1.in.nle4", "wafonlesdkin", "java/lang/InterruptedException", ProfileManager.VERSION);
            }
        }
    }

    public static void LIZ() {
        Application application = LIZJ;
        if (application == null) {
            return;
        }
        C1145460fnx c1145460fnx = C1145460fnx.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[NLESDKLoader:initNLESDK] start in Thread ");
        sb.append(ThreadMethodProxy.currentThread());
        sb.append(", in MainThread: ");
        sb.append(Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper()));
        C1G59.LJIILJJIL(c1145460fnx, "NLE", StringBuilderCache.release(sb));
        try {
            if (!LIZ) {
                try {
                    ReentrantLock reentrantLock = LIZIZ;
                    reentrantLock.lock();
                    if (!LIZ) {
                        TELibraryLoaderManager.LJFF.LIZ(application).LIZ();
                        LIZIZ();
                        LIZ = true;
                    }
                    reentrantLock.unlock();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.por1.in.nle4", "innlesdk", "java/lang/Exception", ProfileManager.VERSION);
                    C1145460fnx c1145460fnx2 = C1145460fnx.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[NLESDKLoader:initNLESDK] e: ");
                    sb2.append(e.getMessage());
                    C1G59.LJII(c1145460fnx2, "NLE", StringBuilderCache.release(sb2));
                    LIZIZ.unlock();
                }
            }
            C1G59.LJIILJJIL(C1145460fnx.LIZIZ, "NLE", "[NLESDKLoader:initNLESDK] end");
        } catch (Throwable th) {
            LIZIZ.unlock();
            throw th;
        }
    }
}
