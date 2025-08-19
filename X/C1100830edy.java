package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.ss.android.ecom.pigeon.base.init.impl.PigeonOptions;
import com.ss.android.ecom.pigeon.depend.frontier.IPigeonFrontierDepend;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0edy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100830edy implements Application.ActivityLifecycleCallbacks {
    public static final C1100830edy a = new C1100830edy();
    public static final LinkedList<Activity> b = new LinkedList<>();
    public static Context c;
    public static InterfaceC376380EiX d;
    public static IPigeonFrontierDepend e;
    public static PigeonOptions f;
    public static boolean g;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public final void LIZ() {
        Application application;
        Application application2;
        g = false;
        Context context = c;
        if ((context instanceof Application) && (application2 = (Application) context) != null) {
            application2.unregisterActivityLifecycleCallbacks(this);
        }
        Context context2 = c;
        if ((context2 instanceof Application) && (application = (Application) context2) != null) {
            application.registerActivityLifecycleCallbacks(this);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        b.remove(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        InterfaceC376380EiX interfaceC376380EiX;
        Intrinsics.checkNotNullParameter(activity, "activity");
        LinkedList<Activity> linkedList = b;
        linkedList.remove(activity);
        if (linkedList.isEmpty() && !g && (interfaceC376380EiX = d) != null) {
            interfaceC376380EiX.LIZJ();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        PigeonOptions pigeonOptions;
        Context context;
        IPigeonFrontierDepend iPigeonFrontierDepend;
        Intrinsics.checkNotNullParameter(activity, "activity");
        LinkedList<Activity> linkedList = b;
        if (linkedList.isEmpty() && (pigeonOptions = f) != null && pigeonOptions.LJIIZILJ && !g && (context = c) != null && (iPigeonFrontierDepend = e) != null) {
            iPigeonFrontierDepend.tryConnect(context);
        }
        linkedList.remove(activity);
        linkedList.add(activity);
    }
}
