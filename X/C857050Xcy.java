package X;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.breadcrumbs.BreadcrumbType;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Date;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xcy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857050Xcy implements InterfaceC827880WSx, C0WT3 {
    public static String c;
    public static volatile boolean d;
    public static final C857050Xcy e = new C857050Xcy();
    public static final C857060Xcz[] a = new C857060Xcz[25];
    public static final AtomicInteger b = new AtomicInteger(0);

    public final synchronized void LIZIZ() {
        C857060Xcz c857060Xcz = new C857060Xcz();
        c857060Xcz.LIZIZ("qss loaded");
        c857060Xcz.LIZJ(C0WTN.LIZ(new Date()));
        c857060Xcz.LIZLLL(BreadcrumbType.STATE.toString());
        LIZ(c857060Xcz);
    }

    @Override // X.C0WT3
    public final void LIZJ(String str) {
        if (!TextUtils.isEmpty(str)) {
            LJFF(null, str, "onForeground");
        }
    }

    @Override // X.C0WT3
    public final void LIZLLL(String str) {
        if (!TextUtils.isEmpty(str)) {
            LJFF(null, str, "onBackground");
        }
    }

    public final synchronized void LIZ(C857060Xcz c857060Xcz) {
        AtomicInteger atomicInteger;
        int i;
        do {
            atomicInteger = b;
            i = atomicInteger.get() & UserPublishActiveness.INVALID_VALUE;
        } while (!atomicInteger.compareAndSet(i, (i + 1) % 25));
        a[i] = c857060Xcz;
    }

    @Override // X.InterfaceC827880WSx, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        String simpleName = activity.getClass().getSimpleName();
        Intrinsics.checkExpressionValueIsNotNull(simpleName, "getActivityName(activity)");
        LJFF(null, simpleName, "onDestroy()");
    }

    @Override // X.InterfaceC827880WSx, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        String simpleName = activity.getClass().getSimpleName();
        Intrinsics.checkExpressionValueIsNotNull(simpleName, "getActivityName(activity)");
        LJFF(null, simpleName, "onPause()");
    }

    @Override // X.InterfaceC827880WSx, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        String simpleName = activity.getClass().getSimpleName();
        Intrinsics.checkExpressionValueIsNotNull(simpleName, "getActivityName(activity)");
        LJFF(null, simpleName, "onResume()");
    }

    @Override // X.InterfaceC827880WSx, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        String simpleName = activity.getClass().getSimpleName();
        Intrinsics.checkExpressionValueIsNotNull(simpleName, "getActivityName(activity)");
        LJFF(null, simpleName, "onStart()");
    }

    @Override // X.InterfaceC827880WSx, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        String simpleName = activity.getClass().getSimpleName();
        Intrinsics.checkExpressionValueIsNotNull(simpleName, "getActivityName(activity)");
        LJFF(null, simpleName, "onStop()");
    }

    @Override // X.InterfaceC827880WSx, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        boolean z;
        String simpleName = activity.getClass().getSimpleName();
        Intrinsics.checkExpressionValueIsNotNull(simpleName, "getActivityName(activity)");
        if (bundle != null) {
            z = true;
        } else {
            z = false;
        }
        LJFF(Boolean.valueOf(z), simpleName, "onCreate()");
    }

    @Override // X.InterfaceC827880WSx, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        String simpleName = activity.getClass().getSimpleName();
        Intrinsics.checkExpressionValueIsNotNull(simpleName, "getActivityName(activity)");
        LJFF(null, simpleName, "onSaveInstanceState()");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0Xd1] */
    public final synchronized void LJFF(Boolean bool, String str, String str2) {
        C857060Xcz c857060Xcz = new C857060Xcz();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_#");
        sb.append(str2);
        c857060Xcz.LIZIZ(StringBuilderCache.release(sb));
        c857060Xcz.LIZJ(C0WTN.LIZ(new Date()));
        c857060Xcz.LIZLLL(BreadcrumbType.STATE.toString());
        ?? r1 = new Object() { // from class: X.0Xd1

            @SerializedName("previous")
            public String LIZ;

            @SerializedName("hasBundle")
            public Boolean LIZIZ;

            public final void LIZ(Boolean bool2) {
                this.LIZIZ = bool2;
            }

            public final void LIZIZ(String str3) {
                this.LIZ = str3;
            }
        };
        if (bool != null) {
            r1.LIZ(bool);
        }
        String str3 = c;
        if (str3 != null) {
            r1.LIZIZ(str3);
        }
        c857060Xcz.LIZ(r1);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("_#");
        sb2.append(str2);
        c = StringBuilderCache.release(sb2);
        LIZ(c857060Xcz);
    }
}
