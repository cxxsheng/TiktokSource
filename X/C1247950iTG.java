package X;

import Y.ARunnableS363S0100000_27;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.helios.sdk.ActivityStack;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0iTG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247950iTG {
    public static final C1247950iTG LJIILIIL = new C1247950iTG();
    public final ActivityStack LIZ = new ActivityStack();
    public final Object LIZIZ = new Object();
    public final AtomicBoolean LIZJ = new AtomicBoolean(true);
    public String LIZLLL = "null";
    public String LJ = "null";
    public int LJFF = 0;
    public final AtomicBoolean LJI = new AtomicBoolean(false);
    public final ARunnableS363S0100000_27 LJII = new ARunnableS363S0100000_27(this, 6);
    public Long LJIIIIZZ = null;
    public final C1247970iTI LJIIIZ = new Application.ActivityLifecycleCallbacks() { // from class: X.0iTI
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(activity);
            sb.append(" onDestroyed");
            C1247770iSy.LJ("Helios-Log-Page-State", StringBuilderCache.release(sb));
            this.a.LIZ.remove(activity);
            this.a.LIZIZ(activity, "onActivityDestroy");
            if (activity instanceof FragmentActivity) {
                ((FragmentActivity) activity).getSupportFragmentManager().unregisterFragmentLifecycleCallbacks(this.a.LJIIL);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(activity);
            sb.append(" onPaused");
            C1247770iSy.LIZLLL("Helios-Log-Page-State", StringBuilderCache.release(sb));
            this.a.LIZ.add(activity, Lifecycle.Event.ON_PAUSE);
            this.a.LIZIZ(activity, "onActivityPause");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(activity);
            sb.append(" onResumed");
            C1247770iSy.LIZLLL("Helios-Log-Page-State", StringBuilderCache.release(sb));
            this.a.LIZ.add(activity, Lifecycle.Event.ON_RESUME);
            this.a.LJI(activity);
            this.a.LIZIZ(activity, "onActivityResume");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(activity);
            sb.append(" onStarted");
            C1247770iSy.LIZLLL("Helios-Log-Page-State", StringBuilderCache.release(sb));
            this.a.LIZ.add(activity, Lifecycle.Event.ON_START);
            this.a.LJI(activity);
            this.a.LIZIZ(activity, "onActivityStart");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(activity);
            sb.append(" onStopped");
            C1247770iSy.LIZLLL("Helios-Log-Page-State", StringBuilderCache.release(sb));
            this.a.LIZ.add(activity, Lifecycle.Event.ON_STOP);
            if (this.a.LJFF == activity.hashCode()) {
                C1247950iTG c1247950iTG = this.a;
                c1247950iTG.LIZLLL = "null";
                c1247950iTG.LJFF = 0;
            }
            this.a.LIZIZ(activity, "onActivityStop");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(activity);
            sb.append(" onSaveInstanceState");
            C1247770iSy.LIZLLL("Helios-Log-Page-State", StringBuilderCache.release(sb));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(activity);
            sb.append(" onCreated");
            C1247770iSy.LJ("Helios-Log-Page-State", StringBuilderCache.release(sb));
            this.a.LIZ.add(activity, Lifecycle.Event.ON_CREATE);
            this.a.LJI(activity);
            this.a.LIZIZ(activity, "onActivityCreate");
            if (activity instanceof FragmentActivity) {
                ((FragmentActivity) activity).getSupportFragmentManager().registerFragmentLifecycleCallbacks(this.a.LJIIL, true);
            }
        }
    };
    public int LJIIJ = 0;
    public final C1247960iTH LJIIJJI = new ByteXGenericLifecycleObserver() { // from class: X.0iTH
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_START) {
                onStarted();
            } else if (event == Lifecycle.Event.ON_STOP) {
                onStopped();
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_START)
        public void onStarted() {
            QmiHandler.removeCallbacks2(HandlerThreadC1247410iSO.LJ(), this.a.LJII);
            this.a.LIZJ.set(true);
            this.a.LJI.set(false);
            this.a.LJIIIIZZ = null;
            C1247770iSy.LJ("Helios-Log-Page-State", "EnterForeground");
            synchronized (this.a.LIZIZ) {
                C1247360iSJ.LIZJ(null, "onAppForeground");
            }
            C1244830iOE.LIZJ();
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
        public void onStopped() {
            this.a.LIZJ.set(false);
            HandlerThreadC1247410iSO.LJ().postDelayed(this.a.LJII, HeliosEnvImpl.get().LJIIL.LJIIIZ());
            this.a.LJIIIIZZ = Long.valueOf(System.currentTimeMillis());
            C1247770iSy.LJ("Helios-Log-Page-State", "EnterBackground");
            synchronized (this.a.LIZIZ) {
                C1247360iSJ.LIZJ(null, "onAppBackground");
            }
        }
    };
    public final C1249280iVP LJIIL = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0iVP
        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
            super.onFragmentDestroyed(fragmentManager, fragment);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fragment);
            sb.append(" onFragmentDestroyed");
            C1247770iSy.LIZ("Helios-Log-Page-State", StringBuilderCache.release(sb));
            this.a.LIZ(fragment, "onFragmentDestroy");
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentPaused(FragmentManager fragmentManager, Fragment fragment) {
            super.onFragmentPaused(fragmentManager, fragment);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fragment);
            sb.append(" onFragmentPaused");
            C1247770iSy.LIZ("Helios-Log-Page-State", StringBuilderCache.release(sb));
            this.a.LIZ(fragment, "onFragmentPause");
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentResumed(FragmentManager fragmentManager, Fragment fragment) {
            super.onFragmentResumed(fragmentManager, fragment);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fragment);
            sb.append(" onFragmentResumed");
            C1247770iSy.LIZ("Helios-Log-Page-State", StringBuilderCache.release(sb));
            this.a.LIZ(fragment, "onFragmentResume");
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentStarted(FragmentManager fragmentManager, Fragment fragment) {
            super.onFragmentStarted(fragmentManager, fragment);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fragment);
            sb.append(" onFragmentStarted");
            C1247770iSy.LIZ("Helios-Log-Page-State", StringBuilderCache.release(sb));
            this.a.LIZ(fragment, "onFragmentStart");
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentStopped(FragmentManager fragmentManager, Fragment fragment) {
            super.onFragmentStopped(fragmentManager, fragment);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fragment);
            sb.append(" onFragmentStopped");
            C1247770iSy.LIZ("Helios-Log-Page-State", StringBuilderCache.release(sb));
            this.a.LIZ(fragment, "onFragmentStop");
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
            super.onFragmentCreated(fragmentManager, fragment, bundle);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fragment);
            sb.append(" onFragmentCreated");
            C1247770iSy.LIZ("Helios-Log-Page-State", StringBuilderCache.release(sb));
            this.a.LIZ(fragment, "onFragmentCreate");
        }
    };

    public final String LIZJ() {
        return this.LIZ.toString();
    }

    public final boolean LJFF() {
        return this.LIZJ.get();
    }

    public final String LIZLLL() {
        if (TextUtils.equals("null", this.LIZLLL)) {
            return this.LJ;
        }
        return this.LIZLLL;
    }

    public final boolean LJ() {
        if (this.LJI.get() && !LJFF()) {
            return true;
        }
        return false;
    }

    public final void LJI(Activity activity) {
        String name = activity.getClass().getName();
        this.LIZLLL = name;
        this.LJFF = activity.hashCode();
        this.LJ = name;
        this.LJIIJ = activity.hashCode();
    }

    public final void LIZ(Fragment fragment, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.LIZIZ) {
            C1247360iSJ.LIZJ(fragment, str);
        }
        C1247660iSn.LIZ(jCurrentTimeMillis, "checkFragmentResource", false);
    }

    public final void LIZIZ(Activity activity, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.LIZIZ) {
            C1247360iSJ.LIZJ(activity.getClass().getName(), str);
        }
        C1247660iSn.LIZ(jCurrentTimeMillis, "checkResource", false);
    }
}
