package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IVb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2388441IVb implements InterfaceC1269100j1N {
    public boolean a;
    public final InterfaceC2388451IVc b;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        InterfaceC2388451IVc interfaceC2388451IVc = this.b;
        if (interfaceC2388451IVc != null) {
            interfaceC2388451IVc.LIZIZ(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        InterfaceC2388451IVc interfaceC2388451IVc = this.b;
        if (interfaceC2388451IVc != null) {
            interfaceC2388451IVc.onPause(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        InterfaceC2388451IVc interfaceC2388451IVc = this.b;
        if (interfaceC2388451IVc != null) {
            interfaceC2388451IVc.onResume(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        InterfaceC2388451IVc interfaceC2388451IVc = this.b;
        if (interfaceC2388451IVc != null) {
            interfaceC2388451IVc.onStart(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        InterfaceC2388451IVc interfaceC2388451IVc;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.a && (interfaceC2388451IVc = this.b) != null) {
            interfaceC2388451IVc.LIZLLL(activity);
        }
        InterfaceC2388451IVc interfaceC2388451IVc2 = this.b;
        if (interfaceC2388451IVc2 != null) {
            interfaceC2388451IVc2.onStop(activity);
        }
    }

    public C2388441IVb(Context context, InterfaceC2388451IVc interfaceC2388451IVc) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = interfaceC2388451IVc;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        InterfaceC2388451IVc interfaceC2388451IVc = this.b;
        if (interfaceC2388451IVc != null) {
            interfaceC2388451IVc.LIZ(activity);
        }
    }

    @Override // X.InterfaceC1269100j1N
    public final void LJ(boolean z, boolean z2) {
        this.a = z;
        if (!z2) {
            if (!z) {
                InterfaceC2388451IVc interfaceC2388451IVc = this.b;
                if (interfaceC2388451IVc != null) {
                    interfaceC2388451IVc.LIZJ();
                    return;
                }
                return;
            }
            InterfaceC2388451IVc interfaceC2388451IVc2 = this.b;
            if (interfaceC2388451IVc2 == null) {
                return;
            }
            interfaceC2388451IVc2.LIZLLL(null);
        }
    }
}
