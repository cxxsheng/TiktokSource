package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import java.lang.ref.WeakReference;
import java.util.LinkedList;

/* renamed from: X.0IvG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C486190IvG implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (C486280IvP.LJ(activity)) {
            return;
        }
        try {
            for (int size = C486280IvP.LIZ.size() - 1; size >= 0; size--) {
                if (C486280IvP.LIZLLL(size, true, false) == activity) {
                    C486280IvP.LIZ.remove(size);
                    return;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.man.HostActivityManager$1", "onActivityDestroyed", "java/lang/Exception", ProfileManager.VERSION);
            C0JTV.LIZLLL("HostActivityManager", "onActivityDestroyed", e);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (C486280IvP.LJ(activity)) {
            return;
        }
        LinkedList<WeakReference<Activity>> linkedList = C486280IvP.LIZ;
        if (linkedList.size() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addHostProcessActivity: ");
            sb.append(activity);
            BdpLogger.i("Init_Animation", StringBuilderCache.release(sb));
            linkedList.add(new WeakReference<>(activity));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (C486280IvP.LJ(activity)) {
            return;
        }
        try {
            int size = C486280IvP.LIZ.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                if (C486280IvP.LIZLLL(size, true, false) == activity) {
                    C486280IvP.LIZ.remove(size);
                    break;
                }
                size--;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addHostProcessActivity: ");
            sb.append(activity);
            BdpLogger.i("Init_Animation", StringBuilderCache.release(sb));
            C486280IvP.LIZ.add(new WeakReference<>(activity));
            if (!TextUtils.isEmpty(C486170IvE.LIZIZ)) {
                AppBrandLogger.i("AppJumpListManager", "clearCurrentForegroundAppId");
            }
            synchronized (C486170IvE.class) {
                C486170IvE.LIZIZ = "";
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.man.HostActivityManager$1", "oacsta7", "java/lang/Exception", ProfileManager.VERSION);
            C0JTV.LIZLLL("HostActivityManager", "onActivityStarted", e);
        }
    }
}
