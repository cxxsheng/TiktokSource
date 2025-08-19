package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.dpf.experiment.ActivityChangeDurationAB;
import com.ss.android.ugc.aweme.viewopt.SystemFlagMerger;
import com.ss.android.ugc.aweme.viewopt.SystemFlagMergerOpt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;

/* renamed from: X.0j0Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1268510j0Q extends AbstractC1268480j0N implements Application.ActivityLifecycleCallbacks {
    @Override // X.InterfaceC1268310j06
    public final String name() {
        return "ActivityLifecycleScenario";
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    public C1268510j0Q() {
    }

    public C1268510j0Q(int i) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        HashMap map = new HashMap();
        map.put("ctx_name", activity.getClass().getSimpleName());
        LJJJIL().LJ("on_activity_stopped", map);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        if (SystemFlagMergerOpt.LIZ(activity)) {
            SystemFlagMerger.LIZLLL(activity.getWindow());
            SystemFlagMerger.LJFF();
        }
        HashMap map = new HashMap();
        map.put("ctx_name", activity.getClass().getSimpleName());
        LJJJIL().LJ("on_activity_resumed", map);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        HashMap map = new HashMap();
        map.put("ctx_name", activity.getClass().getSimpleName());
        LJJJIL().LJ("on_activity_destroyed", map);
        String simpleName = activity.getClass().getSimpleName();
        HashMap map2 = new HashMap();
        map2.put("ctx_name", simpleName);
        onEvent("ActivityLifecycleScenario", 0, "onActivityDestroyed", map2);
        int intValue = ABManager.getInstance().getIntValue(true, "douyin_activity_destory_perf_opt_ab", 31744, 0);
        if (intValue > 0) {
            C1268490j0O.LIZ.getClass();
            C1268490j0O.LIZ(intValue);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (SystemFlagMergerOpt.LIZ(activity)) {
            SystemFlagMerger.LIZ.clear();
            Disposable disposable = SystemFlagMerger.LIZIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            SystemFlagMerger.LIZIZ = null;
        }
        HashMap map = new HashMap();
        map.put("ctx_name", activity.getClass().getSimpleName());
        LJJJIL().LJ("on_activity_paused", map);
        LJJJIL().LJ("on_activity_change", map);
        LJJJIL().LIZIZ().postDelayed(new Runnable() { // from class: X.0j0P
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Activity topResumeActivity = AppMonitor.INSTANCE.getTopResumeActivity();
                HashMap map2 = new HashMap();
                if (topResumeActivity != null) {
                    map2.put("ctx_name", topResumeActivity.getClass().getSimpleName());
                }
                this.a.LJJJIL().LJ("on_activity_change_release", map2);
            }
        }, ((Number) ActivityChangeDurationAB.LIZ.getValue()).longValue());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        HashMap map = new HashMap();
        map.put("ctx_name", activity.getClass().getSimpleName());
        LJJJIL().LJ("on_activity_created", map);
        String simpleName = activity.getClass().getSimpleName();
        HashMap map2 = new HashMap();
        map2.put("ctx_name", simpleName);
        onEvent("ActivityLifecycleScenario", 0, "onActivityCreated", map2);
    }
}
