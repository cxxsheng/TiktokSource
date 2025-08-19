package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HFR, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HFR implements Application.ActivityLifecycleCallbacks {
    public Activity a;
    public C0HFY b;
    public long c;
    public boolean d;
    public C0HFT e;
    public BdpHandler f;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.0HFT, java.lang.Object, java.lang.Runnable] */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Intrinsics.areEqual(activity, this.a) && SystemClock.elapsedRealtime() - this.c < LivePhotoEditExperiments.DEFAULT) {
            ?? r3 = new Runnable() { // from class: X.0HFT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0HFR c0hfr = this.a;
                    c0hfr.e = null;
                    c0hfr.d = true;
                    C0HFY c0hfy = c0hfr.b;
                    if (c0hfy != null) {
                        c0hfy.onShow();
                    }
                }
            };
            this.e = r3;
            BdpHandler bdpHandler = this.f;
            if (bdpHandler != 0) {
                Intrinsics.checkNotNull(r3);
                bdpHandler.postDelayed(r3, 150L);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        C0HFY c0hfy;
        Intrinsics.checkNotNullParameter(activity, "activity");
        C0HFT c0hft = this.e;
        if (c0hft != null) {
            BdpHandler bdpHandler = this.f;
            if (bdpHandler != null) {
                QmiHandler.removeCallbacks2(bdpHandler, c0hft);
                return;
            }
            return;
        }
        if (activity == this.a && this.d && (c0hfy = this.b) != null) {
            c0hfy.onHide();
        }
    }
}
