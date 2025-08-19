package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.DBHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.19ih, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class RunnableC21658019ih implements Runnable {
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        DBHelper.enableCacheOpt = false;
        try {
            if (C21658119ii.LIZ()) {
                if (C21658119ii.LIZ) {
                    DBHelper.getInstance(ApplicationHolder.getApplication()).insertEventWithCache(null);
                }
                if (C21658119ii.LIZIZ) {
                    DBHelper.getInstance(ApplicationHolder.getApplication()).insertMiscLogWithCache(null);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.sta5.StatisticLoggerWrapper$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
