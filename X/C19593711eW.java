package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.download.custommade.NewCustomInstallActivity;
import com.bytedance.android.gamecp.business.download.custommade.bean.InstallFailReason;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11eW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19593711eW implements ByteXGenericLifecycleObserver {
    public final Lifecycle a;
    public final Context b;
    public final C19594711eg c;
    public final int d;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onForeground();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onBackground();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onBackground() {
        GameCPLogger.LIZ("CustomInstaller", "onBackground");
    }

    public final void onSessionCommitFailEvent() {
        Context context = this.b;
        if (context instanceof NewCustomInstallActivity) {
            C19549711Tw.LIZ.onCustomInstallFailedEvent(((NewCustomInstallActivity) context).q, InstallFailReason.STATUS_FAILURE_SESSION_COMMIT_IN_BG_FAIL);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onForeground() {
        GameCPLogger.LIZ("CustomInstaller", "onForeground sessionCommit continue");
        try {
            if (this.c.LJFF.contains(Integer.valueOf(this.d))) {
                GameCPLogger.LIZ("CustomInstaller", "onForeground already commit return");
                return;
            }
            this.c.getClass();
            if (C19594111ea.LIZ.getValue().LJIILL()) {
                DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: X.11eX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            GameCPLogger.LIZ("CustomInstaller", "sessionCommit 新方案");
                            C19593711eW c19593711eW = this.a;
                            c19593711eW.c.LJIILIIL(c19593711eW.d, c19593711eW.b);
                            C19593711eW c19593711eW2 = this.a;
                            c19593711eW2.c.LJFF.remove(Integer.valueOf(c19593711eW2.d));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.cus.NewSessionInstaller$AppLifeCycleObserver$sessionCommit$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            GameCPLogger.e("CustomInstaller", "onForeground exception:", th);
                            this.a.onSessionCommitFailEvent();
                        }
                    }
                });
            } else {
                DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: X.11eY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            C19593711eW c19593711eW = this.a;
                            c19593711eW.c.LJIILIIL(c19593711eW.d, c19593711eW.b);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.cus.NewSessionInstaller$AppLifeCycleObserver$onForeground$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            GameCPLogger.e("CustomInstaller", "onForeground exception:", th);
                            this.a.onSessionCommitFailEvent();
                        }
                    }
                });
            }
            Lifecycle lifecycle = this.a;
            if (lifecycle != null) {
                lifecycle.removeObserver(this);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.cus.new98", "ofor3", "java/lang/Throwable", ProfileManager.VERSION);
            GameCPLogger.e("CustomInstaller", "onForeground", th);
        }
    }

    public C19593711eW(Lifecycle lifecycle, Context context, C19594711eg sessionInstaller, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionInstaller, "sessionInstaller");
        this.a = lifecycle;
        this.b = context;
        this.c = sessionInstaller;
        this.d = i;
    }
}
