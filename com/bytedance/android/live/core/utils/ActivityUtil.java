package com.bytedance.android.live.core.utils;

import X.C1454430nqI;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ActivityUtil {
    public static WeakReference<Activity> LIZIZ;
    public static final ActivityUtil LIZ = new ActivityUtil();
    public static final LinkedList<Activity> LIZJ = new LinkedList<>();
    public static final Object LIZLLL = new Object();
    public static final C1454430nqI LJ = new Application.ActivityLifecycleCallbacks() { // from class: X.0nqI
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
        public final void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            ActivityUtil activityUtil = ActivityUtil.LIZ;
            activityUtil.getClass();
            synchronized (ActivityUtil.LIZLLL) {
                activityUtil.getClass();
                ActivityUtil.LIZJ.remove(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            ActivityUtil activityUtil = ActivityUtil.LIZ;
            WeakReference<Activity> weakReference = new WeakReference<>(activity);
            activityUtil.getClass();
            ActivityUtil.LIZIZ = weakReference;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            Activity activity2;
            Intrinsics.checkNotNullParameter(activity, "activity");
            ActivityUtil activityUtil = ActivityUtil.LIZ;
            activityUtil.getClass();
            WeakReference<Activity> weakReference = ActivityUtil.LIZIZ;
            if (weakReference != null) {
                activity2 = weakReference.get();
            } else {
                activity2 = null;
            }
            if (Intrinsics.areEqual(activity2, activity)) {
                activityUtil.getClass();
                ActivityUtil.LIZIZ = null;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            ActivityUtil activityUtil = ActivityUtil.LIZ;
            activityUtil.getClass();
            synchronized (ActivityUtil.LIZLLL) {
                activityUtil.getClass();
                LinkedList<Activity> linkedList = ActivityUtil.LIZJ;
                linkedList.remove(activity);
                activityUtil.getClass();
                linkedList.add(activity);
            }
        }
    };

    public static Activity LIZIZ() {
        Activity activity;
        synchronized (LIZLLL) {
            LinkedList<Activity> linkedList = LIZJ;
            if (linkedList.size() >= 2) {
                activity = linkedList.get(linkedList.size() - 2);
            } else {
                activity = null;
            }
        }
        return activity;
    }

    public static Activity LIZLLL() {
        Activity activityLIZLLL;
        synchronized (LIZLLL) {
            LIZ.getClass();
            IMiddlewareHostApp iMiddlewareHostApp = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class);
            if (iMiddlewareHostApp != null) {
                activityLIZLLL = iMiddlewareHostApp.getTopActivity();
            } else {
                activityLIZLLL = null;
            }
            if (activityLIZLLL != null && activityLIZLLL.isFinishing()) {
                LinkedList<Activity> linkedList = LIZJ;
                if (!linkedList.isEmpty()) {
                    linkedList.removeLast();
                    activityLIZLLL = LIZLLL();
                }
            }
        }
        return activityLIZLLL;
    }

    public final boolean isSameWithTopActivity(Context context) {
        if (!(context instanceof Activity)) {
            return false;
        }
        return Intrinsics.areEqual(context, LIZLLL());
    }

    @JvmStatic
    public static final Context LIZJ(Context context, boolean z) {
        Context contextLIZLLL;
        if (z) {
            LIZ.getClass();
            Activity activityLIZIZ = LIZIZ();
            if (activityLIZIZ == null && LIZJ.size() == 0 && LIZLLL() != null) {
                return LIZLLL();
            }
            return activityLIZIZ;
        }
        if (context != null && (context instanceof Activity)) {
            contextLIZLLL = context;
        } else {
            LIZ.getClass();
            contextLIZLLL = LIZLLL();
            if (contextLIZLLL != null) {
            }
            return context;
        }
        if ((contextLIZLLL instanceof Activity) && !((Activity) contextLIZLLL).isFinishing()) {
            return contextLIZLLL;
        }
        return context;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.Intent LIZ(android.content.Context r12, java.lang.String r13) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "packageName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            android.content.pm.PackageManager r9 = r12.getPackageManager()
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.MAIN"
            r2.<init>(r0)
            java.lang.String r0 = "android.intent.category.LAUNCHER"
            r2.addCategory(r0)
            r0 = 270532608(0x10200000, float:3.1554436E-29)
            r2.setFlags(r0)
            r1 = 101311(0x18bbf, float:1.41967E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r9)
            r3 = 0
            r4 = 1
            if (r0 != 0) goto L94
            r0 = 2
            java.lang.Object[] r10 = new java.lang.Object[r0]
            r10[r3] = r2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r10[r4] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r9, r10)
            if (r0 != 0) goto L94
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/content/Intent;I)Ljava/util/List;"
            r12.<init>(r3, r0)
            r0 = 1783371213(0x6a4c15cd, float:6.1680955E25)
            r12.setHashTokenValue(r0)
            r12.psm = r3
            r6 = 101311(0x18bbf, float:1.41967E-40)
            java.lang.String r7 = "android/content/pm/PackageManager"
            java.lang.String r8 = "queryIntentActivities"
            java.lang.String r11 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L94
            java.lang.Object r0 = r1.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L68:
            java.lang.String r1 = "queryIntentActivities(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int r6 = r0.size()
        L71:
            r5 = 0
            if (r3 >= r6) goto L92
            java.lang.Object r4 = r0.get(r3)
            android.content.pm.ResolveInfo r4 = (android.content.pm.ResolveInfo) r4
            android.content.pm.ActivityInfo r1 = r4.activityInfo
            java.lang.String r1 = r1.packageName
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r13)
            if (r1 == 0) goto L8f
            android.content.pm.ActivityInfo r0 = r4.activityInfo
            java.lang.String r1 = r0.name
        L88:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L99
            return r5
        L8f:
            int r3 = r3 + 1
            goto L71
        L92:
            r1 = r5
            goto L88
        L94:
            java.util.List r0 = r9.queryIntentActivities(r2, r4)
            goto L68
        L99:
            if (r1 == 0) goto La3
            android.content.ComponentName r0 = new android.content.ComponentName
            r0.<init>(r13, r1)
            r2.setComponent(r0)
        La3:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.core.utils.ActivityUtil.LIZ(android.content.Context, java.lang.String):android.content.Intent");
    }
}
