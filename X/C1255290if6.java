package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.Window;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0if6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255290if6 implements Application.ActivityLifecycleCallbacks {
    public static Window b;
    public final String a = "com.ss.android.ugc.aweme.main.MainActivity";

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
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        if (this.a.length() > 0) {
            if (!this.a.equals(activity.getClass().getName())) {
                String str = this.a;
                String name = activity.getClass().getName();
                Intrinsics.checkExpressionValueIsNotNull(name, "activity.javaClass.name");
                if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) name, false, 2, (Object) null)) {
                    String name2 = activity.getClass().getName();
                    Intrinsics.checkExpressionValueIsNotNull(name2, "activity.javaClass.name");
                    if (!StringsKt__StringsKt.contains$default((CharSequence) name2, (CharSequence) this.a, false, 2, (Object) null)) {
                        return;
                    }
                }
            }
            b = activity.getWindow();
        }
    }
}
