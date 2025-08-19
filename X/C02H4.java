package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.02H4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02H4 implements InterfaceC833580WgD, Application.ActivityLifecycleCallbacks {
    public int d;
    public boolean a = true;
    public final CopyOnWriteArrayList<Function1<Boolean, Unit>> c = new CopyOnWriteArrayList<>();
    public long b = 0;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // X.InterfaceC833580WgD
    public final long LIZIZ() {
        return this.b;
    }

    @Override // X.InterfaceC833580WgD
    public final boolean isAppBackground() {
        return this.a;
    }

    @Override // X.InterfaceC833580WgD
    public final void LIZ(Function1<? super Boolean, Unit> function1) {
        this.c.add(function1);
    }

    public C02H4(Application application) {
        application.registerActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (this.d == 0 && !this.a) {
            this.a = true;
            this.b = SystemClock.elapsedRealtime();
            Iterator<Function1<Boolean, Unit>> it = this.c.iterator();
            while (it.hasNext()) {
                it.next().invoke(Boolean.TRUE);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("切到后台 isAppBackground:");
            sb.append(this.a);
            sb.append(',');
            sb.append("appEnterBackgroundTime:");
            sb.append(this.b);
            C1243720iMR.LIZ("AppBackgroundReferee", StringBuilderCache.release(sb));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        int i = this.d + 1;
        this.d = i;
        if (i == 1 && this.a) {
            this.a = false;
            this.b = 0L;
            Iterator<Function1<Boolean, Unit>> it = this.c.iterator();
            while (it.hasNext()) {
                it.next().invoke(Boolean.FALSE);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("切到前台 isAppBackground:");
            sb.append(this.a);
            sb.append(',');
            sb.append("appEnterBackgroundTime:");
            sb.append(this.b);
            C1243720iMR.LIZ("AppBackgroundReferee", StringBuilderCache.release(sb));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        int i = this.d - 1;
        this.d = i;
        if (i == 0) {
            this.a = true;
            this.b = SystemClock.elapsedRealtime();
            Iterator<Function1<Boolean, Unit>> it = this.c.iterator();
            while (it.hasNext()) {
                it.next().invoke(Boolean.TRUE);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("切到后台 isAppBackground:");
            sb.append(this.a);
            sb.append(',');
            sb.append("appEnterBackgroundTime:");
            sb.append(this.b);
            C1243720iMR.LIZ("AppBackgroundReferee", StringBuilderCache.release(sb));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        if (this.d == 0 && this.a) {
            this.a = false;
            this.b = 0L;
            Iterator<Function1<Boolean, Unit>> it = this.c.iterator();
            while (it.hasNext()) {
                it.next().invoke(Boolean.FALSE);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("切到前台 isAppBackground:");
            sb.append(this.a);
            sb.append(',');
            sb.append("appEnterBackgroundTime:");
            sb.append(this.b);
            C1243720iMR.LIZ("AppBackgroundReferee", StringBuilderCache.release(sb));
        }
    }
}
