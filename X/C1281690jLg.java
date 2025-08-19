package X;

import Y.AConsumerS114S0100000_27;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;

/* renamed from: X.0jLg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281690jLg {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            return currentActivity.getClass().getName();
        }
        return "";
    }

    public static void LIZIZ(final InterfaceC1281710jLi interfaceC1281710jLi, boolean z) {
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        appMonitor.getAppEnterBackgroundOb().subscribe(new AConsumerS114S0100000_27(interfaceC1281710jLi, 73));
        if (z) {
            appMonitor.getActivityCreatedOb().subscribe(new AConsumerS114S0100000_27(interfaceC1281710jLi, 79));
            appMonitor.getActivityStartedOb().subscribe(new AConsumerS114S0100000_27(interfaceC1281710jLi, 74));
            appMonitor.getActivityResumedOb().subscribe(new AConsumerS114S0100000_27(interfaceC1281710jLi, 75));
            appMonitor.getActivityPausedOb().subscribe(new AConsumerS114S0100000_27(interfaceC1281710jLi, 76));
            appMonitor.getActivityStoppedOb().subscribe(new AConsumerS114S0100000_27(interfaceC1281710jLi, 77));
            appMonitor.getActivityDestoryedOb().subscribe(new AConsumerS114S0100000_27(interfaceC1281710jLi, 78));
            return;
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (!(applicationContext instanceof Application)) {
            applicationContext = null;
        }
        Application application = (Application) applicationContext;
        if (application == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0jLh
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                interfaceC1281710jLi.onDestroy(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                interfaceC1281710jLi.onPause(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                interfaceC1281710jLi.onResume(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                interfaceC1281710jLi.onStart(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                interfaceC1281710jLi.onStop(activity);
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                interfaceC1281710jLi.LIZ(activity);
            }
        });
    }
}
