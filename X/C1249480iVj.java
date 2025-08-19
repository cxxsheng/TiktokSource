package X;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.os.Bundle;
import com.bytedance.timon.log.TMLogCollector;
import com.bytedance.timon.log.codec_v2.PageTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iVj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249480iVj implements Application.ActivityLifecycleCallbacks {
    public static String a;
    public static TMLogCollector b;
    public static final C1249480iVj c = new C1249480iVj();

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
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        TMLogCollector tMLogCollector;
        ComponentName componentName = activity.getComponentName();
        Intrinsics.checkExpressionValueIsNotNull(componentName, "activity.componentName");
        String pageName = componentName.getShortClassName();
        if ((!Intrinsics.areEqual(pageName, a)) && (tMLogCollector = b) != null) {
            Intrinsics.checkExpressionValueIsNotNull(pageName, "pageName");
            tMLogCollector.LJ(pageName, PageTrace.Lifecycle.onResume, System.currentTimeMillis());
        }
        a = pageName;
    }
}
