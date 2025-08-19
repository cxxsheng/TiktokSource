package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Observable;

/* renamed from: X.0Hfy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451230Hfy extends Observable implements Application.ActivityLifecycleCallbacks {
    public static final C451240Hfz d = new C0HBJ<C451230Hfy>() { // from class: X.0Hfz
        @Override // X.C0HBJ
        public final C451230Hfy create(Object[] objArr) {
            return new C451230Hfy();
        }
    };
    public static volatile boolean e = true;
    public static volatile boolean f = false;
    public final List<Application.ActivityLifecycleCallbacks> a = new ArrayList();
    public int b;
    public WeakReference<Activity> c;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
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

    public static C451230Hfy LIZ() {
        return d.get(new Object[0]);
    }

    public final Activity getTopActivity() {
        WeakReference<Activity> weakReference = this.c;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public C451230Hfy() {
        e = ActivityLifecycleObserver.getIns().isBackGround();
        Activity topActivity = ActivityLifecycleObserver.getIns().getTopActivity();
        if (topActivity != null) {
            this.c = new WeakReference<>(topActivity);
        }
        ActivityLifecycleObserver.getIns().addActivityLifeCycleListener(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Object[] array;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityPaused:");
        sb.append(activity.getClass().getName());
        C0HZA.LIZIZ("SysDialogActivityLifecycleObserver", StringBuilderCache.release(sb));
        if (!activity.getClass().getName().contains("TSysActivity") && !activity.getClass().getName().contains("BSysActivity")) {
            synchronized (this.a) {
                if (((ArrayList) this.a).size() > 0) {
                    array = ((ArrayList) this.a).toArray();
                } else {
                    array = null;
                }
            }
            if (array != null) {
                for (Object obj : array) {
                    ((Application.ActivityLifecycleCallbacks) obj).onActivityPaused(activity);
                }
            }
            int i = this.b - 1;
            this.b = i;
            if (i <= 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onEnterBackground,topActivity:");
                sb2.append(getTopActivity());
                C0HZA.LIZIZ("SysDialogActivityLifecycleObserver", StringBuilderCache.release(sb2));
                e = true;
                setChanged();
                notifyObservers(Boolean.valueOf(e));
            }
            if (this.b < 0) {
                this.b = 0;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Object[] array;
        if (C0HZA.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onActivityResumed:");
            sb.append(activity.getClass().getName());
            C0HZA.LIZIZ("SysDialogActivityLifecycleObserver", StringBuilderCache.release(sb));
        }
        if (!activity.getClass().getName().contains("TSysActivity") && !activity.getClass().getName().contains("BSysActivity")) {
            synchronized (this.a) {
                if (((ArrayList) this.a).size() > 0) {
                    array = ((ArrayList) this.a).toArray();
                } else {
                    array = null;
                }
            }
            if (array != null) {
                for (Object obj : array) {
                    ((Application.ActivityLifecycleCallbacks) obj).onActivityResumed(activity);
                }
            }
            if (this.b < 0) {
                this.b = 0;
            }
            this.c = new WeakReference<>(activity);
            if (this.b == 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onEnterForeground,topActivity:");
                sb2.append(getTopActivity());
                C0HZA.LIZIZ("SysDialogActivityLifecycleObserver", StringBuilderCache.release(sb2));
                e = false;
                f = true;
                setChanged();
                notifyObservers(Boolean.valueOf(e));
            }
            this.b++;
        }
    }
}
