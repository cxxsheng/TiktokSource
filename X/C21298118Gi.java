package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.18Gi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21298118Gi implements Application.ActivityLifecycleCallbacks {
    public static int b;
    public ArrayList<InterfaceC21298218Gj> a;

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
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (b == 0) {
            LIZ(false);
        }
        b++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        int i = b - 1;
        b = i;
        if (i == 0) {
            LIZ(true);
        }
        if (b < 0) {
            b = 0;
        }
    }

    public final void LIZ(boolean z) {
        ArrayList<InterfaceC21298218Gj> arrayList = this.a;
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<InterfaceC21298218Gj> it = this.a.iterator();
            while (it.hasNext()) {
                InterfaceC21298218Gj next = it.next();
                if (next != null) {
                    if (z) {
                        next.LIZIZ();
                    } else {
                        next.LIZ();
                    }
                }
            }
        }
    }
}
