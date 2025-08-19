package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j8H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1273380j8H implements Application.ActivityLifecycleCallbacks {
    public int a;
    public boolean b;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1273370j8G.LIZ.getClass();
        C1273390j8I c1273390j8ILIZIZ = C1273370j8G.LIZIZ();
        if (c1273390j8ILIZIZ != null) {
            c1273390j8ILIZIZ.LIZJ.remove(Integer.valueOf(activity.hashCode()));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        int i = this.a + 1;
        this.a = i;
        if (i > 0 && this.b) {
            this.b = false;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        int i = this.a - 1;
        this.a = i;
        if (i == 0) {
            this.b = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1273370j8G.LIZ.getClass();
        C1273390j8I c1273390j8ILIZIZ = C1273370j8G.LIZIZ();
        if (c1273390j8ILIZIZ != null) {
            c1273390j8ILIZIZ.LIZJ.get(Integer.valueOf(activity.hashCode()));
            C1273400j8J c1273400j8J = c1273390j8ILIZIZ.LIZJ.get(Integer.valueOf(activity.hashCode()));
            if (c1273400j8J != null) {
                C1273420j8L c1273420j8L = c1273400j8J.LJ;
                if (c1273420j8L != null) {
                    c1273420j8L.LIZ(true);
                }
                C1273420j8L c1273420j8L2 = c1273400j8J.LJI;
                if (c1273420j8L2 != null) {
                    c1273420j8L2.LIZ(true);
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1273370j8G.LIZ.getClass();
        C1273390j8I c1273390j8ILIZIZ = C1273370j8G.LIZIZ();
        if (c1273390j8ILIZIZ != null) {
            C1273400j8J c1273400j8J = c1273390j8ILIZIZ.LIZJ.get(Integer.valueOf(activity.hashCode()));
            if (c1273400j8J != null) {
                C1273420j8L c1273420j8L = c1273400j8J.LJ;
                if (c1273420j8L != null) {
                    c1273420j8L.LIZ(false);
                }
                C1273420j8L c1273420j8L2 = c1273400j8J.LJI;
                if (c1273420j8L2 != null) {
                    c1273420j8L2.LIZ(false);
                }
                c1273390j8ILIZIZ.LIZLLL = c1273400j8J;
            }
            c1273390j8ILIZIZ.LJ = new WeakReference<>(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        boolean zLIZLLL;
        C0WOX c0wox;
        C0WOX c0wox2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1273370j8G.LIZ.getClass();
        C1273390j8I c1273390j8ILIZIZ = C1273370j8G.LIZIZ();
        if (c1273390j8ILIZIZ != null && !c1273390j8ILIZIZ.LIZJ.contains(Integer.valueOf(activity.hashCode()))) {
            ConcurrentHashMap<Integer, C1273400j8J> concurrentHashMap = c1273390j8ILIZIZ.LIZJ;
            Integer numValueOf = Integer.valueOf(activity.hashCode());
            if (C1273370j8G.LIZJ && (c0wox2 = C1273370j8G.LIZIZ) != null) {
                zLIZLLL = c0wox2.LIZLLL();
            } else {
                zLIZLLL = true;
            }
            if (C1273370j8G.LIZJ && (c0wox = C1273370j8G.LIZIZ) != null) {
                c0wox.LIZJ();
            }
            InterfaceC1273430j8M interfaceC1273430j8M = c1273390j8ILIZIZ.LIZIZ;
            C1273400j8J c1273400j8J = new C1273400j8J(zLIZLLL, false, interfaceC1273430j8M);
            c1273400j8J.LJ = new C1273420j8L(c1273400j8J.LIZ(activity.getClass().getCanonicalName(), "Activity"), c1273400j8J.LIZ(activity.getClass().getSimpleName(), "Activity"), interfaceC1273430j8M);
            concurrentHashMap.put(numValueOf, c1273400j8J);
        }
    }
}
