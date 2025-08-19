package X;

import android.content.Context;
import android.content.Intent;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.impl.RouteInstrumentation;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRule;
import com.ss.android.ugc.route_monitor.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0icl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1253840icl {
    public static final LruCache<Integer, C1253840icl> LJ = new LruCache<>(100);
    public static final AtomicInteger LJFF = new AtomicInteger(1);
    public final WeakReference<Context> LIZ;
    public final RouteInstrumentation LIZIZ;
    public final C1254340idZ LIZJ;
    public final C1254270idS LIZLLL;

    public C1253840icl(RouteInstrumentation routeInstrumentation, Context context, C1254340idZ c1254340idZ, C1254270idS c1254270idS) {
        this.LIZIZ = routeInstrumentation;
        this.LIZJ = c1254340idZ;
        this.LIZLLL = c1254270idS;
        this.LIZ = new WeakReference<>(context);
    }

    public final void LIZ(Context context, Intent[] intentArr, C1254340idZ c1254340idZ, boolean z, ControlRule controlRule) {
        Context context2 = context;
        if (context2 == null) {
            context2 = this.LIZ.get();
        }
        try {
            this.LIZIZ.handleExecStartTrustActivities$route_monitor_release(context2, intentArr, c1254340idZ, z, controlRule);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.route_out.PendingStartActivitiesAction", "handleExecStartTrustActivitiesLogic", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZJ.w("PendingStartActivitiesAction", "execStartActivity exception!", th);
        }
    }
}
