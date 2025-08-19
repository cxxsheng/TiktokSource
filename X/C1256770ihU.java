package X;

import android.app.Activity;
import android.app.Application;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.DeepLinkHandlerActivity;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.experiment.LiveDeeplinkCostOptExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ihU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1256770ihU extends C1255180iev {
    public WeakReference<Activity> a;
    public volatile boolean b;

    public final void LIZ(String str) {
        Activity activity;
        WeakReference<Activity> weakReference = this.a;
        if (weakReference != null) {
            activity = weakReference.get();
        } else {
            activity = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doFinishDeeplinkActivity() called, deeplinkActivity = ");
        sb.append(activity);
        sb.append(", reason = ");
        sb.append(str);
        CrashlyticsWrapper.log(4, "DeeplinkActivityLifeCycleCallback", StringBuilderCache.release(sb));
        if (activity != null && (activity instanceof DeepLinkHandlerActivity)) {
            if (!this.b) {
                ((DeepLinkHandlerActivity) activity).finish();
            }
            this.a = null;
            Application application = ApplicationHolder.getApplication();
            if (application != null) {
                application.unregisterActivityLifecycleCallbacks(this);
            }
        }
    }

    @Override // X.C1255180iev, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Activity activity2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        WeakReference<Activity> weakReference = this.a;
        if (weakReference != null) {
            activity2 = weakReference.get();
        } else {
            activity2 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityResumed() called with: activity = ");
        sb.append(activity);
        sb.append(", appLinkHandler=");
        sb.append(activity2);
        CrashlyticsWrapper.log(4, "DeeplinkActivityLifeCycleCallback", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(activity, activity2)) {
            if (((Boolean) LiveDeeplinkCostOptExperiment.LIZ.getValue()).booleanValue()) {
                final ViewTreeObserver viewTreeObserver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).getViewTreeObserver();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(viewTreeObserver, new ViewTreeObserver.OnDrawListener() { // from class: X.0ihV
                    public boolean a;

                    @Override // android.view.ViewTreeObserver.OnDrawListener
                    public final void onDraw() {
                        if (this.a) {
                            return;
                        }
                        this.a = true;
                        this.b.LIZ("onDraw");
                        MainThreadExecutor mainThreadExecutor = MainThreadExecutor.INSTANCE;
                        final ViewTreeObserver viewTreeObserver2 = viewTreeObserver;
                        mainThreadExecutor.execute(new Runnable() { // from class: X.0ihW
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (viewTreeObserver2.isAlive()) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(viewTreeObserver2, this);
                                }
                            }
                        });
                    }
                });
            } else {
                LIZ("onResume");
            }
        }
    }
}
