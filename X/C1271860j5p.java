package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j5p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1271860j5p {
    public static void LIZIZ(Intent intent, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String queryParameter = uri.getQueryParameter("tab");
        if (queryParameter == null) {
            queryParameter = "";
        }
        try {
            Intrinsics.checkNotNull(intent.putExtra("tab", Integer.parseInt(queryParameter)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.dep2.ads17", "mdis6", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JvmStatic
    public static void LIZJ(Uri uri, final String className) {
        final String queryParameter;
        if (TextUtils.equals(uri.getQueryParameter("gd_label"), "retarget") && (queryParameter = uri.getQueryParameter(MainServiceImpl.createIMainServicebyMonsterPlugin(false).AdsConstants_TOAST())) != null) {
            Intrinsics.checkNotNullParameter(className, "className");
            ApplicationHolder.getApplication().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks(className, queryParameter) { // from class: X.0LAG
                public int a;
                public final String b;
                public final String c;

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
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

                {
                    Intrinsics.checkNotNullParameter(className, "className");
                    Intrinsics.checkNotNullParameter(queryParameter, "toast");
                    this.b = className;
                    this.c = queryParameter;
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if (TextUtils.equals(activity.getClass().getName(), this.b)) {
                        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), this.c, 1).show();
                        ApplicationHolder.getApplication().unregisterActivityLifecycleCallbacks(this);
                        return;
                    }
                    int i = this.a + 1;
                    this.a = i;
                    if (i <= 5) {
                        return;
                    }
                    ApplicationHolder.getApplication().unregisterActivityLifecycleCallbacks(this);
                }
            });
        }
    }

    @JvmStatic
    public static String LIZLLL(Uri uri, String str, boolean z) {
        String string;
        String queryParameter = null;
        if (uri != null) {
            String queryParameter2 = uri.getQueryParameter("sec_uid");
            if (queryParameter2 == null) {
                if (uri != null) {
                    queryParameter = uri.getQueryParameter("sec_user_id");
                }
            } else {
                queryParameter = queryParameter2;
            }
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(queryParameter)) {
            C1271880j5r.LIZIZ().LJI(str, queryParameter);
        }
        if (z) {
            C1271880j5r c1271880j5rLIZIZ = C1271880j5r.LIZIZ();
            if (uri == null || (string = uri.toString()) == null) {
                string = "";
            }
            c1271880j5rLIZIZ.getClass();
            C1271880j5r.LJ(string, str, queryParameter);
        }
        return queryParameter;
    }

    public static Intent LIZ(Context context, Uri uri, String str, Intent oldIntent, boolean z) {
        int intValue;
        String queryParameter;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(oldIntent, "oldIntent");
        if (!z && ((TextUtils.equals("client_share", uri.getQueryParameter("utm_campaign")) || ((queryParameter = uri.getQueryParameter("params_url")) != null && TextUtils.equals("client_share", Uri.parse(queryParameter).getQueryParameter("utm_campaign")))) && ((intValue = ABManager.getInstance().getIntValue(true, "video_share_landing_type", 31744, 0)) == 1 || (intValue == 2 && !AppMonitor.INSTANCE.isAppHot())))) {
            IExternalService orDefault$default = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null);
            if (!orDefault$default.configService().shortVideoConfig().isRecording() && !orDefault$default.publishService().isPublishing()) {
                Intent mainActivityIntent = HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).getMainActivityIntent(context);
                mainActivityIntent.setFlags(335544320);
                mainActivityIntent.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", "HOME");
                mainActivityIntent.putExtra("tab", 1);
                mainActivityIntent.putExtra("need_post", true);
                mainActivityIntent.putExtra("id", str);
                mainActivityIntent.putExtra("gids", str);
                return mainActivityIntent;
            }
        }
        return oldIntent;
    }
}
