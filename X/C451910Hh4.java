package X;

import Y.ARunnableS346S0100000_10;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.push.pull.PullScene;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.newmedia.redbadge.RedBadgerManager;
import com.ss.android.pull.constants.PullVersion;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.awemepushapi.RedBadgeScene;
import com.ss.android.ugc.awemepushapi.settings.RedBadgeFromMsgTabExperiment;
import com.ss.android.ugc.awemepushlib.interaction.PushInitializer;
import com.ss.android.ugc.awemepushlib.model.PushMsg;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Hh4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451910Hh4 implements GenericLifecycleObserver {
    public static final C451910Hh4 c = new C451910Hh4();
    public final RedBadgerManager a = RedBadgerManager.inst();
    public boolean b = true;

    public static String LIZIZ(Context context) {
        ResolveInfo resolveInfoResolveActivity;
        ActivityInfo activityInfo;
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        try {
            resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.awe.man.awe26", "glau2pac", "java/lang/Throwable", ProfileManager.VERSION);
            resolveInfoResolveActivity = null;
        }
        if (resolveInfoResolveActivity != null && (activityInfo = resolveInfoResolveActivity.activityInfo) != null) {
            return activityInfo.packageName;
        }
        return "";
    }

    public static void LJ(RedBadgeScene redBadgeScene) {
        int iLJIIIZ = PlatformAbility.LIZIZ.getInnerPush().LJIIIZ();
        LIZ(ApplicationHolder.getApplication(), iLJIIIZ, redBadgeScene);
        PushInitializer.LIZJ.execute(new ARunnableS346S0100000_10(redBadgeScene, 20));
        if (((C450450Hei) C450450Hei.LIZ()).LJI() == PullVersion.V3) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("badge_number", iLJIIIZ);
        eventMapBuilderNewBuilder.appendParam("red_data_from", "app_to_vendor");
        eventMapBuilderNewBuilder.appendParam("show_type", "app_to_vendor");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("red_badge_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.awemepushlib.manager.AwemeRedBadgerManager", "com.ss.android.ugc.awemepushlib.manager.AwemeRedBadgerManager", "updateRedBadge", "(Lcom/ss/android/ugc/awemepushapi/RedBadgeScene;)V", "0");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            Worker.postWorker(new Runnable() { // from class: X.0Hh3
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:19:0x006f  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r4 = this;
                        kotlin.Lazy r0 = com.ss.android.ugc.awemepushlib.experiments.RedBadgeRemoveOnceExperiment.LIZ
                        java.lang.Object r0 = r0.getValue()
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                        r3 = 0
                        if (r0 != 0) goto L6f
                        X.0Hh4 r0 = r4.a
                        r0.getClass()
                        java.lang.String r2 = android.os.Build.BRAND
                        boolean r0 = android.text.TextUtils.isEmpty(r2)
                        if (r0 != 0) goto L61
                        java.util.Locale r0 = java.util.Locale.getDefault()
                        java.lang.String r1 = r2.toLowerCase(r0)
                        java.lang.String r0 = "vivo"
                        boolean r0 = r1.contains(r0)
                        if (r0 != 0) goto L3e
                        java.util.Locale r0 = java.util.Locale.getDefault()
                        java.lang.String r1 = r2.toLowerCase(r0)
                        java.lang.String r0 = "oppo"
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L61
                    L3e:
                        X.0Hh4 r0 = r4.a
                        boolean r0 = r0.b
                        if (r0 != 0) goto L5c
                        kotlin.Lazy r0 = com.ss.android.ugc.awemepushapi.settings.RedBadgeFromMsgTabExperiment.LIZ
                        java.lang.Object r0 = r0.getValue()
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                        if (r0 == 0) goto L5c
                        X.0Hh4 r1 = r4.a
                        com.ss.android.ugc.awemepushapi.RedBadgeScene r0 = com.ss.android.ugc.awemepushapi.RedBadgeScene.SCENE_SWITCH_TO_FOREGROUND
                        r1.getClass()
                        X.C451910Hh4.LJ(r0)
                    L5c:
                        X.0Hh4 r0 = r4.a
                        r0.b = r3
                        return
                    L61:
                        X.0Hed r0 = X.C450450Hei.LIZ()
                        X.0Hei r0 = (X.C450450Hei) r0
                        com.ss.android.pull.constants.PullVersion r1 = r0.LJI()
                        com.ss.android.pull.constants.PullVersion r0 = com.ss.android.pull.constants.PullVersion.V3
                        if (r1 == r0) goto L3e
                    L6f:
                        X.0Hh4 r2 = r4.a
                        android.app.Application r1 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()
                        r2.getClass()
                        int r0 = com.ss.android.ugc.awemepushlib.interaction.PushInitializer.LJFF
                        if (r0 != 0) goto L3e
                        com.ss.android.newmedia.redbadge.RedBadgerManager r0 = r2.a
                        r0.removeCount(r1)
                        goto L3e
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC451900Hh3.run():void");
                }
            });
        }
        if (event == Lifecycle.Event.ON_STOP && ((Boolean) RedBadgeFromMsgTabExperiment.LIZ.getValue()).booleanValue()) {
            LJ(RedBadgeScene.SCENE_SWITCH_TO_BACKGROUND);
        }
    }

    public static void LIZ(final Context context, final int i, RedBadgeScene redBadgeScene) {
        final PullScene pullScene = null;
        for (PullScene pullScene2 : PullScene.values()) {
            if (TextUtils.equals(pullScene2.sceneStr, redBadgeScene.getScene())) {
                pullScene = pullScene2;
            }
        }
        if (pullScene != null) {
            if (ABManager.getInstance().getBooleanValue(true, "opt_push_badge_anr", 31744, false)) {
                PushInitializer.LIZJ.execute(new Runnable() { // from class: X.0HZO
                    @Override // java.lang.Runnable
                    public final void run() {
                        Context context2 = context;
                        int i2 = i;
                        PullScene pullScene3 = pullScene;
                        C447300HZd.LIZ.getClass();
                        PushServiceManager.get().getPullExternalService().setBadgeNumberToPushSdk(context2, i2, pullScene3);
                    }
                });
                return;
            } else {
                C447300HZd.LIZ.getClass();
                PushServiceManager.get().getPullExternalService().setBadgeNumberToPushSdk(context, i, pullScene);
                return;
            }
        }
        throw new NullPointerException("un support red badge scene, please check RedBadgeScene");
    }

    public static void LIZJ(Context context, boolean z, String str, PushMsg pushMsg) throws NumberFormatException {
        String str2;
        Uri uri;
        Bundle bundle = new Bundle();
        bundle.putInt("success", z ? 1 : 0);
        String str3 = "";
        if (!z) {
            if (str == null) {
                str = "";
            }
            bundle.putString("stack_info", str);
        }
        String strLIZIZ = LIZIZ(context);
        if (strLIZIZ != null) {
            str3 = strLIZIZ;
        }
        bundle.putString("launcher_package", str3);
        long j = pushMsg.id;
        try {
            if (!StringUtils.isEmpty(pushMsg.openUrl) && (uri = Uri.parse(pushMsg.openUrl)) != null) {
                long j2 = Long.parseLong(uri.getQueryParameter("push_id"));
                if (j2 > 0) {
                    j = j2;
                }
            }
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.awe.man.awe26", "senredbadrec1e", "java/lang/NumberFormatException", ProfileManager.VERSION);
        }
        bundle.putLong("rule_id", j);
        if (1 == pushMsg.extra.redBadgeOnly) {
            str2 = "receive";
        } else {
            str2 = "with_artical";
        }
        bundle.putString("show_type", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("red_badge_receive", bundle, "com.ss.android.ugc.awemepushlib.manager.AwemeRedBadgerManager", "com.ss.android.ugc.awemepushlib.manager.AwemeRedBadgerManager", "sendRedBadgeReceiveEvent", "(Landroid/content/Context;IZLjava/lang/String;Lcom/ss/android/ugc/awemepushlib/model/PushMsg;)V", "0");
    }

    public static void LIZLLL(Context context, int i, boolean z, String str, PushMsg pushMsg) throws NumberFormatException {
        String str2;
        Uri uri;
        Bundle bundle = new Bundle();
        bundle.putInt("badge_number", i);
        bundle.putInt("success", z ? 1 : 0);
        String str3 = "";
        if (!z) {
            if (str == null) {
                str = "";
            }
            bundle.putString("stack_info", str);
        }
        String strLIZIZ = LIZIZ(context);
        if (strLIZIZ != null) {
            str3 = strLIZIZ;
        }
        bundle.putString("launcher_package", str3);
        if (1 == pushMsg.extra.redBadgeOnly) {
            str2 = "receive";
        } else {
            str2 = "with_artical";
        }
        bundle.putString("show_type", str2);
        long j = pushMsg.id;
        try {
            if (!StringUtils.isEmpty(pushMsg.openUrl) && (uri = Uri.parse(pushMsg.openUrl)) != null) {
                long j2 = Long.parseLong(uri.getQueryParameter("push_id"));
                if (j2 > 0) {
                    j = j2;
                }
            }
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.awe.man.awe26", "senredbadse", "java/lang/NumberFormatException", ProfileManager.VERSION);
        }
        bundle.putLong("rule_id", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("red_badge_show", bundle, "com.ss.android.ugc.awemepushlib.manager.AwemeRedBadgerManager", "com.ss.android.ugc.awemepushlib.manager.AwemeRedBadgerManager", "sendRedBadgeShowEvent", "(Landroid/content/Context;IZLjava/lang/String;Lcom/ss/android/ugc/awemepushlib/model/PushMsg;)V", "0");
    }
}
