package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.ss.android.ugc.quota.BDNetworkTagManager;

/* renamed from: X.1IEP, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IEP implements C1IES {
    public int LIZ;
    public boolean LIZIZ;
    public boolean LIZJ = true;
    public int LIZLLL = -999;

    @Override // X.C1IES
    public final int LIZ() {
        return this.LIZLLL;
    }

    public C1IEP(Application application) {
        if (application == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.1IEO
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
            public final void onActivityStopped(Activity activity) {
                this.a.getClass();
                C1IEP c1iep = this.a;
                int i = c1iep.LIZ - 1;
                c1iep.LIZ = i;
                if (i == 0) {
                    c1iep.LIZIZ = true;
                }
                c1iep.getClass();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                this.a.getClass();
                C1IEP c1iep = this.a;
                int i = c1iep.LIZ + 1;
                c1iep.LIZ = i;
                if (i == 1) {
                    if (c1iep.LIZIZ && c1iep.LIZLLL != 2) {
                        c1iep.LIZLLL = 2;
                        BDNetworkTagManager.getInstance().LIZIZ(2);
                    }
                    this.a.LIZIZ = false;
                }
                this.a.getClass();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                int i;
                if (bundle != null) {
                    i = 1;
                } else {
                    i = 0;
                }
                C1IEP c1iep = this.a;
                if (c1iep.LIZJ) {
                    c1iep.LIZJ = false;
                    if (c1iep.LIZLLL != i) {
                        c1iep.LIZLLL = i;
                        BDNetworkTagManager.getInstance().LIZIZ(i);
                    }
                }
            }
        });
    }
}
