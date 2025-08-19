package X;

import Y.ARunnableS155S0000000_27;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j96, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1273890j96 {
    public static final C1273890j96 LIZ = new C1273890j96();
    public static C1273910j98 LIZIZ;

    public final synchronized C1273910j98 LIZ() {
        C1273910j98 c1273910j98 = LIZIZ;
        if (c1273910j98 == null) {
            LIZIZ = new C1273910j98();
            ARunnableS155S0000000_27 aRunnableS155S0000000_27 = new ARunnableS155S0000000_27(89);
            InterfaceC1273900j97 interfaceC1273900j97 = C1272820j7N.LIZ;
            if (interfaceC1273900j97 != null && interfaceC1273900j97.LIZ()) {
                try {
                    InterfaceC1273900j97 interfaceC1273900j972 = C1272820j7N.LIZ;
                    if (interfaceC1273900j972 != null) {
                        interfaceC1273900j972.LIZLLL(LIZIZ);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lib.sca11", "pre2loo1obs1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
                aRunnableS155S0000000_27.run();
            } else {
                C0ITO.LIZ.LIZ().post(aRunnableS155S0000000_27);
            }
            return LIZIZ;
        }
        return c1273910j98;
    }
}
