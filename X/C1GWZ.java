package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GWZ, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GWZ implements Application.ActivityLifecycleCallbacks {
    public static final C1GWZ a = new C1GWZ();
    public static final C1GWX b = new C1GWX();
    public static final List<AbstractC2337731GWa> c;

    static {
        ArrayList arrayList = new ArrayList();
        c = arrayList;
        arrayList.add(new AbstractC2337731GWa() { // from class: X.1GWY
            public int a;
            public final C1GWX b;

            {
                C1GWZ.a.getClass();
                this.b = C1GWZ.b;
            }

            @Override // X.AbstractC2337731GWa, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                boolean z = true;
                int i = this.a + 1;
                this.a = i;
                if (i > 0) {
                    C1GWX c1gwx = this.b;
                    c1gwx.getClass();
                    try {
                        Iterator it = ((ArrayList) c1gwx.LIZ).iterator();
                        while (it.hasNext()) {
                            InterfaceC2337761GWd interfaceC2337761GWd = (InterfaceC2337761GWd) it.next();
                            activity.getApplicationContext();
                            interfaceC2337761GWd.LIZ();
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.mon1.lif.for14", "noappfor11", "java/lang/Throwable", ProfileManager.VERSION);
                        ExceptionUtil.handleException(th);
                    }
                }
                C1GWX c1gwx2 = this.b;
                if (this.a > 0) {
                    z = false;
                }
                c1gwx2.LIZJ = z;
            }

            @Override // X.AbstractC2337731GWa, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                int i = this.a - 1;
                this.a = i;
                boolean z = true;
                if (i <= 0) {
                    C1GWX c1gwx = this.b;
                    c1gwx.getClass();
                    try {
                        Iterator it = ((ArrayList) c1gwx.LIZIZ).iterator();
                        while (it.hasNext()) {
                            InterfaceC2337751GWc interfaceC2337751GWc = (InterfaceC2337751GWc) it.next();
                            activity.getApplicationContext();
                            interfaceC2337751GWc.LIZ();
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.mon1.lif.for14", "noappbac6", "java/lang/Throwable", ProfileManager.VERSION);
                        ExceptionUtil.handleException(th);
                    }
                }
                C1GWX c1gwx2 = this.b;
                if (this.a > 0) {
                    z = false;
                }
                c1gwx2.LIZJ = z;
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Iterator it = ((ArrayList) c).iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Iterator it = ((ArrayList) c).iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Iterator it = ((ArrayList) c).iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Iterator it = ((ArrayList) c).iterator();
        while (it.hasNext()) {
            ((AbstractC2337731GWa) it.next()).onActivityStarted(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Iterator it = ((ArrayList) c).iterator();
        while (it.hasNext()) {
            ((AbstractC2337731GWa) it.next()).onActivityStopped(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Iterator it = ((ArrayList) c).iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
        Iterator it = ((ArrayList) c).iterator();
        while (it.hasNext()) {
            ((AbstractC2337731GWa) it.next()).onActivitySaveInstanceState(activity, outState);
        }
    }
}
