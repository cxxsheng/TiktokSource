package X;

import O.O;
import android.app.ActivityManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0zHq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class RunnableC1894350zHq implements Runnable, ByteXGenericLifecycleObserver {
    public static String d;
    public CallbackRunnable _d_p;
    public final int a;
    public final ActivityManager.AppTask b;
    public boolean c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            appPause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            appResume();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void appPause() {
        GameCPLogger.LIZJ("MultiStackFix", "remove time out");
        QmiHandler.removeCallbacks2(UtilityKotlinExtentionsKt.LIZ, this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        GameCPLogger.LIZJ("MultiStackFix", "remove ProcessLifecycleOwner");
        ProcessLifecycleOwner.Companion.get().getLifecycle().removeObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void appResume() {
        ActivityManager activityManager;
        try {
            if (this.c) {
                this.c = false;
                return;
            }
            GameCPLogger.LIZJ("MultiStackFix", "moveToFront");
            QmiHandler.removeCallbacks2(UtilityKotlinExtentionsKt.LIZ, this);
            ProcessLifecycleOwner.Companion.get().getLifecycle().removeObserver(this);
            Object systemService = HostProxy.getHostService().getHostContext().getAppContext().getSystemService("activity");
            if ((systemService instanceof ActivityManager) && (activityManager = (ActivityManager) systemService) != null) {
                try {
                    activityManager.moveTaskToFront(this.a, 0);
                    GameCPLogger.LIZJ("MultiStackFix", "moveToFront1");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam8.mul25", "appres3", "java/lang/Exception", ProfileManager.VERSION);
                    GameCPLogger.LIZJ("MultiStackFix", O.C("error1: ", e.getMessage()));
                    try {
                        GameCPLogger.LIZJ("MultiStackFix", "moveToFront2");
                        ActivityManager.AppTask appTask = this.b;
                        if (appTask != null) {
                            appTask.moveToFront();
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.gam8.mul25", "appres3", "java/lang/Exception", ProfileManager.VERSION);
                        GameCPLogger.LIZJ("MultiStackFix", O.C("error2: ", e2.getMessage()));
                    }
                }
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.g.bu.gam8.mul25", "appres3", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZJ("MultiStackFix", O.C("error3: ", e3.getMessage()));
        }
    }

    public RunnableC1894350zHq(int i, ActivityManager.AppTask appTask) {
        boolean z;
        this.a = i;
        this.b = appTask;
        if (ProcessLifecycleOwner.Companion.get().getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
    }
}
