package X;

import Y.ACallableS221S0000000_27;
import android.app.Application;
import android.os.Build;
import bolts.Task;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.antiaddic.AppStateReporter;
import com.ss.android.ugc.aweme.app.ActivityMonitor;
import com.ss.android.ugc.aweme.autoregister.runtime.AutoRegisterStatus;
import com.ss.android.ugc.aweme.degrade.experiment.EcsdkServiceLazyInitOptAB;
import com.ss.android.ugc.aweme.experiment.SlideBoostAB;
import com.ss.android.ugc.aweme.ipc.ExternalStorageChangeMonitor;
import com.ss.android.ugc.aweme.ipc.LiveIPCMonitor;
import com.ss.android.ugc.aweme.ipc.NetworkChangeMonitor;
import com.ss.android.ugc.aweme.service.HomepageComplexServiceImpl;
import com.ss.android.ugc.aweme.utils.permission.PermissionStateReporter;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0jEJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1277120jEJ {
    public static volatile C1277120jEJ LIZ;

    public C1277120jEJ() {
        AppStateReporter appStateReporterLJFF;
        Application application = ApplicationHolder.getApplication();
        if (application == null || (appStateReporterLJFF = HomepageComplexServiceImpl.LIZ().LJFF()) == null) {
            return;
        }
        if (!((Boolean) EcsdkServiceLazyInitOptAB.LIZ.getValue()).booleanValue()) {
            appStateReporterLJFF.LIZLLL();
        }
        appStateReporterLJFF.LIZJ(PermissionStateReporter.LIZ());
        appStateReporterLJFF.LIZJ(new InterfaceC1277160jEN() { // from class: X.0i57
            public static boolean b;

            @Override // X.InterfaceC1277160jEN
            public final void onAppEnterBackGround() {
                b = true;
            }

            @Override // X.InterfaceC1277160jEN
            public final void onMainActivityResumed() {
            }

            @Override // X.InterfaceC1277160jEN
            public final void onAppEnterForeground() {
                if (b) {
                    b = false;
                    TransmitHandler transmitHandler = new TransmitHandler();
                    QmiHandler.setName2(transmitHandler, "DialogHotStartListener_onAppEnterForeground");
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0i58
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                        }
                    }, TimeUnit.SECONDS.toMillis(5L));
                }
            }
        });
        appStateReporterLJFF.LIZJ(new InterfaceC1277160jEN() { // from class: X.0jC7
            @Override // X.InterfaceC1277160jEN
            public final void onMainActivityResumed() {
            }

            @Override // X.InterfaceC1277160jEN
            public final void onAppEnterForeground() {
                NetworkChangeMonitor.onAppEnterBackGround(false);
                LiveIPCMonitor.onAppEnterBackGround(false);
                C1289590jYQ.LJI();
                ExternalStorageChangeMonitor.startWatchingExternalStorage(AppContextManager.INSTANCE.getApplicationContext());
            }

            @Override // X.InterfaceC1277160jEN
            public final void onAppEnterBackGround() {
                HandlerC1288830jXC handlerC1288830jXC;
                NetworkChangeMonitor.onAppEnterBackGround(true);
                LiveIPCMonitor.onAppEnterBackGround(true);
                if (C1289590jYQ.LJIIJ && (handlerC1288830jXC = C1289590jYQ.LJIIJJI) != null) {
                    handlerC1288830jXC.sendEmptyMessage(1001);
                }
                boolean z = C1275880jCJ.LIZ;
                if (SlideBoostAB.LIZIZ()) {
                    SlideBoostAB.LIZ();
                    C1275880jCJ.LIZ();
                }
                ExternalStorageChangeMonitor.stopWatchingExternalStorage(AppContextManager.INSTANCE.getApplicationContext());
                if (!C1275750jC6.LIZJ && Build.VERSION.SDK_INT >= 28 && C1275740jC5.LIZ().LIZJ() && C1275740jC5.LIZ().LIZIZ() && C1275750jC6.LIZLLL != -1 && System.currentTimeMillis() - C1275750jC6.LIZLLL >= C1275740jC5.LIZ().LIZ()) {
                    Task.callInBackground(new ACallableS221S0000000_27(5));
                }
            }
        });
        if (!AutoRegisterStatus.INSTANCE.isLifecycleReady()) {
            new ActivityMonitor(application);
            ActivityMonitor.LIZIZ = HomepageComplexServiceImpl.LIZ().LJIIJJI();
            ActivityMonitor.LIZJ = C1277140jEL.LIZ;
        }
    }
}
