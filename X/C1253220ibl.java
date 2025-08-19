package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* renamed from: X.0ibl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1253220ibl extends C1253270ibq {
    public static volatile boolean a;
    public static int b;
    public static WeakReference<Activity> f;
    public static final C1253220ibl g = new C1253220ibl();
    public static final C1251250iYa<InterfaceC454340Hkz> c = new C1251250iYa<>();
    public static final C1251250iYa<InterfaceC1253200ibj> d = new C1251250iYa<>();
    public static final C1251250iYa<C1253090ibY> e = new C1251250iYa<>();

    public static boolean LJIIZILJ() {
        if (b > 0) {
            return true;
        }
        return false;
    }

    @Override // X.C1253270ibq, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(final Activity activity) {
        e.LIZIZ(new InterfaceC1251260iYb<C1253090ibY>() { // from class: X.0ibn
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1251260iYb
            public final void LIZ(InterfaceC454280Hkt interfaceC454280Hkt) {
                ((C1253270ibq) interfaceC454280Hkt).onActivityDestroyed(activity);
            }
        });
    }

    @Override // X.C1253270ibq, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(final Activity activity) {
        e.LIZIZ(new InterfaceC1251260iYb<C1253090ibY>() { // from class: X.0ibo
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1251260iYb
            public final void LIZ(InterfaceC454280Hkt interfaceC454280Hkt) {
                ((C1253270ibq) interfaceC454280Hkt).onActivityPaused(activity);
            }
        });
    }

    public final void LJIJ(Application application) {
        if (a) {
            return;
        }
        synchronized (this) {
            if (!a) {
                application.registerActivityLifecycleCallbacks(g);
                a = true;
            }
        }
    }

    @Override // X.C1253270ibq, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(final Activity activity) {
        f = new WeakReference<>(activity);
        e.LIZIZ(new InterfaceC1251260iYb<C1253090ibY>() { // from class: X.0ibp
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1251260iYb
            public final void LIZ(InterfaceC454280Hkt interfaceC454280Hkt) {
                ((C1253270ibq) interfaceC454280Hkt).onActivityResumed(activity);
            }
        });
    }

    @Override // X.C1253270ibq, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(final Activity activity) {
        int i = b + 1;
        b = i;
        if (i == 1) {
            c.LIZIZ(new InterfaceC1251260iYb<InterfaceC454340Hkz>() { // from class: X.0ibi
                @Override // X.InterfaceC1251260iYb
                public final void LIZ(InterfaceC454280Hkt interfaceC454280Hkt) {
                    ((InterfaceC454340Hkz) interfaceC454280Hkt).LJIILL(activity);
                }
            });
        }
        e.LIZIZ(new InterfaceC1251260iYb<C1253090ibY>() { // from class: X.0ibr
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1251260iYb
            public final void LIZ(InterfaceC454280Hkt interfaceC454280Hkt) {
                ((C1253270ibq) interfaceC454280Hkt).onActivityStarted(activity);
            }
        });
    }

    @Override // X.C1253270ibq, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(final Activity activity) {
        int i = b - 1;
        b = i;
        if (i <= 0) {
            b = 0;
            d.LIZIZ(new InterfaceC1251260iYb<InterfaceC1253200ibj>(activity) { // from class: X.0ibk
                @Override // X.InterfaceC1251260iYb
                public final void LIZ(InterfaceC454280Hkt interfaceC454280Hkt) {
                    ((InterfaceC1253200ibj) interfaceC454280Hkt).enterBackground();
                }
            });
        }
        e.LIZIZ(new InterfaceC1251260iYb<C1253090ibY>() { // from class: X.0ibs
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1251260iYb
            public final void LIZ(InterfaceC454280Hkt interfaceC454280Hkt) {
                ((C1253270ibq) interfaceC454280Hkt).onActivityStopped(activity);
            }
        });
    }

    @Override // X.C1253270ibq, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(final Activity activity, final Bundle bundle) {
        e.LIZIZ(new InterfaceC1251260iYb<C1253090ibY>() { // from class: X.0ibm
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1251260iYb
            public final void LIZ(InterfaceC454280Hkt interfaceC454280Hkt) {
                ((C1253270ibq) interfaceC454280Hkt).onActivityCreated(activity, bundle);
            }
        });
    }

    @Override // X.C1253270ibq, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(final Activity activity, final Bundle bundle) {
        e.LIZIZ(new InterfaceC1251260iYb<C1253090ibY>(activity, bundle) { // from class: X.0ibt
            @Override // X.InterfaceC1251260iYb
            public final void LIZ(InterfaceC454280Hkt interfaceC454280Hkt) {
                interfaceC454280Hkt.getClass();
            }
        });
    }
}
