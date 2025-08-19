package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iQc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246310iQc {
    public static InterfaceC1246330iQe LIZ;
    public static String LIZIZ = "";
    public static long LIZJ = -1;
    public static int LIZLLL = -1;
    public static final C1246320iQd LJ = new Application.ActivityLifecycleCallbacks() { // from class: X.0iQd
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            if ((!Intrinsics.areEqual(activity.getClass().getName(), C1246310iQc.LIZIZ)) || System.identityHashCode(activity) != C1246310iQc.LIZLLL) {
                InterfaceC1246330iQe interfaceC1246330iQe = C1246310iQc.LIZ;
                if (interfaceC1246330iQe != null) {
                    interfaceC1246330iQe.LIZ(SystemClock.elapsedRealtime() - C1246310iQc.LIZJ, C1246310iQc.LIZIZ);
                }
                String simpleName = activity.getClass().getSimpleName();
                Intrinsics.checkExpressionValueIsNotNull(simpleName, "activity.javaClass.simpleName");
                C1246310iQc.LIZIZ = simpleName;
                C1246310iQc.LIZJ = SystemClock.elapsedRealtime();
                C1246310iQc.LIZLLL = System.identityHashCode(activity);
            }
        }
    };
}
