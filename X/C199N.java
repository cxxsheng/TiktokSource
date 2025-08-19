package X;

import O.O;
import Y.ACallableS424S0100000_37;
import bolts.Task;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.199N, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C199N {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(final C199L c199l) {
        C21416018kl.LIZLLL("preload_start", c199l.LJIIL, -1, null);
        if (Intrinsics.areEqual(c199l.LIZIZ, "zip")) {
            Worker.postWorker(new Runnable() { // from class: X.0zQT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        CrashlyticsWrapper.log(O.C("CommerceLikeLayout:setCommerceDigg url = ", c199l.LIZ));
                        final LottieResult<LottieComposition> lottieResultFromUrlSync = LottieCompositionFactory.fromUrlSync(AppContextManager.INSTANCE.getApplicationContext(), c199l.LIZ);
                        if (lottieResultFromUrlSync.getException() == null && lottieResultFromUrlSync.getValue() != null) {
                            final C199L c199l2 = c199l;
                            Worker.postMain(new Runnable() { // from class: X.0zQU
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    c199l2.LJIIJ.set(true);
                                    c199l2.LJIIJJI = new C1355770lHA(lottieResultFromUrlSync.getValue());
                                    C199N.LIZ(c199l2, true);
                                }
                            });
                        } else {
                            final C199L c199l3 = c199l;
                            Worker.postMain(new Runnable() { // from class: X.0zQS
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    c199l3.LJIIJ.set(false);
                                    C199N.LIZ(c199l3, false);
                                }
                            });
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.eg.im.ut.CommerceEggPreloader$preloadLottieResource$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.logException(e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        C199N.LIZ(c199l, false);
                    }
                }
            });
        } else {
            Task.callInBackground(new ACallableS424S0100000_37(c199l, 7));
        }
    }

    public static void LIZ(C199L c199l, boolean z) {
        if (c199l != null) {
            C21416018kl.LIZLLL("preload_result", c199l.LJIIL, !z ? 1 : 0, null);
            C21416118km c21416118km = c199l.LJIIL;
            if (c21416118km != null) {
                Task.call(new CallableC21416218kn(z, c199l, c21416118km, "aweme_ad_egg_preload_error_rate"), MobClickHelper.getExecutorService());
            }
        }
    }
}
