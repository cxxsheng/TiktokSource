package X;

import android.app.Application;
import android.content.Intent;
import android.os.Handler;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.02cc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C669502cc {
    public static boolean LIZ;
    public static Handler LIZIZ;
    public static long LIZJ;
    public static volatile int LIZLLL;
    public static final List<InterfaceC670202cj> LJ = new CopyOnWriteArrayList();
    public static final RunnableC669602cd LJFF = new Runnable() { // from class: X.02cd
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            Handler handler = C669502cc.LIZIZ;
            if (handler != null && C669502cc.LIZLLL < 1) {
                QmiHandler.removeCallbacks2(handler, this);
                Iterator it = ((CopyOnWriteArrayList) C669502cc.LJ).iterator();
                boolean z = false;
                while (it.hasNext()) {
                    InterfaceC670202cj interfaceC670202cj = (InterfaceC670202cj) it.next();
                    if (interfaceC670202cj.LIZLLL()) {
                        interfaceC670202cj.LIZJ();
                        z = true;
                    }
                }
                if (z) {
                    C669502cc.LIZLLL++;
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "ForegroundApplicationRestartMonitor_noticeUserRestart");
                    transmitHandler.post(new Runnable() { // from class: X.02cq
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r0v2, types: [X.02cr] */
                        @Override // java.lang.Runnable
                        public final void run() {
                            final Handler handler2 = C669502cc.LIZIZ;
                            if (!ActivityStack.isAppBackGround() && handler2 != null) {
                                CommonFeedServiceImpl.LJJJ().LJJIJLIJ().LIZ(new C0U1Y<Boolean>() { // from class: X.02cr
                                    @Override // X.C0U1Y
                                    public final void LIZ(Exception exc) {
                                    }

                                    @Override // X.C0U1Y
                                    public final void LIZIZ(Boolean bool) {
                                        if (Boolean.TRUE.equals(bool)) {
                                            handler2.post(new Runnable() { // from class: X.02ck
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    Iterator it2 = ((CopyOnWriteArrayList) C669502cc.LJ).iterator();
                                                    while (it2.hasNext()) {
                                                        ((InterfaceC670202cj) it2.next()).LIZIZ();
                                                    }
                                                    TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                                    QmiHandler.setName2(transmitHandler2, "ForegroundApplicationRestartMonitor$2$1$1_run");
                                                    transmitHandler2.post(new Runnable() { // from class: X.02cs
                                                        public CallbackRunnable _d_p;

                                                        @Override // java.lang.Runnable
                                                        public final void run() throws InterruptedException {
                                                            boolean z2 = C669502cc.LIZ;
                                                            Application application = ApplicationHolder.getApplication();
                                                            Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(application.getPackageManager(), application.getPackageName());
                                                            intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.addFlags(268468224);
                                                            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(application, intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage);
                                                            try {
                                                                Thread.sleep(500L);
                                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
                                                            } catch (InterruptedException e) {
                                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.for38", "res12app", "java/lang/InterruptedException", ProfileManager.VERSION);
                                                                throw new RuntimeException(e);
                                                            }
                                                        }
                                                    });
                                                }
                                            });
                                        } else {
                                            Keva.getRepo("ab_repo_cold_boot").storeLong("restart_monitor_last_show_time", System.currentTimeMillis());
                                        }
                                    }
                                });
                            }
                        }
                    });
                    return;
                }
                handler.postDelayed(this, C669502cc.LIZJ);
            }
        }
    };
}
