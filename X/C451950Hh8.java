package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Message;
import com.bytedance.common.push.notification.BaseBannerActivity;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Observable;

/* renamed from: X.0Hh8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451950Hh8 extends Observable implements Application.ActivityLifecycleCallbacks {
    public static final C451970HhA f = new C0HBJ<C451950Hh8>() { // from class: X.0HhA
        @Override // X.C0HBJ
        public final C451950Hh8 create(Object[] objArr) {
            return new C451950Hh8();
        }
    };
    public static volatile boolean g = true;
    public boolean a;
    public final RunnableC451960Hh9 b = new Runnable() { // from class: X.0Hh9
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            C451950Hh8 c451950Hh8 = this.a;
            if (c451950Hh8.a) {
                c451950Hh8.a = false;
                C463080Hz5.LIZ("WidgetActivityLifecycleObserver", "sAppAlive = false");
            }
        }
    };
    public int c;
    public final WeakHandler d;
    public final List<Application.ActivityLifecycleCallbacks> e;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    public final Object[] LIZ() {
        Object[] array;
        synchronized (this.e) {
            if (((ArrayList) this.e).size() > 0) {
                array = ((ArrayList) this.e).toArray();
            } else {
                array = null;
            }
        }
        return array;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Hh9] */
    public C451950Hh8() {
        WeakHandler weakHandler = new WeakHandler(new WeakHandler.IHandler() { // from class: X.0HhB
            @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
            public final void handleMsg(Message message) {
            }
        });
        QmiHandler.setName2(weakHandler, "WidgetActivityLifecycleObserver_<init>_sHandler");
        this.d = weakHandler;
        this.e = new ArrayList();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Object[] objArrLIZ = LIZ();
        if (objArrLIZ != null) {
            for (Object obj : objArrLIZ) {
                ((Application.ActivityLifecycleCallbacks) obj).onActivityDestroyed(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityPaused:");
        sb.append(activity.getClass().getName());
        C463080Hz5.LIZ("WidgetActivityLifecycleObserver", StringBuilderCache.release(sb));
        if (this.a) {
            this.d.postDelayed(this.b, 30000L);
        }
        Object[] objArrLIZ = LIZ();
        if (objArrLIZ != null) {
            for (Object obj : objArrLIZ) {
                ((Application.ActivityLifecycleCallbacks) obj).onActivityPaused(activity);
            }
        }
        int i = this.c - 1;
        this.c = i;
        if (i <= 0) {
            C463080Hz5.LIZ("WidgetActivityLifecycleObserver", "onEnterBackground");
            g = true;
            C0HBG.LIZ().LIZIZ();
            setChanged();
            notifyObservers(Boolean.valueOf(g));
        }
        if (this.c < 0) {
            this.c = 0;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        if (C463080Hz5.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onActivityResumed:");
            sb.append(activity.getClass().getName());
            C463080Hz5.LIZ("WidgetActivityLifecycleObserver", StringBuilderCache.release(sb));
        }
        Object[] objArrLIZ = LIZ();
        if (objArrLIZ != null) {
            for (Object obj : objArrLIZ) {
                ((Application.ActivityLifecycleCallbacks) obj).onActivityResumed(activity);
            }
        }
        if (activity instanceof BaseBannerActivity) {
            C463080Hz5.LIZ("WidgetActivityLifecycleObserver", "on banner ActivityStarted,ignore");
            return;
        }
        new WeakReference(activity);
        if (this.c < 0) {
            this.c = 0;
        }
        if (this.c == 0) {
            C463080Hz5.LIZ("WidgetActivityLifecycleObserver", "onEnterForeground");
            g = false;
            C0HBG.LIZ().LIZJ();
            setChanged();
            notifyObservers(Boolean.valueOf(g));
        }
        this.c++;
        if (!this.a) {
            this.a = true;
            C463080Hz5.LIZ("WidgetActivityLifecycleObserver", "onResume sAppAlive = true");
        }
        QmiHandler.removeCallbacks2(this.d, this.b);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Object[] objArrLIZ = LIZ();
        if (objArrLIZ != null) {
            for (Object obj : objArrLIZ) {
                ((Application.ActivityLifecycleCallbacks) obj).onActivityCreated(activity, bundle);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Object[] objArrLIZ = LIZ();
        if (objArrLIZ != null) {
            for (Object obj : objArrLIZ) {
                ((Application.ActivityLifecycleCallbacks) obj).onActivitySaveInstanceState(activity, bundle);
            }
        }
    }
}
