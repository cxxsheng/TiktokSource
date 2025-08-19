package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0Hs6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458750Hs6 implements Application.ActivityLifecycleCallbacks {
    public static C458750Hs6 b;
    public static final List<InterfaceC458770Hs8> c = new ArrayList();
    public int a;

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

    public static C458750Hs6 LIZ() {
        if (b == null) {
            synchronized (C458750Hs6.class) {
                if (b == null) {
                    b = new C458750Hs6();
                }
            }
        }
        return b;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        this.a++;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        List<InterfaceC458770Hs8> list;
        int i = this.a - 1;
        this.a = i;
        if (i == 0 && (list = c) != null) {
            ArrayList arrayList = (ArrayList) list;
            if (arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    InterfaceC458770Hs8 interfaceC458770Hs8 = (InterfaceC458770Hs8) it.next();
                    if (interfaceC458770Hs8 != null) {
                        interfaceC458770Hs8.onBackground();
                    }
                }
            }
        }
    }
}
