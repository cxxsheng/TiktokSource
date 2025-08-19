package X;

import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.02HD, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02HD {
    public static volatile boolean LIZ;
    public static WeakReference<Activity> LIZIZ;
    public static WeakReference<Context> LIZJ;
    public static String LIZLLL;
    public static long LJ;
    public static final List<C02HE> LJFF = new CopyOnWriteArrayList();
    public static final RunnableC410201bt LJI = new Runnable() { // from class: X.01bt
        @Override // java.lang.Runnable
        public final void run() {
            try {
                AppLog.flush();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.sta5.sta20", "lam40", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    };

    public static void LIZ(C02HE c02he) {
        ((CopyOnWriteArrayList) LJFF).remove(c02he);
    }
}
