package X;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ab.InitSplashAdTaskOpt;
import com.ss.android.ugc.aweme.miniapp_api.listener.out.MicroAppLifeCycleListener;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jHO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1279030jHO {
    public static final /* synthetic */ int LJIILJJIL = 0;
    public int LIZ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public WeakReference<Activity> LJII;
    public WeakReference<Activity> LJIIIIZZ;
    public WeakReference<ViewGroup> LJIIIZ;
    public WeakReference<Fragment> LJIIJ;
    public long LJIIL;
    public boolean LJIILIIL;
    public boolean LIZIZ = true;
    public boolean LIZJ = true;
    public boolean LJI = true;
    public final C1256580ihB LJIIJJI = new C1256580ihB();

    public final Fragment LIZIZ() {
        WeakReference<Fragment> weakReference = this.LJIIJ;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public C1279030jHO() {
        if (!((Boolean) InitSplashAdTaskOpt.LIZ.getValue()).booleanValue()) {
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0igT
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    this.a.getClass();
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    this.a.LIZJ(activity);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    this.a.LIZLLL(activity);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    this.a.LJ(activity);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    C1279030jHO c1279030jHO = this.a;
                    c1279030jHO.getClass();
                    c1279030jHO.LJIIJJI.LIZ(activity, "pause");
                    if (activity instanceof AppMonitor.IHomeActivity) {
                        c1279030jHO.LJ = false;
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(outState, "outState");
                    this.a.getClass();
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    C1279030jHO c1279030jHO = this.a;
                    c1279030jHO.getClass();
                    c1279030jHO.LJIIJJI.LIZ(activity, "create");
                }
            });
        }
        MiniAppServiceProxy.inst().setMicroAppLifeCycleListener(new MicroAppLifeCycleListener() { // from class: X.0jHP
            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.out.MicroAppLifeCycleListener
            public final void openMicroApp() {
            }

            @Override // com.ss.android.ugc.aweme.miniapp_api.listener.out.MicroAppLifeCycleListener
            public final void closeMicroApp() {
                this.LIZ.LJIIL = System.currentTimeMillis();
            }
        });
    }

    public final WeakReference<ViewGroup> LIZ() {
        Activity activity;
        WeakReference<ViewGroup> weakReference = this.LJIIIZ;
        View viewFindViewById = null;
        if (weakReference == null || weakReference.get() == null) {
            WeakReference<Activity> weakReference2 = this.LJIIIIZZ;
            if (weakReference2 != null && (activity = weakReference2.get()) != null) {
                viewFindViewById = activity.findViewById(R.id.content);
            }
            this.LJIIIZ = new WeakReference<>(viewFindViewById);
        }
        return this.LJIIIZ;
    }

    public final void LJI(Activity activity) {
        WeakReference<Activity> weakReference;
        if (activity == null) {
            weakReference = null;
            this.LJIIIZ = null;
        } else {
            weakReference = new WeakReference<>(activity);
        }
        this.LJIIIIZZ = weakReference;
    }

    public final void LIZJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LJIIJJI.LIZ(activity, "resume");
        SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityResumed: is main: ");
        sb.append(activity.getClass().getSimpleName());
        splashAdLogger.i("AppLifecycleHelper", StringBuilderCache.release(sb));
        if (activity instanceof AppMonitor.IHomeActivity) {
            this.LJ = true;
        }
    }

    public final void LJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LJIIJJI.LIZ(activity, "stop");
        this.LJII = null;
        int i = this.LIZ - 1;
        this.LIZ = i;
        if (i == 0) {
            this.LJIIJJI.LIZIZ("BB");
            this.LIZJ = true;
            LJFF(activity);
        }
    }

    public final void LIZLLL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LJIIJJI.LIZ(activity, "start");
        this.LJII = new WeakReference<>(activity);
        int i = this.LIZ + 1;
        this.LIZ = i;
        if (i == 1) {
            this.LJIIJJI.LIZIZ("FF");
            this.LIZJ = false;
            SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onActivityStarted: is main: ");
            sb.append(activity instanceof AppMonitor.IHomeActivity);
            splashAdLogger.i("AppLifecycleHelper", StringBuilderCache.release(sb));
            LJFF(activity);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(android.app.Activity r14) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1279030jHO.LJFF(android.app.Activity):void");
    }
}
