package X;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.media.AudioManager;
import android.os.IBinder;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.bean.RestoreScene;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.impl.RecommendFeedRestoreService;
import com.ss.android.ugc.aweme.legoImp.task.appkiller.RestartApplicationService;
import com.ss.android.ugc.aweme.settings.LowMemoryKillConfig;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;

/* renamed from: X.0HEr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C441980HEr implements Consumer<Long> {
    public int a;
    public int b;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Long l) {
        boolean zIsMusicActive;
        int i;
        this.a++;
        try {
            zIsMusicActive = ((AudioManager) ApplicationHolder.getApplication().getSystemService("audio")).isMusicActive();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.low4", "isaupla2", "java/lang/Throwable", ProfileManager.VERSION);
            zIsMusicActive = true;
        }
        int i2 = 0;
        if (zIsMusicActive) {
            i = 0;
        } else {
            i = this.b + 1;
        }
        this.b = i;
        int i3 = this.a;
        Lazy lazy = LowMemoryKillConfig.LIZIZ;
        if (i3 == ((C442000HEt) lazy.getValue()).LIZ()) {
            Disposable disposable = C0HAE.LIZLLL;
            if (disposable != null) {
                C0HAE.LJ = null;
                disposable.dispose();
            }
            if (this.b >= ((C442000HEt) lazy.getValue()).LIZIZ() && !C0HAE.LIZ(ApplicationHolder.getApplication())) {
                Iterator it = ((ArrayList) C0HAE.LJFF).iterator();
                while (it.hasNext()) {
                    i2++;
                    if (((InterfaceC690202fx) it.next()).LIZ()) {
                        ALog.w("LowMemoryAppKillSelf", "start killProcess ");
                        String currentSessionId = AppLog.getCurrentSessionId();
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("self_terminate", String.valueOf(i2));
                        eventMapBuilderNewBuilder.appendParam("launch_time", C0HAE.LIZIZ);
                        eventMapBuilderNewBuilder.appendParam("session_duration", C0HAE.LIZJ);
                        eventMapBuilderNewBuilder.appendParam("session_id", currentSessionId);
                        TrackerAttributionWrapper.LIZJ("prf_low_memory_self_terminate", "com.ss.android.ugc.aweme.legoImp.task.LowMemoryAppKillSelf", "com.ss.android.ugc.aweme.legoImp.task.LowMemoryAppKillSelf", "killProcess", "(I)V", ProfileManager.VERSION, eventMapBuilderNewBuilder.builder());
                        C0HAE.LIZJ = 0L;
                        RecommendFeedRestoreService.LJII().LIZLLL(RestoreScene.SCENE_BACK_SELF_KILL);
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "LowMemoryAppKillSelf_killProcess");
                        transmitHandler.postDelayed(new Runnable() { // from class: X.0H9U
                            public CallbackRunnable _d_p;

                            /* JADX WARN: Type inference failed for: r0v8, types: [X.0H9V] */
                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    if (C0HAE.LIZ(ApplicationHolder.getApplication())) {
                                        return;
                                    }
                                    Activity[] activityStack = ActivityStack.getActivityStack();
                                    for (int length = activityStack.length - 1; length > -1; length--) {
                                        activityStack[length].finish();
                                    }
                                    Intent intent = new Intent(ApplicationHolder.getApplication(), (Class<?>) RestartApplicationService.class);
                                    intent.putExtra("s_FLAG_RESTART_MAIN_PROCESS", Process.myPid());
                                    if (ApplicationHolder.getApplication() != null) {
                                        LIZ(ApplicationHolder.getApplication(), intent, new ServiceConnection() { // from class: X.0H9V
                                            public AsyncContext _async_context;

                                            @Override // android.content.ServiceConnection
                                            public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                                                CallbackContextCarrier.restore(CallbackContextCarrier.replay(this._async_context));
                                            }

                                            @Override // android.content.ServiceConnection
                                            public final void onServiceDisconnected(ComponentName componentName) {
                                            }
                                        });
                                    }
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.le.ta.LowMemoryAppKillSelf$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }

                            public static void LIZ(Application application, Intent intent, C0H9V c0h9v) {
                                CallbackContextCarrier.captureAndSet(c0h9v);
                                if (!HeliosOptimize.shouldSkip(101401, application)) {
                                    Object[] objArr = {intent, c0h9v, 1};
                                    if (!HeliosOptimize.shouldSkip(101401, application, objArr)) {
                                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                                        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z");
                                        extraInfo.setHashTokenValue(-336417250);
                                        extraInfo.psm = 0;
                                        Result resultPreInvoke = heliosApiHook.preInvoke(101401, "android/app/Application", "bindService", application, objArr, "boolean", extraInfo);
                                        if (resultPreInvoke.isIntercept()) {
                                            ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
                                            return;
                                        }
                                    }
                                }
                                application.bindService(intent, c0h9v, 1);
                            }
                        }, 5000L);
                        return;
                    }
                }
            }
        }
    }
}
