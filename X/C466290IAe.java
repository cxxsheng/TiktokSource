package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* renamed from: X.0IAe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C466290IAe implements Application.ActivityLifecycleCallbacks, InterfaceC466560IBf {
    public int a;
    public boolean b;
    public boolean c;
    public InterfaceC466600IBj d;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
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
    public final void onActivityPaused(Activity activity) {
        int i = this.a - 1;
        this.a = i;
        if (i <= 0) {
            this.b = false;
            if (i < 0) {
                this.a = 0;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        if (this.a < 0) {
            this.a = 0;
        }
        int i = this.a;
        if (i == 0) {
            this.b = true;
        }
        this.a = i + 1;
        this.c = true;
        InterfaceC466600IBj interfaceC466600IBj = this.d;
        if (interfaceC466600IBj != null) {
            C0IBC c0ibc = (C0IBC) interfaceC466600IBj;
            ((C466290IAe) c0ibc.LIZIZ.d).d = null;
            C0I9Q.LIZ("dispatcher#active onResume");
            C442550HGw.LJ(c0ibc.LIZ, c0ibc.LIZIZ.a.LIZ());
        }
    }
}
