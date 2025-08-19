package com.bytedance.android.ec.core.utils;

import X.C11J0;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.utils.rotation.CommonLog;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS5S0020000_39;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CheckValidBeforeActivityLauncherHelperKt {
    public static final boolean getParamWithActivityWillFinish(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            return Uri.parse(str).getBooleanQueryParameter("android_activity_will_finish", false);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.che10", "gparwacwilfin1", "java/lang/NullPointerException", ProfileManager.VERSION);
            return false;
        }
    }

    public static final void tryWaitValidActivityCreated(Context context, boolean z, String str, final Function1<? super Activity, Unit> successCallback, Function0<Unit> errorCallback) {
        boolean z2;
        final Application application;
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        boolean z3 = true;
        if (str != null && getParamWithActivityWillFinish(str)) {
            z2 = true;
        } else {
            z2 = false;
        }
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (!z && !z2) {
            z3 = false;
        }
        Activity activityChooseContext = eCAppInfoService.chooseContext(context, z3);
        if (activityChooseContext == null) {
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                if (activity.isTaskRoot() && !eCAppInfoService.isHostMainPage(activity)) {
                    Context applicationContext = activity.getApplicationContext();
                    if (applicationContext instanceof Application) {
                        application = (Application) applicationContext;
                    } else {
                        application = null;
                    }
                    ECRouterService.INSTANCE.openMainPage(activity);
                    if (application != null) {
                        application.registerActivityLifecycleCallbacks(new C11J0() { // from class: X.11Iz
                            @Override // X.C11J0, android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityCreated(Activity activity2, Bundle bundle) {
                                Intrinsics.checkNotNullParameter(activity2, "activity");
                                super.onActivityCreated(activity2, bundle);
                                Application application2 = application;
                                Function1<Activity, Unit> function1 = successCallback;
                                if (ECAppInfoService.INSTANCE.isHostMainPage(activity2)) {
                                    application2.unregisterActivityLifecycleCallbacks(this);
                                    function1.invoke(activity2);
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
            }
            errorCallback.invoke();
            return;
        }
        successCallback.invoke(activityChooseContext);
    }

    public static final void tryWaitValidActivityCreatedWithErrorMessageV2(Context context, boolean z, String str, final Function2<? super Activity, ? super String, Unit> successCallback, Function2<? super String, ? super String, Unit> function2) {
        boolean z2;
        final Application application;
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        boolean z3 = true;
        if (str != null && getParamWithActivityWillFinish(str)) {
            z2 = true;
        } else {
            z2 = false;
        }
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (!z && !z2) {
            z3 = false;
        }
        Activity activityChooseContext = eCAppInfoService.chooseContext(context, z3);
        Lazy lazy = CommonLog.LIZ;
        CommonLog.LIZ(new ALambdaS5S0020000_39(z, z2, 1));
        CommonLog.LIZ(new ALambdaS554S0200000_29(activityChooseContext, context, 3));
        if (activityChooseContext == null) {
            boolean z4 = context instanceof Activity;
            if (z4) {
                Activity activity = (Activity) context;
                if (!eCAppInfoService.isHostMainPage(activity)) {
                    Context applicationContext = activity.getApplicationContext();
                    if (applicationContext instanceof Application) {
                        application = (Application) applicationContext;
                    } else {
                        application = null;
                    }
                    ECRouterService.INSTANCE.openMainPage(activity);
                    CommonLog.LIZ(AFLambdaS337S0000000_39.get$arr$(10));
                    final boolean zIsTaskRoot = activity.isTaskRoot();
                    if (application != null) {
                        application.registerActivityLifecycleCallbacks(new C11J0() { // from class: com.bytedance.android.ec.core.utils.CheckValidBeforeActivityLauncherHelperKt.tryWaitValidActivityCreatedWithErrorMessageV2.4
                            @Override // X.C11J0, android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityCreated(Activity activity2, Bundle bundle) {
                                Intrinsics.checkNotNullParameter(activity2, "activity");
                                super.onActivityCreated(activity2, bundle);
                                Application application2 = application;
                                Function2<Activity, String, Unit> function22 = successCallback;
                                boolean z5 = zIsTaskRoot;
                                if (ECAppInfoService.INSTANCE.isHostMainPage(activity2)) {
                                    application2.unregisterActivityLifecycleCallbacks(this);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("isTaskRoot:");
                                    sb.append(z5);
                                    function22.invoke(activity2, StringBuilderCache.release(sb));
                                    Lazy lazy2 = CommonLog.LIZ;
                                    CommonLog.LIZ(AFLambdaS337S0000000_39.get$arr$(11));
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
            }
            if (function2 == null) {
                return;
            }
            if (!z4) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("context is not Activity V2: ");
                sb.append(context.getClass().getName());
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("activityWillFinish:");
                sb2.append(z);
                sb2.append(", activityWillFinishInUrlParam:");
                sb2.append(z2);
                function2.invoke(strRelease, StringBuilderCache.release(sb2));
                CommonLog.LIZ(new ALambdaS870S0100000_39(context, 18));
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("context is HostMainPage V2: ");
            sb3.append(context.getClass().getName());
            String strRelease2 = StringBuilderCache.release(sb3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("activityWillFinish:");
            sb4.append(z);
            sb4.append(", activityWillFinishInUrlParam:");
            sb4.append(z2);
            function2.invoke(strRelease2, StringBuilderCache.release(sb4));
            CommonLog.LIZ(new ALambdaS870S0100000_39(context, 19));
            return;
        }
        successCallback.invoke(activityChooseContext, "");
        CommonLog.LIZ(AFLambdaS337S0000000_39.get$arr$(12));
    }

    public static final void tryWaitValidActivityCreatedWithErrorMessage(Context context, boolean z, String str, final Function2<? super Activity, ? super String, Unit> successCallback, Function2<? super String, ? super String, Unit> function2) {
        boolean z2;
        final Application application;
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        if (ECExperiments.LJIIJJI()) {
            tryWaitValidActivityCreatedWithErrorMessageV2(context, z, str, successCallback, function2);
            return;
        }
        boolean z3 = true;
        if (str != null && getParamWithActivityWillFinish(str)) {
            z2 = true;
        } else {
            z2 = false;
        }
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (!z && !z2) {
            z3 = false;
        }
        Activity activityChooseContext = eCAppInfoService.chooseContext(context, z3);
        Lazy lazy = CommonLog.LIZ;
        CommonLog.LIZ(new ALambdaS5S0020000_39(z, z2, 0));
        if (activityChooseContext == null) {
            boolean z4 = context instanceof Activity;
            if (z4) {
                Activity activity = (Activity) context;
                if (activity.isTaskRoot() && !eCAppInfoService.isHostMainPage(activity)) {
                    Context applicationContext = activity.getApplicationContext();
                    if (applicationContext instanceof Application) {
                        application = (Application) applicationContext;
                    } else {
                        application = null;
                    }
                    ECRouterService.INSTANCE.openMainPage(activity);
                    CommonLog.LIZ(AFLambdaS337S0000000_39.get$arr$(7));
                    if (application != null) {
                        application.registerActivityLifecycleCallbacks(new C11J0() { // from class: com.bytedance.android.ec.core.utils.CheckValidBeforeActivityLauncherHelperKt.tryWaitValidActivityCreatedWithErrorMessage.3
                            @Override // X.C11J0, android.app.Application.ActivityLifecycleCallbacks
                            public final void onActivityCreated(Activity activity2, Bundle bundle) {
                                Intrinsics.checkNotNullParameter(activity2, "activity");
                                super.onActivityCreated(activity2, bundle);
                                Application application2 = application;
                                Function2<Activity, String, Unit> function22 = successCallback;
                                if (ECAppInfoService.INSTANCE.isHostMainPage(activity2)) {
                                    application2.unregisterActivityLifecycleCallbacks(this);
                                    function22.invoke(activity2, "");
                                    Lazy lazy2 = CommonLog.LIZ;
                                    CommonLog.LIZ(AFLambdaS337S0000000_39.get$arr$(8));
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
            }
            if (function2 == null) {
                return;
            }
            if (!z4) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("context is not Activity: ");
                sb.append(context.getClass().getName());
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("activityWillFinish:");
                sb2.append(z);
                sb2.append(", activityWillFinishInUrlParam:");
                sb2.append(z2);
                function2.invoke(strRelease, StringBuilderCache.release(sb2));
                CommonLog.LIZ(new ALambdaS870S0100000_39(context, 16));
                return;
            }
            if (!((Activity) context).isTaskRoot()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("context is not in TaskRoot: ");
                sb3.append(context.getClass().getName());
                String strRelease2 = StringBuilderCache.release(sb3);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("activityWillFinish:");
                sb4.append(z);
                sb4.append(", activityWillFinishInUrlParam:");
                sb4.append(z2);
                function2.invoke(strRelease2, StringBuilderCache.release(sb4));
                CommonLog.LIZ(new ALambdaS858S0100000_27(context, 3));
                return;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("context is HostMainPage: ");
            sb5.append(context.getClass().getName());
            String strRelease3 = StringBuilderCache.release(sb5);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("activityWillFinish:");
            sb6.append(z);
            sb6.append(", activityWillFinishInUrlParam:");
            sb6.append(z2);
            function2.invoke(strRelease3, StringBuilderCache.release(sb6));
            CommonLog.LIZ(new ALambdaS870S0100000_39(context, 17));
            return;
        }
        successCallback.invoke(activityChooseContext, "");
        CommonLog.LIZ(AFLambdaS337S0000000_39.get$arr$(9));
    }
}
