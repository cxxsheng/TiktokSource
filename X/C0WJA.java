package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.bytedance.bdturing.EventReport;
import org.json.JSONException;

/* renamed from: X.0WJA, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WJA implements Application.ActivityLifecycleCallbacks {
    public final Activity a;
    public int b = 1;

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

    public C0WJA(Activity activity) {
        this.a = activity;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        if (activity == this.a) {
            this.b++;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) throws JSONException {
        if (activity == this.a) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                EventReport.LJJIJIL(null);
            }
        }
    }
}
