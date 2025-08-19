package X;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.common.breadcrumbs.BreadcrumbType;
import com.bytedance.oscar.common.foreground.AppForegroundMgr;
import com.bytedance.oscar.common.lifecircle.AppLifeCircleMgr;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Date;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xcx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857040Xcx implements C0WSS, InterfaceC827660WSb {
    public static String c;
    public static volatile boolean d;
    public static final C857040Xcx e = new C857040Xcx();
    public static final C857070Xd0[] a = new C857070Xd0[25];
    public static final AtomicInteger b = new AtomicInteger(0);

    public final synchronized void LIZIZ() {
        C857070Xd0 c857070Xd0 = new C857070Xd0();
        c857070Xd0.LIZIZ("oscar loaded");
        c857070Xd0.LIZJ(C0WTM.LIZ(new Date()));
        c857070Xd0.LIZLLL(BreadcrumbType.STATE.toString());
        LIZ(c857070Xd0);
    }

    public final synchronized void LJI() {
        if (d) {
            return;
        }
        d = true;
        AppLifeCircleMgr.g.getClass();
        AppLifeCircleMgr.LIZIZ(this);
        AppForegroundMgr.f.getClass();
        AppForegroundMgr.LIZJ("BreadCrumbUtils", this);
        LIZIZ();
    }

    @Override // X.InterfaceC827660WSb
    public final void LIZJ(String str) {
        if (!TextUtils.isEmpty(str)) {
            LJFF(null, str, "onForeground");
        }
    }

    @Override // X.InterfaceC827660WSb
    public final void LIZLLL(String str) {
        if (!TextUtils.isEmpty(str)) {
            LJFF(null, str, "onBackground");
        }
    }

    public final synchronized void LIZ(C857070Xd0 c857070Xd0) {
        AtomicInteger atomicInteger;
        int i;
        do {
            atomicInteger = b;
            i = atomicInteger.get() & UserPublishActiveness.INVALID_VALUE;
        } while (!atomicInteger.compareAndSet(i, (i + 1) % 25));
        a[i] = c857070Xd0;
    }

    @Override // X.C0WSS, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        String simpleName = activity.getClass().getSimpleName();
        Intrinsics.checkExpressionValueIsNotNull(simpleName, "getActivityName(activity)");
        LJFF(null, simpleName, "onDestroy()");
    }

    @Override // X.C0WSS, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        String simpleName = activity.getClass().getSimpleName();
        Intrinsics.checkExpressionValueIsNotNull(simpleName, "getActivityName(activity)");
        LJFF(null, simpleName, "onPause()");
    }

    @Override // X.C0WSS, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        String simpleName = activity.getClass().getSimpleName();
        Intrinsics.checkExpressionValueIsNotNull(simpleName, "getActivityName(activity)");
        LJFF(null, simpleName, "onResume()");
    }

    @Override // X.C0WSS, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        String simpleName = activity.getClass().getSimpleName();
        Intrinsics.checkExpressionValueIsNotNull(simpleName, "getActivityName(activity)");
        LJFF(null, simpleName, "onStart()");
    }

    @Override // X.C0WSS, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        String simpleName = activity.getClass().getSimpleName();
        Intrinsics.checkExpressionValueIsNotNull(simpleName, "getActivityName(activity)");
        LJFF(null, simpleName, "onStop()");
    }

    @Override // X.C0WSS, android.app.Application.ActivityLifecycleCallbacks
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

    @Override // X.C0WSS, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        String simpleName = activity.getClass().getSimpleName();
        Intrinsics.checkExpressionValueIsNotNull(simpleName, "getActivityName(activity)");
        LJFF(null, simpleName, "onSaveInstanceState()");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0Xd2] */
    public final synchronized void LJFF(Boolean bool, String str, String str2) {
        C857070Xd0 c857070Xd0 = new C857070Xd0();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_#");
        sb.append(str2);
        c857070Xd0.LIZIZ(StringBuilderCache.release(sb));
        c857070Xd0.LIZJ(C0WTM.LIZ(new Date()));
        c857070Xd0.LIZLLL(BreadcrumbType.STATE.toString());
        ?? r1 = new Object() { // from class: X.0Xd2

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
        c857070Xd0.LIZ(r1);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("_#");
        sb2.append(str2);
        c = StringBuilderCache.release(sb2);
        LIZ(c857070Xd0);
    }
}
