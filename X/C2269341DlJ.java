package X;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.multitask.ILiveInnerDependentTaskHelper;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.multitask.IndependentTaskManager;
import com.ss.android.ugc.aweme.live.multitask.LivePlayShadowActivity;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DlJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2269341DlJ implements InterfaceC1269100j1N {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityPaused activity:");
        sb.append(activity);
        IndependentTaskManager.LIZLLL("IndependentTaskManager", StringBuilderCache.release(sb));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(activity, "activity");
        IndependentTaskManager.LIZLLL("IndependentTaskManager", "onActivityDestroyed activity:" + activity);
        IndependentTaskManager independentTaskManager = IndependentTaskManager.LIZ;
        ComponentCallbacks2 componentCallbacks2 = null;
        if (activity instanceof LivePlayShadowActivity) {
            IndependentTaskManager.LIZLLL = null;
            IndependentTaskManager.LJ = false;
            IndependentTaskManager.LIZJ = Integer.MIN_VALUE;
            return;
        }
        if (!MainServiceImpl.createIMainServicebyMonsterPlugin(false).isMainPage(activity)) {
            return;
        }
        IndependentTaskManager.LJII = false;
        try {
            WeakReference<Activity> weakReference = IndependentTaskManager.LIZLLL;
            if (weakReference != null) {
                componentCallbacks2 = (Activity) weakReference.get();
            }
            if (componentCallbacks2 instanceof InterfaceC2269331DlI) {
                IndependentTaskManager.LIZLLL("IndependentTaskManager", "main onActivityDestroyed stop live if should");
                ((InterfaceC2269331DlI) componentCallbacks2).tryPauseStream("IndependentTask Destroy");
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.multitask.IndependentTaskManager$intIndependentContext$listener$1", "onActivityDestroyed", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl == null) {
            return;
        }
        IndependentTaskManager.LIZJ("onActivityDestroyed stop live if not should failed", thM1869exceptionOrNullimpl);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ba  */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityStarted(android.app.Activity r6) {
        /*
            r5 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.ss.android.ugc.aweme.live.multitask.IndependentTaskManager r0 = com.ss.android.ugc.aweme.live.multitask.IndependentTaskManager.LIZ
            r4 = 0
            com.ss.android.ugc.aweme.live.multitask.IndependentTaskManager.LIZIZ = r4
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.live.multitask.LivePlayShadowActivity
            java.lang.String r3 = "IndependentTaskManager"
            r2 = 0
            if (r0 == 0) goto L60
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r6)
            com.ss.android.ugc.aweme.live.multitask.IndependentTaskManager.LIZLLL = r0
            int r0 = r6.getTaskId()
            com.ss.android.ugc.aweme.live.multitask.IndependentTaskManager.LIZJ = r0
            com.ss.android.ugc.aweme.live.multitask.IndependentTaskManager.LJIIIZ = r4
        L20:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "onActivityStarted activity:"
            r1.<init>(r0)
            r1.append(r6)
            java.lang.String r0 = ", currentLiveActivity: "
            r1.append(r0)
            java.lang.ref.WeakReference<android.app.Activity> r0 = com.ss.android.ugc.aweme.live.multitask.IndependentTaskManager.LIZLLL
            if (r0 == 0) goto L37
            java.lang.Object r2 = r0.get()
        L37:
            r1.append(r2)
            java.lang.String r0 = ", taskId: "
            r1.append(r0)
            int r0 = com.ss.android.ugc.aweme.live.multitask.IndependentTaskManager.LIZJ
            r1.append(r0)
            java.lang.String r0 = ", shouldIntercept:"
            r1.append(r0)
            boolean r0 = com.ss.android.ugc.aweme.live.multitask.IndependentTaskManager.LJIIIZ
            r1.append(r0)
            java.lang.String r0 = ", checkIfLaunch:"
            r1.append(r0)
            boolean r0 = com.ss.android.ugc.aweme.live.multitask.IndependentTaskManager.LIZIZ
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.ss.android.ugc.aweme.live.multitask.IndependentTaskManager.LIZLLL(r3, r0)
            return
        L60:
            java.lang.ref.WeakReference<android.app.Activity> r0 = com.ss.android.ugc.aweme.live.multitask.IndependentTaskManager.LIZLLL
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r0.get()
            android.app.Activity r0 = (android.app.Activity) r0
            if (r0 == 0) goto L7c
            android.content.Intent r1 = r0.getIntent()
            if (r1 == 0) goto L7c
            java.lang.String r0 = "live_independent_task_click_enter_flag"
            r1.putExtra(r0, r4)
            java.lang.String r0 = "live_independent_task_click_model_flag"
            r1.putExtra(r0, r4)
        L7c:
            android.content.ComponentName r0 = r6.getComponentName()
            if (r0 == 0) goto Ld5
            java.lang.String r1 = r0.getClassName()
        L86:
            java.lang.String r0 = "com.ss.android.ugc.aweme.account.business.login.DYLoginActivity"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == 0) goto Lba
            int r1 = r6.getTaskId()
            int r0 = com.ss.android.ugc.aweme.live.multitask.IndependentTaskManager.LIZJ
            if (r1 == r0) goto Lba
            if (r0 == r4) goto Lba
        L9a:
            java.lang.ref.WeakReference<android.app.Activity> r0 = com.ss.android.ugc.aweme.live.multitask.IndependentTaskManager.LIZLLL
            if (r0 == 0) goto Lb8
            java.lang.Object r1 = r0.get()
            android.app.Activity r1 = (android.app.Activity) r1
        La4:
            boolean r0 = r1 instanceof X.InterfaceC2269331DlI
            if (r0 == 0) goto L20
            X.1DlI r1 = (X.InterfaceC2269331DlI) r1
            if (r1 == 0) goto L20
            java.lang.String r0 = "onActivityStarted detail so finish live container because is not same task"
            com.ss.android.ugc.aweme.live.multitask.IndependentTaskManager.LIZLLL(r3, r0)
            java.lang.String r0 = "onActivityStarted"
            r1.LLLZZIL(r0)
            goto L20
        Lb8:
            r1 = r2
            goto La4
        Lba:
            android.content.ComponentName r0 = r6.getComponentName()
            java.lang.String r1 = r0.getClassName()
            java.lang.String r0 = "com.ss.android.ugc.aweme.detail.ui.DetailActivity"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L20
            int r1 = r6.getTaskId()
            int r0 = com.ss.android.ugc.aweme.live.multitask.IndependentTaskManager.LIZJ
            if (r1 == r0) goto L20
            if (r0 == r4) goto L20
            goto L9a
        Ld5:
            r1 = r2
            goto L86
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2269341DlJ.onActivityStarted(android.app.Activity):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Activity activity2;
        Intent intent;
        Object objCreateFailure;
        Activity activity3;
        Intrinsics.checkNotNullParameter(activity, "activity");
        IndependentTaskManager independentTaskManager = IndependentTaskManager.LIZ;
        if (MainServiceImpl.createIMainServicebyMonsterPlugin(false).isMainPage(activity)) {
            IndependentTaskManager.LJII = true;
        }
        StringBuilder sb = new StringBuilder("onActivityResumed activity:");
        sb.append(activity);
        sb.append(", lastActivityIsLive:");
        sb.append(IndependentTaskManager.LJ);
        sb.append(", currentLiveActivity: ");
        WeakReference<Activity> weakReference = IndependentTaskManager.LIZLLL;
        Activity activity4 = 0;
        if (weakReference != null) {
            activity2 = weakReference.get();
        } else {
            activity2 = null;
        }
        sb.append(activity2);
        sb.append(", checkIfLaunch:");
        sb.append(IndependentTaskManager.LIZIZ);
        sb.append(", mainPageAlive: ");
        sb.append(IndependentTaskManager.LJII);
        IndependentTaskManager.LIZLLL("IndependentTaskManager", sb.toString());
        if ((IndependentTaskManager.LJ && IndependentTaskManager.LIZIZ) || ((intent = activity.getIntent()) != null && intent.getBooleanExtra("independent_task_need_check_live", false))) {
            if (!(activity instanceof LivePlayShadowActivity)) {
                WeakReference<Activity> weakReference2 = IndependentTaskManager.LIZLLL;
                if (weakReference2 != null && (activity3 = weakReference2.get()) != null) {
                    if (activity3.getIntent() != null) {
                        IndependentTaskManager.LIZLLL("IndependentTaskManager", "onActivityResumed restartActivity:" + activity3.getIntent().getComponent());
                        Intent intent2 = activity3.getIntent();
                        Intent intent3 = activity3.getIntent();
                        if (intent3 != null) {
                            intent3.putExtra("live_start_from_normal_model_flag", true);
                        }
                        intent2.putExtra("live_independent_task_again_flag", true);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent2);
                        IndependentTaskManager.LJIIIZ = true;
                    } else {
                        IndependentTaskManager.LIZLLL("IndependentTaskManager", "onActivityResumed restartActivity failed");
                    }
                } else {
                    IndependentTaskManager.LIZLLL("IndependentTaskManager", "onActivityResumed restartActivity is null");
                }
            }
        } else if (IndependentTaskManager.LIZJ != Integer.MIN_VALUE && !(activity instanceof LivePlayShadowActivity) && activity.getTaskId() != IndependentTaskManager.LIZJ) {
            try {
                WeakReference<Activity> weakReference3 = IndependentTaskManager.LIZLLL;
                if (weakReference3 != null) {
                    activity4 = weakReference3.get();
                }
                if ((activity4 instanceof InterfaceC2269331DlI) && !activity4.isFinishing()) {
                    IndependentTaskManager.LIZLLL("IndependentTaskManager", "onActivityResumed stop live if should");
                    ((InterfaceC2269331DlI) activity4).tryPauseStream("IndependentTask Resume");
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.multitask.IndependentTaskManager$intIndependentContext$listener$1", "oacres33", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                IndependentTaskManager.LIZJ("onActivityResumed stop live if not should failed", thM1869exceptionOrNullimpl);
            }
        }
        IndependentTaskManager.LJ = false;
        IndependentTaskManager.LIZIZ = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Activity activity2;
        InterfaceC2269331DlI interfaceC2269331DlI;
        long jLIZIZ;
        InterfaceC2269331DlI interfaceC2269331DlI2;
        ComponentCallbacks2 componentCallbacks2;
        InterfaceC2269331DlI interfaceC2269331DlI3;
        ILiveInnerDependentTaskHelper liveInnerDependentTaskHelper;
        Intrinsics.checkNotNullParameter(activity, "activity");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityStopped activity:");
        sb.append(activity);
        sb.append(", currentLiveActivity: ");
        IndependentTaskManager independentTaskManager = IndependentTaskManager.LIZ;
        WeakReference<Activity> weakReference = IndependentTaskManager.LIZLLL;
        Long lValueOf = null;
        if (weakReference != null) {
            activity2 = weakReference.get();
        } else {
            activity2 = null;
        }
        sb.append(activity2);
        sb.append(", taskId:");
        sb.append(IndependentTaskManager.LIZJ);
        sb.append(", isAppBackgroud:");
        sb.append(IndependentTaskManager.LJFF);
        sb.append("，mainPageAlive：");
        sb.append(IndependentTaskManager.LJII);
        IndependentTaskManager.LIZLLL("IndependentTaskManager", StringBuilderCache.release(sb));
        if (IndependentTaskManager.LJFF && (activity instanceof LivePlayShadowActivity) && !activity.isFinishing()) {
            IndependentTaskManager.LIZLLL = new WeakReference<>(activity);
            IndependentTaskManager.LIZJ = activity.getTaskId();
            IndependentTaskManager.LJ = true;
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null && (liveInnerDependentTaskHelper = liveService.getLiveInnerDependentTaskHelper()) != null) {
                liveInnerDependentTaskHelper.recordLiveActivityBackGround(activity);
            }
            Intent intent = activity.getIntent();
            if (intent != null) {
                intent.putExtra("live_independent_task_click_enter_flag", true);
                intent.putExtra("live_independent_task_click_model_flag", true);
            }
            Intent intent2 = activity.getIntent();
            if (intent2 != null) {
                intent2.putExtra("live_start_from_normal_model_flag", false);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onActivityStopped is live activity:");
            sb2.append(activity);
            sb2.append(", taskId:");
            sb2.append(IndependentTaskManager.LIZJ);
            sb2.append(", currentRoomId: ");
            WeakReference<Activity> weakReference2 = IndependentTaskManager.LIZLLL;
            if (weakReference2 != null) {
                componentCallbacks2 = (Activity) weakReference2.get();
            } else {
                componentCallbacks2 = null;
            }
            if ((componentCallbacks2 instanceof InterfaceC2269331DlI) && (interfaceC2269331DlI3 = (InterfaceC2269331DlI) componentCallbacks2) != null) {
                lValueOf = Long.valueOf(interfaceC2269331DlI3.LIZIZ());
            }
            sb2.append(lValueOf);
            IndependentTaskManager.LIZLLL("IndependentTaskManager", StringBuilderCache.release(sb2));
        }
        if ((activity instanceof LivePlayShadowActivity) && activity.isFinishing()) {
            if (IndependentTaskManager.LJFF) {
                if ((activity instanceof InterfaceC2269331DlI) && (interfaceC2269331DlI2 = (InterfaceC2269331DlI) activity) != null) {
                    jLIZIZ = interfaceC2269331DlI2.LIZIZ();
                } else {
                    jLIZIZ = -1;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("tryStopPreview event post activity:");
                sb3.append(activity);
                sb3.append(", roomId: ");
                sb3.append(jLIZIZ);
                sb3.append(", mainPageAlive:");
                sb3.append(IndependentTaskManager.LJII);
                IndependentTaskManager.LIZLLL("IndependentTaskManager", StringBuilderCache.release(sb3));
                EventBusWrapper.post(new C0ZUH(Long.valueOf(jLIZIZ)));
            }
            if (!IndependentTaskManager.LJII && (activity instanceof InterfaceC2269331DlI) && (interfaceC2269331DlI = (InterfaceC2269331DlI) activity) != null) {
                interfaceC2269331DlI.LJJLIIIJ();
            }
        }
        IndependentTaskManager.LJIIIZ = false;
    }

    @Override // X.InterfaceC1269100j1N
    public final void LJ(boolean z, boolean z2) {
        IndependentTaskManager independentTaskManager = IndependentTaskManager.LIZ;
        IndependentTaskManager.LJFF = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appEnterBackground background:");
        sb.append(z);
        IndependentTaskManager.LIZLLL("IndependentTaskManager", StringBuilderCache.release(sb));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityCreated activity:");
        sb.append(activity);
        IndependentTaskManager.LIZLLL("IndependentTaskManager", StringBuilderCache.release(sb));
    }
}
