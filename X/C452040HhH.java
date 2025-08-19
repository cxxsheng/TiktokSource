package X;

import Y.ACListenerS47S0100000_10;
import android.app.Activity;
import android.app.Application;
import android.app.NotificationManager;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0HhH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C452040HhH implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ Application a;
    public final /* synthetic */ ACListenerS47S0100000_10 b;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        C451470HgM.LIZ("IBannerNotification", "onActivityResumed");
        this.a.unregisterActivityLifecycleCallbacks(this);
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HhG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbstractViewOnTouchListenerC452020HhF abstractViewOnTouchListenerC452020HhF = (AbstractViewOnTouchListenerC452020HhF) this.a.b.l0;
                abstractViewOnTouchListenerC452020HhF.getClass();
                try {
                    ((NotificationManager) abstractViewOnTouchListenerC452020HhF.a.getSystemService("notification")).cancel(abstractViewOnTouchListenerC452020HhF.f, abstractViewOnTouchListenerC452020HhF.g);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.no.ban.AbsBannerNotification", "disappearPushNotification", "java/lang/Throwable", ProfileManager.VERSION);
                }
                ((AbstractViewOnTouchListenerC452020HhF) this.a.b.l0).LJJIIJ("", true);
            }
        });
    }

    public C452040HhH(ACListenerS47S0100000_10 aCListenerS47S0100000_10, Application application) {
        this.b = aCListenerS47S0100000_10;
        this.a = application;
    }
}
