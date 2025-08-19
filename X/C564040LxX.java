package X;

import O.O;
import android.app.Activity;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.accessibilityLib_Core.processor.TraverseFromType;
import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.android.accessibilityLib_Impl.base.AccessibilityLibCoreIsolation;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LxX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C564040LxX extends AbstractC564060LxZ {
    public final /* synthetic */ AccessibilityLibCoreIsolation c;

    public C564040LxX(AccessibilityLibCoreIsolation accessibilityLibCoreIsolation) {
        this.c = accessibilityLibCoreIsolation;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onActivityPostStarted(activity);
    }

    @Override // X.AbstractC564060LxZ, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onActivityDestroyed(activity);
        try {
            if (!this.c.LJFF()) {
                return;
            }
            AccessibilityCommonToolExtKt.LJ("onActivityDestroyed ".concat(activity.getClass().getSimpleName()));
            Window window = activity.getWindow();
            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                AccessibilityLibCoreIsolation.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc1.ba.AccessibilityLibCoreIsolation$activityAndFragmentLifecycleCallback$2$1", "onActivityDestroyed", "java/lang/Exception", ProfileManager.VERSION);
            AccessibilityCommonToolExtKt.LJ(O.C("Try exception occur ", e.getMessage()));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostResumed(Activity activity) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onActivityPostResumed(activity);
        AccessibilityLibCoreIsolation accessibilityLibCoreIsolation = this.c;
        try {
            if (!accessibilityLibCoreIsolation.LJFF()) {
                return;
            }
            String simpleName = activity.getClass().getSimpleName();
            AccessibilityCommonToolExtKt.LJ("onActivityPostResumed ".concat(simpleName));
            Window window = activity.getWindow();
            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                accessibilityLibCoreIsolation.LJI(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, TraverseFromType.ActivityPostResumed);
            } else {
                AccessibilityCommonToolExtKt.LJ(O.C("onActivityPostResumed ", simpleName, " window is null"));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc1.ba.AccessibilityLibCoreIsolation$activityAndFragmentLifecycleCallback$2$1", "onActivityPostResumed", "java/lang/Exception", ProfileManager.VERSION);
            AccessibilityCommonToolExtKt.LJ(O.C("Try exception occur ", e.getMessage()));
        }
    }

    @Override // X.AbstractC564060LxZ
    public final void LIZ(Fragment f, FragmentManager fm) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(f, "f");
        try {
            if (!this.c.LJFF()) {
                return;
            }
            AccessibilityCommonToolExtKt.LJ("fragmentViewDestory ".concat(f.getClass().getSimpleName()));
            View view = f.getView();
            if (view == null) {
                return;
            }
            AccessibilityLibCoreIsolation.LJIIIZ(view);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc1.ba.AccessibilityLibCoreIsolation$activityAndFragmentLifecycleCallback$2$1", "fragmentViewDestory", "java/lang/Exception", ProfileManager.VERSION);
            AccessibilityCommonToolExtKt.LJ(O.C("Try exception occur ", e.getMessage()));
        }
    }
}
