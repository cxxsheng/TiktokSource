package X;

import android.app.Instrumentation;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.impl.RouteInstrumentation;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRule;
import com.ss.android.ugc.route_monitor.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0ick, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1253830ick {
    public static final LruCache<Integer, C1253830ick> LJ = new LruCache<>(100);
    public static final AtomicInteger LJFF = new AtomicInteger(1);
    public final WeakReference<Context> LIZ;
    public final RouteInstrumentation LIZIZ;
    public final ResolveInfo LIZJ;
    public final AbstractC1254350ida LIZLLL;

    public final Instrumentation.ActivityResult LIZIZ(Context context, Intent intent) {
        AbstractC1254350ida abstractC1254350ida = this.LIZLLL;
        if (context == null && (context = this.LIZ.get()) == null) {
            abstractC1254350ida.getClass();
            Logger.LIZJ.w("PendingStartActivityAction", "StartActivityOriginInvoker call() called, whoContext is null!, cancel start activity");
            return null;
        }
        return abstractC1254350ida.LIZ(context, intent);
    }

    public C1253830ick(RouteInstrumentation routeInstrumentation, Context context, ResolveInfo resolveInfo, AbstractC1254350ida abstractC1254350ida) {
        this.LIZIZ = routeInstrumentation;
        this.LIZJ = resolveInfo;
        this.LIZLLL = abstractC1254350ida;
        this.LIZ = new WeakReference<>(context);
    }

    public final void LIZ(Context context, Intent intent, ResolveInfo resolveInfo, boolean z, ControlRule controlRule) {
        ResolveInfo resolveInfo2 = resolveInfo;
        Context context2 = context;
        if (context2 == null) {
            context2 = this.LIZ.get();
        }
        if (resolveInfo2 == null) {
            resolveInfo2 = this.LIZJ;
        }
        try {
            this.LIZIZ.handleExecStartTrustActivity$route_monitor_release(context2, intent, resolveInfo2, z, controlRule);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.route_out.PendingStartActivityAction", "handleExecStartTrustActivityLogic", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZJ.w("PendingStartActivityAction", "execStartActivity exception!", th);
        }
    }
}
