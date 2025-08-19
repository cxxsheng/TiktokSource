package X;

import Y.ARunnableS160S0200000_27;
import Y.ARunnableS363S0100000_27;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.jarvis.experiencemap.constant.impl.sense.vision.Vision;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0ioz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1261420ioz implements Application.ActivityLifecycleCallbacks {
    public static volatile C1261420ioz e;
    public int b;
    public int c;
    public final C1261600ipH d = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0ipH
        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentPaused(FragmentManager fragmentManager, Fragment fragment) {
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentViewCreated(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle) {
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentViewDestroyed(FragmentManager fragmentManager, Fragment fragment) {
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
            C1261620ipJ c1261620ipJ = C1261610ipI.LIZ;
            c1261620ipJ.getClass();
            if (C1261570ipE.LIZIZ() && fragment != null) {
                ((ConcurrentHashMap) c1261620ipJ.LIZ).remove(Integer.valueOf(fragment.hashCode()));
            }
            if (!(fragment instanceof DialogFragment) && C1261570ipE.LIZIZ() && C1261510ip8.LIZLLL) {
                C440490H8y.LIZJ().post(new ARunnableS363S0100000_27(new WeakReference(fragment), 99));
            }
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
            if (!(fragment instanceof DialogFragment) && C1261570ipE.LIZIZ() && C1261510ip8.LIZLLL) {
                C440490H8y.LIZJ().post(new ARunnableS160S0200000_27(new WeakReference(fragment), 37));
            }
        }
    };
    public WeakReference<Activity> a = new WeakReference<>(null);

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public static C1261420ioz LIZ() {
        if (e == null) {
            synchronized (C1261420ioz.class) {
                if (e == null) {
                    e = new C1261420ioz();
                }
            }
        }
        return e;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        this.a = new WeakReference<>(null);
        if (C1261570ipE.LIZIZ()) {
            C1261230iog.LIZ();
            new WeakReference(activity);
            C1261430ip0.LIZ.LIZ(activity, false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        this.a = new WeakReference<>(activity);
        if (C1261570ipE.LIZIZ()) {
            C1261230iog.LIZ();
            C1261430ip0.LIZ.LIZ(activity, true);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (C1261570ipE.LIZIZ()) {
            C1261230iog.LIZ();
            if (C1261570ipE.LIZIZ() && C1261510ip8.LIZLLL) {
                C440490H8y.LIZJ().post(new ARunnableS363S0100000_27(new WeakReference(activity), 98));
            }
            if (activity instanceof FragmentActivity) {
                ((FragmentActivity) activity).getSupportFragmentManager().unregisterFragmentLifecycleCallbacks(this.d);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (C1261570ipE.LIZIZ()) {
            C1261230iog.LIZ();
            if (this.b <= 0) {
                C1261400iox.LIZ(Vision.APP.getGroupId(), true);
            }
            int i = this.c;
            if (i < 0) {
                this.c = i + 1;
            } else {
                this.b++;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        if (C1261570ipE.LIZIZ()) {
            C1261230iog.LIZ();
            if (activity.isChangingConfigurations()) {
                this.c--;
                return;
            }
            int i = this.b - 1;
            this.b = i;
            if (i > 0) {
                return;
            }
            C1261400iox.LIZ(Vision.APP.getGroupId(), false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        if (C1261570ipE.LIZIZ()) {
            C1261230iog.LIZ();
            if (C1261570ipE.LIZIZ() && C1261510ip8.LIZLLL) {
                C440490H8y.LIZJ().post(new ARunnableS160S0200000_27(new WeakReference(activity), 36));
            }
            if (activity instanceof FragmentActivity) {
                ((FragmentActivity) activity).getSupportFragmentManager().registerFragmentLifecycleCallbacks(this.d, true);
            }
        }
    }
}
