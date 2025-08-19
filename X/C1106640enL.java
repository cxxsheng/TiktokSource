package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0enL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1106640enL implements InterfaceC1106670enO {
    public final HashMap<InterfaceC1106700enR, Application.ActivityLifecycleCallbacks> LIZ = new HashMap<>();

    @Override // X.InterfaceC1106670enO
    public final Activity getCurrentActivity() {
        return ActivityStack.getValidTopActivity();
    }

    @Override // X.InterfaceC1106670enO
    public final Activity getMainActivity() {
        return ActivityStack.getMainActivity();
    }

    @Override // X.InterfaceC1106670enO
    public final void LIZJ(InterfaceC1106700enR interfaceC1106700enR) {
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacks;
        Application application;
        if (interfaceC1106700enR != null) {
            HashMap<InterfaceC1106700enR, Application.ActivityLifecycleCallbacks> map = this.LIZ;
            if (map != null && (activityLifecycleCallbacks = map.get(interfaceC1106700enR)) != null) {
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
                    application.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
                }
            }
            HashMap<InterfaceC1106700enR, Application.ActivityLifecycleCallbacks> map2 = this.LIZ;
            if (map2 != null) {
                map2.remove(interfaceC1106700enR);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0enN, com.ss.android.ugc.aweme.utils.ActivityStack$OnAppBackGroundListener] */
    @Override // X.InterfaceC1106670enO
    public final void LIZIZ(LifecycleOwner lifecycleOwner, final C1106880enj onAppBackgroundListener) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(onAppBackgroundListener, "onAppBackgroundListener");
        final ?? r2 = new ActivityStack.OnAppBackGroundListener() { // from class: X.0enN
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
                onAppBackgroundListener.onAppBackground();
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
                onAppBackgroundListener.onAppForeground();
            }
        };
        ActivityStack.addAppBackGroundListener(r2);
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0enM
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                ActivityStack.removeAppBackGroundListener(r2);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0enQ, android.app.Application$ActivityLifecycleCallbacks, java.lang.Object] */
    @Override // X.InterfaceC1106670enO
    public final void LIZ(final LifecycleOwner lifecycleOwner, final InterfaceC1106700enR onActivityChangeListener, InterfaceC1106700enR interfaceC1106700enR) {
        Application application;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(onActivityChangeListener, "onActivityChangeListener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addActivityChangeListener:");
        sb.append(lifecycleOwner.getClass().getSimpleName());
        ALog.i("UGAppImpl", StringBuilderCache.release(sb));
        final ?? r2 = new Application.ActivityLifecycleCallbacks() { // from class: X.0enQ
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

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                onActivityChangeListener.LIZLLL(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                onActivityChangeListener.onPause(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                onActivityChangeListener.onResume(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                onActivityChangeListener.LIZ(activity);
            }
        };
        if (interfaceC1106700enR != null) {
            LIZJ(interfaceC1106700enR);
            HashMap<InterfaceC1106700enR, Application.ActivityLifecycleCallbacks> map = this.LIZ;
            if (map != 0) {
                map.put(interfaceC1106700enR, r2);
            }
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != 0) {
            application.registerActivityLifecycleCallbacks(r2);
        }
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0KH1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                Application application2;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onDestroy:");
                sb2.append(lifecycleOwner.getClass().getSimpleName());
                ALog.i("UGAppImpl", StringBuilderCache.release(sb2));
                Context applicationContext2 = AppContextManager.INSTANCE.getApplicationContext();
                if ((applicationContext2 instanceof Application) && (application2 = (Application) applicationContext2) != null) {
                    application2.unregisterActivityLifecycleCallbacks(r2);
                }
            }
        });
    }
}
