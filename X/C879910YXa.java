package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0YXa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C879910YXa implements InterfaceC872060Y2v, Application.ActivityLifecycleCallbacks {
    public static final C879910YXa a = new C879910YXa();
    public static final ArrayList<Pair<Activity, C879920YXb>> b = new ArrayList<>();
    public static boolean c;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // X.InterfaceC872060Y2v
    public final void LIZ() {
        C879920YXb c879920YXbLIZJ = LIZJ();
        if (c879920YXbLIZJ != null) {
            c879920YXbLIZJ.LIZ();
        }
    }

    public static C879920YXb LIZJ() {
        Pair pair = (Pair) CollectionsKt___CollectionsKt.lastOrNull((List) b);
        if (pair != null) {
            return (C879920YXb) pair.getSecond();
        }
        return null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof InterfaceC1181330gjo) {
            LJFF(activity);
        }
    }

    public final void LIZLLL(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C879920YXb c879920YXbLIZJ = LIZJ();
        if (c879920YXbLIZJ != null) {
            c879920YXbLIZJ.LIZJ();
            c879920YXbLIZJ.LJII = type;
            if (c879920YXbLIZJ.LIZIZ == 0) {
                c879920YXbLIZJ.LIZJ = SystemClock.uptimeMillis();
                c879920YXbLIZJ.LIZIZ = 1;
            }
        }
    }

    @Subscribe
    public final void onVideoPlayerStatus(C871930Y2i event) {
        C879920YXb c879920YXbLIZJ;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZJ;
        if ((i == 3 || i == 5 || i == 2) && (c879920YXbLIZJ = LIZJ()) != null) {
            c879920YXbLIZJ.LIZ();
        }
    }

    public static void LIZIZ(Activity activity) {
        Iterator<Pair<Activity, C879920YXb>> it = b.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Pair<Activity, C879920YXb> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            if (Intrinsics.areEqual(next.getFirst(), activity)) {
                it.remove();
            }
        }
        b.add(new Pair<>(activity, new C879920YXb(activity)));
    }

    public static void LJFF(Activity activity) {
        Iterator<Pair<Activity, C879920YXb>> it = b.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Pair<Activity, C879920YXb> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Pair<Activity, C879920YXb> pair = next;
            if (Intrinsics.areEqual(pair.getFirst(), activity)) {
                pair.getSecond();
                it.remove();
                return;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        C879920YXb c879920YXbLIZJ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if ((activity instanceof InterfaceC1181330gjo) && (c879920YXbLIZJ = LIZJ()) != null) {
            if (c879920YXbLIZJ.LIZIZ == 3) {
                c879920YXbLIZJ.LJFF = SystemClock.uptimeMillis();
                c879920YXbLIZJ.LIZIZ = 4;
            } else {
                c879920YXbLIZJ.LIZJ();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        C879920YXb c879920YXbLIZJ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof InterfaceC1181330gjo) {
            LIZIZ(activity);
        } else {
            if (!(activity instanceof AnonymousClass1463) || (c879920YXbLIZJ = LIZJ()) == null || c879920YXbLIZJ.LIZIZ != 1) {
                return;
            }
            c879920YXbLIZJ.LIZLLL = SystemClock.uptimeMillis();
            c879920YXbLIZJ.LIZIZ = 2;
        }
    }
}
