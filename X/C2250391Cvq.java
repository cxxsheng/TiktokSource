package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.face2face.shake.FamiliarShakeManager;
import com.ss.android.ugc.aweme.face2face.shake.FamiliarShareManagerCalGuard;
import com.ss.android.ugc.aweme.face2face.shake.ShakeNoGuardBlacklistSettings;
import com.ss.android.ugc.aweme.utils.SocialLog;
import java.util.Set;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cvq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2250391Cvq implements Application.ActivityLifecycleCallbacks {
    public static final C2250391Cvq a = new C2250391Cvq();
    public static boolean b;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (ABManager.getInstance().getIntValue(true, "familiar_shake_no_guard_enable_type", 31744, 0) == 1) {
            ShakeNoGuardBlacklistSettings.LIZ.getClass();
            Set<String> set = (Set) ShakeNoGuardBlacklistSettings.LIZJ.getValue();
            if (set == null) {
                set = ShakeNoGuardBlacklistSettings.LIZIZ;
            }
            if (set.contains(activity.getClass().getName())) {
                SocialLog socialLog = SocialLog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sensor_guard_black_activity_stop: ");
                sb.append(activity.getClass().getName());
                socialLog.LIZLLL("social_shake_sensorGuard", StringBuilderCache.release(sb));
                int i = FamiliarShakeManager.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sensor_guard_black_activity_stop");
                sb2.append(activity.getClass().getName());
                FamiliarShakeManager.LIZLLL(StringBuilderCache.release(sb2));
                return;
            }
            int i2 = FamiliarShakeManager.LIZ;
            C2246981CqL.LIZ("startAsync");
            FamiliarShakeManager.LJFF.execute(new RunnableC2250401Cvr(AFLambdaS346S0000000_48.get$arr$(129)));
            return;
        }
        if (ABManager.getInstance().getIntValue(true, "familiar_shake_no_guard_enable_type", 31744, 0) == 2) {
            SocialLog socialLog2 = SocialLog.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("sensor_guard_black_activity_no_cal: ");
            sb3.append(activity.getClass().getName());
            socialLog2.LIZLLL("social_shake_sensorGuard", StringBuilderCache.release(sb3));
            boolean z = FamiliarShareManagerCalGuard.LIZ;
            ShakeNoGuardBlacklistSettings.LIZ.getClass();
            Set<String> set2 = (Set) ShakeNoGuardBlacklistSettings.LIZJ.getValue();
            if (set2 == null) {
                set2 = ShakeNoGuardBlacklistSettings.LIZIZ;
            }
            FamiliarShareManagerCalGuard.LIZ = set2.contains(activity.getClass().getName());
        }
    }
}
