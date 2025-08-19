package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* renamed from: X.0jOP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1283380jOP implements Application.ActivityLifecycleCallbacks, InterfaceC1282620jNB {
    public final ArrayList<InterfaceC1283390jOQ> a = new ArrayList<>();
    public WeakReference<Activity> b;
    public boolean c;
    public int d;
    public volatile boolean e;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // X.InterfaceC1282620jNB
    public final boolean isForeground() {
        return this.e;
    }

    public C1283380jOP() {
        Application application = C1284350jPy.LIZIZ;
        application.unregisterActivityLifecycleCallbacks(this);
        application.registerActivityLifecycleCallbacks(this);
    }

    @Override // X.InterfaceC1282620jNB
    public final String LIZJ() {
        Activity activity;
        WeakReference<Activity> weakReference = this.b;
        if (weakReference == null || (activity = weakReference.get()) == null) {
            return "";
        }
        return activity.getClass().getCanonicalName();
    }

    public final Object[] LIZLLL() {
        Object[] array;
        synchronized (this.a) {
            if (this.a.size() > 0) {
                array = this.a.toArray();
            } else {
                array = null;
            }
        }
        if (array == null) {
            return new Object[0];
        }
        return array;
    }

    @Override // X.InterfaceC1282620jNB
    public final void LIZ(InterfaceC1283390jOQ interfaceC1283390jOQ) {
        if (interfaceC1283390jOQ == null) {
            return;
        }
        synchronized (this.a) {
            this.a.add(interfaceC1283390jOQ);
        }
    }

    @Override // X.InterfaceC1282620jNB
    public final void LIZIZ(C1282610jNA c1282610jNA) {
        if (c1282610jNA == null) {
            return;
        }
        synchronized (this.a) {
            this.a.remove(c1282610jNA);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        for (Object obj : LIZLLL()) {
            ((InterfaceC1283390jOQ) obj).onActivityPause(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        this.b = new WeakReference<>(activity);
        for (Object obj : LIZLLL()) {
            ((InterfaceC1283390jOQ) obj).onActivityResume(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        for (Object obj : LIZLLL()) {
            ((InterfaceC1283390jOQ) obj).onActivityStarted(activity);
        }
        if (this.c) {
            this.c = false;
            return;
        }
        int i = this.d + 1;
        this.d = i;
        if (i == 1) {
            this.e = true;
            for (Object obj2 : LIZLLL()) {
                ((InterfaceC1283390jOQ) obj2).onFront(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        if (activity.isChangingConfigurations()) {
            this.c = true;
            return;
        }
        int i = this.d - 1;
        this.d = i;
        if (i == 0) {
            this.e = false;
            for (Object obj : LIZLLL()) {
                ((InterfaceC1283390jOQ) obj).onBackground(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        for (Object obj : LIZLLL()) {
            ((InterfaceC1283390jOQ) obj).onActivityCreated(activity);
        }
    }
}
