package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.073X, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C073X implements InterfaceC1269100j1N {
    public boolean a;
    public final C073Y b;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C073Y c073y = this.b;
        if (c073y != null) {
            c073y.LIZIZ(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C073Y c073y = this.b;
        if (c073y != null) {
            c073y.onPause(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C073Y c073y = this.b;
        if (c073y != null) {
            c073y.onResume(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C073Y c073y = this.b;
        if (c073y != null) {
            c073y.onStart(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C073Y c073y = this.b;
        if (c073y != null) {
            c073y.onStop(activity);
        }
    }

    public C073X(Context context, C073R c073r) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = c073r;
    }

    @Override // X.InterfaceC1269100j1N
    public final void LJ(boolean z, boolean z2) {
        C073Y c073y;
        this.a = z;
        if (z && !z2 && (c073y = this.b) != null) {
            c073y.LIZJ();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C073Y c073y = this.b;
        if (c073y != null) {
            c073y.LIZ(activity);
        }
    }
}
