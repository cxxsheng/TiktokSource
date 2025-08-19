package X;

import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.DeepLinkHandlerActivity;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.experiment.LiveDeeplinkCostOptExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ihT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1256760ihT {
    public C1256770ihU LIZ;
    public boolean LIZIZ;

    public static boolean LIZIZ() {
        Activity[] activityStack = ActivityStack.getActivityStack();
        if (activityStack != null) {
            for (Activity activity : activityStack) {
                Intrinsics.checkNotNull(activity);
                if (((Boolean) LiveDeeplinkCostOptExperiment.LIZ.getValue()).booleanValue()) {
                    if (!RouteMonitor.LJJJJLL().LJJIJIIJI(activity)) {
                        return false;
                    }
                } else if (!DeepLinkServiceImpl.LIZ().isDeeplinkHandlerActivity(activity)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void LIZ(DeepLinkHandlerActivity deepLinkHandlerActivity) {
        Intrinsics.checkNotNullParameter(deepLinkHandlerActivity, "deepLinkHandlerActivity");
        boolean zLIZ = C2054007uR.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("control() called with: deepLinkHandlerActivity = ");
        sb.append(deepLinkHandlerActivity);
        sb.append(", enable = ");
        sb.append(zLIZ);
        CrashlyticsWrapper.log(4, "DeeplinkFinishController", StringBuilderCache.release(sb));
        if (zLIZ) {
            boolean zLIZIZ = LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("control() called with: isColdStart = ");
            sb2.append(zLIZIZ);
            CrashlyticsWrapper.log(4, "DeeplinkFinishController", StringBuilderCache.release(sb2));
            if (zLIZIZ) {
                deepLinkHandlerActivity.e = true;
                final C1256770ihU c1256770ihU = new C1256770ihU();
                c1256770ihU.b = this.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("recordZlinkHandlerActivity() called with: deeplinkActivity = ");
                sb3.append(deepLinkHandlerActivity);
                CrashlyticsWrapper.log(4, "DeeplinkActivityLifeCycleCallback", StringBuilderCache.release(sb3));
                c1256770ihU.a = new WeakReference<>(deepLinkHandlerActivity);
                MainThreadExecutor.INSTANCE.LIZ(C2054007uR.LIZIZ(), new Runnable() { // from class: X.0ihX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c1256770ihU.LIZ("timeout");
                    }
                });
                ApplicationHolder.getApplication().registerActivityLifecycleCallbacks(c1256770ihU);
                this.LIZ = c1256770ihU;
            }
        }
    }
}
