package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.utils.ApplicationUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.15jq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20645915jq {
    public FragmentActivity a;

    public void LIZLLL(Bundle bundle) {
        throw null;
    }

    public void LJ() {
        throw null;
    }

    public void LJFF() {
    }

    public void LJI(Bundle bundle) {
    }

    public void LJII() {
    }

    public final Intent LIZ() {
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity != null) {
            return fragmentActivity.getIntent();
        }
        return null;
    }

    public final FragmentManager LIZIZ() {
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity != null) {
            return fragmentActivity.getSupportFragmentManager();
        }
        return null;
    }

    public final boolean LIZJ(Activity activity) {
        return Intrinsics.areEqual(activity, this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, android.app.Application] */
    public C20645915jq(FragmentActivity fragmentActivity) {
        Object objCreateFailure;
        this.a = fragmentActivity;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            Context applicationContext = HostServiceUtilsKt.LJJII().getApplicationContext();
            if (applicationContext instanceof Application) {
                objCreateFailure = (Application) applicationContext;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.biz.pag.AbsLifeActivityProxy", "registerActivityLifecycle", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        T t2 = Result.m1872isFailureimpl(objCreateFailure) ? 0 : objCreateFailure;
        objectRef.element = t2;
        if (t2 == 0) {
            objectRef.element = ApplicationUtil.LIZ();
        }
        ((Application) objectRef.element).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.15jr
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (this.a.LIZJ(activity)) {
                    this.a.LJFF();
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (this.a.LIZJ(activity)) {
                    this.a.LJII();
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (this.a.LIZJ(activity)) {
                    this.a.getClass();
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (this.a.LIZJ(activity)) {
                    this.a.getClass();
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (this.a.LIZJ(activity)) {
                    this.a.LJ();
                    objectRef.element.unregisterActivityLifecycleCallbacks(this);
                    this.a.a = null;
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (this.a.LIZJ(activity)) {
                    this.a.LIZLLL(bundle);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPreCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (this.a.LIZJ(activity)) {
                    this.a.LJI(bundle);
                }
            }
        });
    }
}
