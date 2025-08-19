package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Method;

/* renamed from: X.0WFR, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WFR implements Application.ActivityLifecycleCallbacks {
    public Object a;
    public Activity b;
    public final int c;
    public boolean d;
    public boolean e;
    public boolean f;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (this.b == activity) {
            this.d = true;
        }
    }

    public C0WFR(Activity activity) {
        this.b = activity;
        this.c = activity.hashCode();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (this.b == activity) {
            this.b = null;
            this.e = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (this.e && !this.f && !this.d) {
            Object obj = this.a;
            int i = this.c;
            try {
                final Object obj2 = C0WFQ.LIZJ.get(activity);
                if (obj2 == obj && activity.hashCode() == i) {
                    final Object obj3 = C0WFQ.LIZIZ.get(activity);
                    AsyncStackHandler.postAtFrontOfQueue(C0WFQ.LJI, new Runnable() { // from class: X.0W7X
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                Method method = C0WFQ.LIZLLL;
                                if (method != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj3, new Object[]{obj2, Boolean.FALSE, "AppCompat recreation"});
                                } else {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C0WFQ.LJ, obj3, new Object[]{obj2, Boolean.FALSE});
                                }
                            } catch (RuntimeException e) {
                                if (e.getClass() == RuntimeException.class && e.getMessage() != null && e.getMessage().startsWith("Unable to stop")) {
                                    throw e;
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    });
                    this.f = true;
                    this.a = null;
                }
            } catch (Throwable unused) {
            }
        }
    }
}
