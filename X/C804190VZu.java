package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0VZu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C804190VZu {
    public static int LIZ;
    public static final LinkedList<Activity> LIZIZ = new LinkedList<>();
    public static final HashSet<C804210VZw> LIZJ = new HashSet<>();
    public static long LIZLLL = 0;
    public static final AtomicBoolean LJ = new AtomicBoolean(false);

    public static Activity LIZ() {
        LinkedList<Activity> linkedList = LIZIZ;
        if (linkedList.isEmpty()) {
            return null;
        }
        return linkedList.getLast();
    }

    public static synchronized Activity LIZIZ() {
        for (int size = LIZIZ.size() - 1; size >= 0; size--) {
            Activity activity = LIZIZ.get(size);
            if (activity != null && !activity.isFinishing()) {
                return activity;
            }
        }
        return LIZ();
    }

    public static void LIZJ(Application application) {
        if (!LJ.compareAndSet(false, true)) {
            return;
        }
        if (LIZLLL <= 0) {
            LIZLLL = SystemClock.elapsedRealtime();
        }
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0VZv
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                C804190VZu.LIZIZ.remove(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                int i = C804190VZu.LIZ + 1;
                C804190VZu.LIZ = i;
                if (i == 1) {
                    C0VYC.LIZ("AccountActivityStack", "notifyForeground");
                    Iterator<C804210VZw> it = C804190VZu.LIZJ.iterator();
                    while (it.hasNext()) {
                        it.next().getClass();
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                int i = C804190VZu.LIZ - 1;
                C804190VZu.LIZ = i;
                if (i == 0) {
                    C0VYC.LIZ("AccountActivityStack", "notifyForeground");
                    Iterator<C804210VZw> it = C804190VZu.LIZJ.iterator();
                    while (it.hasNext()) {
                        it.next().getClass();
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                C804190VZu.LIZIZ.add(activity);
            }
        });
    }
}
