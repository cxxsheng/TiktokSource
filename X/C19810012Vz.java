package X;

import Y.ARunnableS375S0100000_39;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Vz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19810012Vz {
    public static int LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static volatile boolean LJII;
    public static final C19810012Vz LIZ = new C19810012Vz();
    public static final List<C12WJ> LJFF = new ArrayList();
    public static volatile int LJI = -1;
    public static final C12W0 LJIIIIZZ = new Application.ActivityLifecycleCallbacks() { // from class: X.12W0
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (C19810012Vz.LIZIZ == 0) {
                C19810012Vz.LIZIZ = activity.hashCode();
            }
            C19810012Vz.LJI = 2;
            C19810012Vz.LIZLLL = System.currentTimeMillis();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            int i = C19810012Vz.LIZIZ;
            C19810012Vz.LIZIZ = activity.hashCode();
            if (i == 0) {
                C19810012Vz.LJI = 1;
                C19810012Vz.LIZJ = System.currentTimeMillis();
                C19810012Vz.LIZIZ();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            int i = C19810012Vz.LIZIZ;
            C19810012Vz.LIZIZ = activity.hashCode();
            if (i == 0) {
                C19810012Vz.LJI = 1;
                C19810012Vz.LIZJ = System.currentTimeMillis();
                C19810012Vz.LIZIZ();
                return;
            }
            C12WA c12wa = C19585611dD.LIZ.get();
            if (c12wa == null || c12wa.LJFF() != 1) {
                return;
            }
            C12W1.LIZ.getClass();
            if (!Intrinsics.areEqual(C12W1.LJIIJJI, Boolean.TRUE)) {
                return;
            }
            C19810012Vz c19810012Vz = C19810012Vz.LIZ;
            if (C19810012Vz.LJ >= C19810012Vz.LIZLLL) {
                return;
            }
            synchronized (c19810012Vz) {
                Iterator it = ((ArrayList) C19810012Vz.LJFF).iterator();
                while (it.hasNext()) {
                    ((C12WJ) it.next()).LIZ();
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (activity.hashCode() == C19810012Vz.LIZIZ) {
                C19810012Vz.LIZIZ = 0;
                C19810012Vz.LJI = 0;
                synchronized (C19810012Vz.LIZ) {
                    Iterator it = ((ArrayList) C19810012Vz.LJFF).iterator();
                    while (it.hasNext()) {
                        ((C12WJ) it.next()).onAppBackground();
                    }
                }
                C19810012Vz.LJ = System.currentTimeMillis();
                C12WA c12wa = C19585611dD.LIZ.get();
                if (c12wa != null && c12wa.LJFF() == 1) {
                    C12W1.LIZ.getClass();
                    if (Intrinsics.areEqual(C12W1.LJIIJJI, Boolean.TRUE) && C19810012Vz.LJ - C19810012Vz.LIZLLL > 1500) {
                        C19810012Vz.LIZJ();
                    }
                }
            }
        }
    };

    public static boolean LJ() {
        if (LJI == 0) {
            return true;
        }
        return false;
    }

    public static void LIZIZ() {
        synchronized (LIZ) {
            Iterator it = ((ArrayList) LJFF).iterator();
            while (it.hasNext()) {
                ((C12WJ) it.next()).onAppForeground();
            }
        }
    }

    public static void LIZJ() {
        synchronized (LIZ) {
            Iterator it = ((ArrayList) LJFF).iterator();
            while (it.hasNext()) {
                ((C12WJ) it.next()).LIZIZ();
            }
        }
    }

    public final synchronized void LJFF() {
        C19808912Vo c19808912Vo = C19808912Vo.LIZ;
        synchronized (this) {
            synchronized (LIZ) {
                List<C12WJ> list = LJFF;
                if (!((ArrayList) list).contains(c19808912Vo)) {
                    ((ArrayList) list).add(c19808912Vo);
                }
            }
        }
    }

    public static void LIZ(C19807512Va nativeAppLinkModel) {
        Intrinsics.checkNotNullParameter(nativeAppLinkModel, "nativeAppLinkModel");
        C0H8V.LIZIZ(new ARunnableS375S0100000_39(nativeAppLinkModel, 0), 5000L);
    }

    public final synchronized boolean LIZLLL(Application application) {
        if (!LJII && application != null) {
            application.registerActivityLifecycleCallbacks(LJIIIIZZ);
            LJII = true;
        }
        return LJII;
    }
}
