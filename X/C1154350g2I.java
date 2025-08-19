package X;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0g2I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1154350g2I extends C1154370g2K {
    public WeakReference<InterfaceC1154320g2F> a;

    @Override // X.C1154370g2K, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        if (!(activity instanceof InterfaceC1154390g2M) && !LIZ(activity)) {
            return;
        }
        LIZIZ(true);
    }

    public final boolean LIZ(Activity activity) {
        if ((activity instanceof AbsBulletContainerActivity) && Intrinsics.areEqual(((AbsBulletContainerActivity) activity).getBid(), C1155410g40.b.getBid())) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(boolean z) {
        String str;
        C1160410gC4.LIZJ("PageStatusDetector", "polaris_is_top_screen: top = " + z);
        if (z) {
            str = "true";
        } else {
            str = "false";
        }
        try {
            Npth.addTag("polaris_is_top_screen", str);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.mon.PolarisTopScreenTagDetector", "polarisScreenSwitchToTop", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        InterfaceC1154320g2F interfaceC1154320g2F;
        Activity[] activityStack = LifecycleSDK.getActivityStack();
        boolean zLIZ = false;
        if (activityStack != null && activityStack.length != 0) {
            int length = activityStack.length;
            while (true) {
                length--;
                if (length < 0) {
                    break;
                }
                Activity activity2 = activityStack[length];
                if (!Intrinsics.areEqual(activity2, activity)) {
                    if (activity2 != null) {
                        if (!(activity2 instanceof InterfaceC1154390g2M) && !LIZ(activity)) {
                            WeakReference<InterfaceC1154320g2F> weakReference = this.a;
                            if (weakReference != null && (interfaceC1154320g2F = weakReference.get()) != null) {
                                zLIZ = interfaceC1154320g2F.LIZ();
                            }
                            LIZIZ(zLIZ);
                            return;
                        }
                        LIZIZ(true);
                        return;
                    }
                }
            }
        }
        LIZIZ(false);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        if (!(activity instanceof InterfaceC1154390g2M) && !LIZ(activity)) {
            LIZIZ(false);
        } else {
            LIZIZ(true);
        }
    }
}
