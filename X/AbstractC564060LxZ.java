package X;

import O.O;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.accessibilityLib_Core.processor.TraverseFromType;
import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.android.accessibilityLib_Impl.base.AccessibilityLibCoreIsolation;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LxZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC564060LxZ implements Application.ActivityLifecycleCallbacks {
    public final Map<String, Boolean> a = new LinkedHashMap();
    public final C564050LxY b = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0LxY
        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentDestroyed(FragmentManager fm, Fragment f) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            super.onFragmentDestroyed(fm, f);
            AbstractC564060LxZ abstractC564060LxZ = this.a;
            try {
                AccessibilityCommonToolExtKt.LJ(O.C("onFragmentDestory, fragment name = ", f.getClass().getCanonicalName()));
                abstractC564060LxZ.LIZ(f, fm);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.acc.h.AbstractActivityLifecycleCallback$fragmentLifecycleCallbacks$1", "onFragmentDestroyed", "java/lang/Exception", ProfileManager.VERSION);
                AccessibilityCommonToolExtKt.LJ(O.C("Try exception occur ", e.getMessage()));
            }
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle bundle) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            Intrinsics.checkNotNullParameter(v, "v");
            super.onFragmentViewCreated(fm, f, v, bundle);
            AccessibilityCommonToolExtKt.LJ("AbstractActivityLifecycleCallbacks onFragmentViewCreated");
            AccessibilityLibCoreIsolation accessibilityLibCoreIsolation = ((C564040LxX) this.a).c;
            try {
                if (accessibilityLibCoreIsolation.LJFF()) {
                    AccessibilityCommonToolExtKt.LJ("onFragmentViewCreated ".concat(f.getClass().getSimpleName()));
                    accessibilityLibCoreIsolation.LJI(v, TraverseFromType.FragmentCreated);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.acc1.ba.AccessibilityLibCoreIsolation$activityAndFragmentLifecycleCallback$2$1", "fragmentViewCreate", "java/lang/Exception", ProfileManager.VERSION);
                AccessibilityCommonToolExtKt.LJ(O.C("Try exception occur ", e.getMessage()));
            }
        }
    };

    public abstract void LIZ(Fragment fragment, FragmentManager fragmentManager);

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        AccessibilityCommonToolExtKt.LJ("AbstractActivityLifecycleCallbacks onActivityPaused");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        AccessibilityCommonToolExtKt.LJ("AbstractActivityLifecycleCallbacks onActivityStarted");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        AccessibilityCommonToolExtKt.LJ("AbstractActivityLifecycleCallbacks onActivityStopped");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        AccessibilityCommonToolExtKt.LJ("AbstractActivityLifecycleCallbacks onActivityDestroyed");
        if (activity instanceof FragmentActivity) {
            ((FragmentActivity) activity).getSupportFragmentManager().unregisterFragmentLifecycleCallbacks(this.b);
        } else {
            AccessibilityCommonToolExtKt.LJ("AbstractActivityLifecycleCallbacks onActivityDestroyed not FragmentActivity");
        }
    }

    public final void LIZIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        AccessibilityCommonToolExtKt.LJ("registerFragmentLifecycleCallback");
        if (activity instanceof FragmentActivity) {
            ((FragmentActivity) activity).getSupportFragmentManager().registerFragmentLifecycleCallbacks(this.b, true);
            String canonicalName = activity.getClass().getCanonicalName();
            if (canonicalName != null) {
                this.a.put(canonicalName, Boolean.TRUE);
                return;
            }
            return;
        }
        AccessibilityCommonToolExtKt.LJ("AbstractActivityLifecycleCallbacks onActivityCreated not FragmentActivity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        AccessibilityCommonToolExtKt.LJ("AbstractActivityLifecycleCallbacks onActivityResumed");
        if (activity instanceof FragmentActivity) {
            String canonicalName = activity.getClass().getCanonicalName();
            if (canonicalName == null || Intrinsics.areEqual(((LinkedHashMap) this.a).get(canonicalName), Boolean.TRUE)) {
                return;
            }
            LIZIZ(activity);
            return;
        }
        AccessibilityCommonToolExtKt.LJ("AbstractActivityLifecycleCallbacks onActivityCreated not FragmentActivity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        AccessibilityCommonToolExtKt.LJ("AbstractActivityLifecycleCallbacks onActivityCreated");
        LIZIZ(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle p1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(p1, "p1");
        AccessibilityCommonToolExtKt.LJ("AbstractActivityLifecycleCallbacks onActivitySaveInstanceState");
    }
}
