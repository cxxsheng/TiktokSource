package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.ComponentType;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import com.ss.android.ugc.route_monitor.api.RouteResult;
import com.ss.android.ugc.route_monitor.impl.PresetStageEnum;
import com.ss.android.ugc.route_monitor.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0ib4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252790ib4 {
    public volatile String LIZ;
    public final Lazy LIZIZ;
    public final HashMap<String, InterfaceC1253160ibf> LIZJ;
    public final ExecutorService LIZLLL;
    public final ConcurrentHashMap<Integer, String> LJ;
    public final boolean LJFF = false;

    public C1252790ib4() {
        C1253220ibl.c.LIZ(new InterfaceC454340Hkz() { // from class: X.0ibH
            @Override // X.InterfaceC454340Hkz
            public final void LJIILL(Activity activity) {
                Iterator it = ((ArrayList) C1252660iar.LJ()).iterator();
                while (it.hasNext()) {
                    C1252820ib7 c1252820ib7 = (C1252820ib7) it.next();
                    if (!c1252820ib7.LJIILJJIL) {
                        c1252820ib7.LJIJJLI.LIZJ(false);
                    }
                }
            }
        });
        C1253220ibl.d.LIZ(new InterfaceC1253200ibj() { // from class: X.0ibB
            @Override // X.InterfaceC1253200ibj
            public final void enterBackground() {
                ((Runnable) this.a.LIZIZ.getValue()).run();
                Iterator it = ((ArrayList) C1252660iar.LJ()).iterator();
                while (it.hasNext()) {
                    C1252820ib7 c1252820ib7 = (C1252820ib7) it.next();
                    if (!c1252820ib7.LJIILJJIL) {
                        C1252830ib8 c1252830ib8 = c1252820ib7.LJIJJLI;
                        synchronized (c1252830ib8) {
                            c1252830ib8.LJ = false;
                            c1252830ib8.LJIIJ(false);
                            c1252830ib8.LIZ.add(new C1252970ibM(SystemClock.uptimeMillis()));
                        }
                    }
                }
            }
        });
        C1253220ibl.e.LIZ(new C1253090ibY() { // from class: X.0ibF
            @Override // X.C1253270ibq, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Iterator it = ((ArrayList) C1252660iar.LJ()).iterator();
                while (it.hasNext()) {
                    C1252820ib7 c1252820ib7 = (C1252820ib7) it.next();
                    if (!c1252820ib7.LJIILJJIL) {
                        c1252820ib7.LJIJJLI.LIZ(activity, "onDestroyed");
                    }
                }
            }

            @Override // X.C1253270ibq, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Iterator it = ((ArrayList) C1252660iar.LJ()).iterator();
                while (it.hasNext()) {
                    C1252820ib7 c1252820ib7 = (C1252820ib7) it.next();
                    if (!c1252820ib7.LJIILJJIL) {
                        c1252820ib7.LJIJJLI.LIZ(activity, "onPaused");
                    }
                }
            }

            @Override // X.C1253270ibq, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Iterator it = ((ArrayList) C1252660iar.LJ()).iterator();
                while (it.hasNext()) {
                    C1252820ib7 c1252820ib7 = (C1252820ib7) it.next();
                    if (!c1252820ib7.LJIILJJIL) {
                        c1252820ib7.LJIJJLI.LIZ(activity, "onResumed");
                    }
                }
            }

            @Override // X.C1253270ibq, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStarted(Activity activity) {
                Iterator it = ((ArrayList) C1252660iar.LJ()).iterator();
                while (it.hasNext()) {
                    C1252820ib7 c1252820ib7 = (C1252820ib7) it.next();
                    if (!c1252820ib7.LJIILJJIL) {
                        c1252820ib7.LJIJJLI.LIZ(activity, "onStarted");
                    }
                }
            }

            @Override // X.C1253270ibq, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityStopped(Activity activity) {
                Iterator it = ((ArrayList) C1252660iar.LJ()).iterator();
                while (it.hasNext()) {
                    C1252820ib7 c1252820ib7 = (C1252820ib7) it.next();
                    if (!c1252820ib7.LJIILJJIL) {
                        c1252820ib7.LJIJJLI.LIZ(activity, "onStopped");
                    }
                }
            }

            @Override // X.C1253270ibq, android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Iterator it = ((ArrayList) C1252660iar.LJ()).iterator();
                while (it.hasNext()) {
                    C1252820ib7 c1252820ib7 = (C1252820ib7) it.next();
                    if (!c1252820ib7.LJIILJJIL) {
                        c1252820ib7.LJIJJLI.LIZ(activity, "onCreated");
                    }
                }
            }
        });
        this.LIZ = "";
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 238));
        this.LIZJ = new HashMap<>();
        this.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        this.LJ = new ConcurrentHashMap<>();
    }

    public final void LIZIZ(final Runnable runnable) {
        if (this.LJFF) {
            this.LIZLLL.execute(new Runnable() { // from class: X.02V4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        runnable.run();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.route_in.RouteInMonitor$execAction$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Logger.LIZJ.LIZ(th);
                    }
                }
            });
        } else {
            runnable.run();
        }
    }

    public final String LIZJ(Activity activity) {
        if (activity == null) {
            return "";
        }
        if (this.LJFF) {
            String str = this.LJ.get(Integer.valueOf(activity.hashCode()));
            if (str != null) {
                return str;
            }
        } else {
            String strLJ = C1250890iY0.LJ(activity.getIntent());
            if (strLJ.length() == 0) {
                String str2 = this.LJ.get(Integer.valueOf(activity.hashCode()));
                if (str2 != null) {
                    return str2;
                }
            } else {
                return strLJ;
            }
        }
        return "";
    }

    public final void LJII(Activity activity, String str) {
        this.LJ.put(Integer.valueOf(activity.hashCode()), str);
        if (!this.LJFF) {
            C1250890iY0.LJIIIIZZ(activity.getIntent(), str);
        }
    }

    public static void LIZ(C958940ax7 c958940ax7, boolean z) {
        if (RouteMonitorManager.LJIIJJI.LJ().LJIILL().LJIIJ) {
            Iterator it = ((ArrayList) C1252660iar.LJ()).iterator();
            while (it.hasNext()) {
                C1252820ib7 c1252820ib7 = (C1252820ib7) it.next();
                if (!c1252820ib7.LJIILJJIL) {
                    c1252820ib7.LIZ(c958940ax7);
                    c1252820ib7.LJIJJ = z;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, android.content.Intent] */
    public final void LIZLLL(final Activity activity, final boolean z) {
        if (z) {
            String strLJ = C1250890iY0.LJ(activity.getIntent());
            if (strLJ.length() > 0) {
                LJII(activity, strLJ);
            }
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        if (z) {
            objectRef.element = new Intent(activity.getIntent());
        }
        LIZIZ(new Runnable() { // from class: X.0iYj
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:35:0x0115  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 280
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1251340iYj.run():void");
            }
        });
    }

    public static C1252820ib7 LJI(C1251120iYN c1251120iYN, boolean z) {
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("makeNewSingleRouteStack() called with: launchInfo = ");
        sb.append(c1251120iYN);
        logger.i("RouteInMonitor", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("RouteInMonitor-");
        boolean z2 = false;
        sb2.append(C1250890iY0.LJII(false));
        String strRelease = StringBuilderCache.release(sb2);
        C1253130ibc c1253130ibc = C1253130ibc.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("newSingleRouteMonitor() called with: session = ");
        sb3.append(strRelease);
        sb3.append(", launchInfo = ");
        sb3.append(c1251120iYN);
        sb3.append(", routeMonitorData = ");
        sb3.append(c1253130ibc);
        logger.i("RouteStackManager", StringBuilderCache.release(sb3));
        C1252820ib7 c1252820ib7 = new C1252820ib7(strRelease, c1251120iYN);
        c1252820ib7.LIZIZ = RouteMonitorManager.LJIIJJI.LJ().LJIILJJIL(c1251120iYN);
        final String str = c1252820ib7.LJJI;
        C1252660iar.LIZ.put(str, c1252820ib7);
        C1250900iY1.LIZ().LJJII(c1252820ib7);
        long jUptimeMillis = c1252820ib7.LIZIZ;
        long jLIZJ = C1250900iY1.LIZ().LIZJ(c1252820ib7);
        if (z && jLIZJ != 0) {
            jUptimeMillis = c1252820ib7.LIZIZ - (SystemClock.uptimeMillis() - jLIZJ);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("delayTime ");
        sb4.append(jUptimeMillis);
        logger.i("RouteStackManager", StringBuilderCache.release(sb4));
        C305600Brf.LIZ(new Runnable() { // from class: X.0ibA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C1252820ib7 c1252820ib7LIZJ = C1252660iar.LIZJ(str);
                    if (c1252820ib7LIZJ != null) {
                        RouteResult routeResult = c1252820ib7LIZJ.LJI;
                        Logger logger2 = Logger.LIZJ;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("defaultTryReportTimeout() called, routeResult = ");
                        sb5.append(routeResult);
                        logger2.i("SingleRouteStack", StringBuilderCache.release(sb5));
                        if (routeResult == RouteResult.UNDEFINED || routeResult.isTimeout()) {
                            c1252820ib7LIZJ.LJJI();
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.route_in.RouteStackManager$newSingleRouteMonitor$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Logger logger3 = Logger.LIZJ;
                    String message = th.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    logger3.e("RouteStackManager", message, th);
                }
            }
        }, jUptimeMillis);
        if (!c1251120iYN.LJ() && (c1251120iYN.LIZJ || !c1251120iYN.LIZLLL())) {
            z2 = true;
        }
        c1252820ib7.LIZ = z2;
        return c1252820ib7;
    }

    public final void LJFF(Application application, C1251120iYN c1251120iYN) {
        boolean zIsEmpty;
        C1251150iYQ.LIZJ(c1251120iYN);
        if (c1251120iYN.LJIIIIZZ != ComponentType.ACTIVITY && !C1250890iY0.LJFF()) {
            TransmitHandler transmitHandler = C305600Brf.LIZ;
            C305600Brf.LIZ((Runnable) this.LIZIZ.getValue(), 8000L);
            Logger.LIZJ.i("RouteInMonitor", "updateColdBootLaunchMode() called has launch activity message = false");
        }
        if (!C1253790icg.LIZIZ.LIZIZ() || !c1251120iYN.LJ()) {
            C1252820ib7 c1252820ib7LJI = LJI(c1251120iYN, true);
            this.LIZ = c1252820ib7LJI.LJJI;
            synchronized (c1252820ib7LJI.LJII) {
                zIsEmpty = c1252820ib7LJI.LJII.isEmpty();
            }
            if (zIsEmpty) {
                Long lValueOf = Long.valueOf(RouteMonitorManager.LJIIJJI.LJ().LIZJ(c1252820ib7LJI));
                if (lValueOf.longValue() != 0) {
                    long jLongValue = lValueOf.longValue();
                    String strLJIILIIL = c1252820ib7LJI.LJIILIIL();
                    String name = application.getClass().getName();
                    Intrinsics.checkExpressionValueIsNotNull(name, "app.javaClass.name");
                    C1253070ibW c1253070ibW = new C1253070ibW(strLJIILIIL, name, PresetStageEnum.APPLICATION_ATTACH_BASE_CONTEXT_START);
                    c1253070ibW.LIZJ = jLongValue;
                    c1252820ib7LJI.LIZJ = jLongValue;
                    c1252820ib7LJI.LJII(c1253070ibW);
                }
            }
            String strLJIILIIL2 = c1252820ib7LJI.LJIILIIL();
            String name2 = application.getClass().getName();
            Intrinsics.checkExpressionValueIsNotNull(name2, "app.javaClass.name");
            c1252820ib7LJI.LJII(new C1253070ibW(strLJIILIIL2, name2, PresetStageEnum.APPLICATION_ON_CREATE_START));
        }
    }

    public final String LJ(Context context, final Intent intent, final ResolveInfo resolveInfo) {
        String strLIZJ;
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("putRouteSessionForStartActivity() called with: context = ");
        sb.append(context);
        sb.append(", intent = ");
        sb.append(intent);
        logger.i("RouteInMonitor", StringBuilderCache.release(sb));
        final String str = "";
        if (intent != null && context != null) {
            if (!(context instanceof Activity)) {
                strLIZJ = "";
            } else {
                strLIZJ = LIZJ((Activity) context);
            }
            C1252820ib7 c1252820ib7LIZJ = C1252660iar.LIZJ(strLIZJ);
            int size = C1252660iar.LIZ.size();
            if (c1252820ib7LIZJ == null && size == 1) {
                c1252820ib7LIZJ = (C1252820ib7) ((ArrayList) C1252660iar.LJ()).get(0);
                strLIZJ = c1252820ib7LIZJ.LJJI;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("putRouteSessionForStartActivity called, got routeSession = ");
            sb2.append(strLIZJ);
            logger.i("RouteInMonitor", StringBuilderCache.release(sb2));
            if (c1252820ib7LIZJ != null && !c1252820ib7LIZJ.LJIILJJIL) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("putRouteSessionForStartActivity succeed with: session = ");
                sb3.append(strLIZJ);
                logger.i("RouteInMonitor", StringBuilderCache.release(sb3));
                C1250890iY0.LJIIIIZZ(intent, strLIZJ);
                str = strLIZJ;
            } else {
                LIZ(new C958940ax7("", PresetStageEnum.SESSION_INTERRUPTION.getStageName(), MapsKt__MapsKt.mapOf(TuplesKt.to("context_name", context.getClass().getName()), TuplesKt.to("intent", intent.toString()), TuplesKt.to("current_route_page_stack_size", String.valueOf(size)))), true);
            }
        }
        LIZIZ(new Runnable() { // from class: X.0ib5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object objCreateFailure;
                Bundle extras;
                AbstractC1252760ib1 abstractC1252760ib1LIZ = C1250900iY1.LIZ();
                Intent intent2 = intent;
                abstractC1252760ib1LIZ.getClass();
                ActivityInfo activityInfo = null;
                if (intent2 == null) {
                    objCreateFailure = null;
                } else {
                    try {
                        objCreateFailure = (ActivityInfo) intent2.getParcelableExtra("target_activityinfo");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.api.IHostAbility", "getTargetActivityInfoForPlugin", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                }
                Result.m1866constructorimpl(objCreateFailure);
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                ActivityInfo activityInfo2 = (ActivityInfo) objCreateFailure;
                Logger logger2 = Logger.LIZJ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("handleExecStartActivity ");
                sb4.append(intent);
                sb4.append(" extras ");
                Intent intent3 = intent;
                if (intent3 != null) {
                    extras = intent3.getExtras();
                } else {
                    extras = null;
                }
                sb4.append(extras);
                logger2.i("RouteInMonitor", StringBuilderCache.release(sb4));
                C1252820ib7 c1252820ib7LIZJ2 = C1252660iar.LIZJ(str);
                if (c1252820ib7LIZJ2 != null) {
                    if (activityInfo2 != null) {
                        activityInfo = activityInfo2;
                    } else {
                        ResolveInfo resolveInfo2 = resolveInfo;
                        if (resolveInfo2 != null) {
                            activityInfo = resolveInfo2.activityInfo;
                        }
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("execStartTransitionActivity() called with: undertakePageInfo = ");
                    sb5.append(activityInfo);
                    logger2.i("SingleRouteStack", StringBuilderCache.release(sb5));
                    if (activityInfo != null) {
                        if (RouteMonitorManager.LJIIJJI.LJ().LJIILL().LJIIJ) {
                            c1252820ib7LIZJ2.LIZ(new C958940ax7("", "execStartTransitionActivity", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("execStarTransitionActivity", activityInfo.name))));
                        }
                        AbstractC1253150ibe abstractC1253150ibe = c1252820ib7LIZJ2.LJJII;
                        if (Intrinsics.areEqual(abstractC1253150ibe, C1253130ibc.LIZIZ)) {
                            if (!c1252820ib7LIZJ2.LJIIJ) {
                                c1252820ib7LIZJ2.LJIIL.add(activityInfo.name);
                            }
                            c1252820ib7LIZJ2.LJJIIJ(activityInfo);
                            return;
                        }
                        if (abstractC1253150ibe instanceof C1253110iba) {
                            if (c1252820ib7LIZJ2.LJIIJ) {
                                return;
                            }
                            c1252820ib7LIZJ2.LJIIL.add(activityInfo.name);
                            c1252820ib7LIZJ2.LJJIIJ(activityInfo);
                            return;
                        }
                        if (abstractC1253150ibe instanceof C1252880ibD) {
                            if (((ArrayList) c1252820ib7LIZJ2.LJIIJJI()).size() != ((C1252880ibD) abstractC1253150ibe).LIZIZ - 1) {
                                return;
                            }
                            c1252820ib7LIZJ2.LJJIIJ(activityInfo);
                        } else {
                            if (!(abstractC1253150ibe instanceof C1252870ibC) || ((ArrayList) c1252820ib7LIZJ2.LJIIJJI()).size() < ((C1252870ibC) abstractC1253150ibe).LIZIZ - 1) {
                                return;
                            }
                            c1252820ib7LIZJ2.LJJIIJ(activityInfo);
                        }
                    }
                }
            }
        });
        return str;
    }

    public final void LJIIIIZZ(Activity activity, String str, boolean z, boolean z2) {
        C1252820ib7 c1252820ib7LIZJ;
        boolean zLJII;
        C1253070ibW c1253070ibW;
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryAddActivityOnCreateStage() called with: routeSession = ");
        sb.append(str);
        sb.append(", isOnNewIntent = ");
        sb.append(z);
        sb.append(", activity = ");
        sb.append(activity);
        sb.append(", isStart = ");
        sb.append(z2);
        logger.i("RouteInMonitor", StringBuilderCache.release(sb));
        boolean zLIZ = false;
        if (str.length() != 0 && (c1252820ib7LIZJ = C1252660iar.LIZJ(str)) != null) {
            if (!c1252820ib7LIZJ.LJIILJJIL) {
                String activityClassName = activity.getClass().getName();
                RouteMonitorManager routeMonitorManager = RouteMonitorManager.LJIIJJI;
                routeMonitorManager.getClass();
                String name = activity.getClass().getName();
                Intrinsics.checkExpressionValueIsNotNull(name, "activity::class.java.name");
                if (routeMonitorManager.LJ().LJIIL().contains(name) && c1252820ib7LIZJ.LJJIFFI.LJFF()) {
                    if (z2) {
                        String strLJIILIIL = c1252820ib7LIZJ.LJIILIIL();
                        Intrinsics.checkExpressionValueIsNotNull(activityClassName, "activityClassName");
                        c1253070ibW = new C1253070ibW(strLJIILIIL, activityClassName, PresetStageEnum.PUSH_ACTIVITY_ON_CREATE_START);
                    } else {
                        String strLJIILIIL2 = c1252820ib7LIZJ.LJIILIIL();
                        Intrinsics.checkExpressionValueIsNotNull(activityClassName, "activityClassName");
                        c1253070ibW = new C1253070ibW(strLJIILIIL2, activityClassName, PresetStageEnum.PUSH_ACTIVITY_ON_CREATE_END);
                    }
                } else if (routeMonitorManager.LJIILIIL(activity)) {
                    if (z2) {
                        String strLJIILIIL3 = c1252820ib7LIZJ.LJIILIIL();
                        Intrinsics.checkExpressionValueIsNotNull(activityClassName, "activityClassName");
                        c1253070ibW = new C1253070ibW(strLJIILIIL3, activityClassName, PresetStageEnum.DEEPLINK_ACTIVITY_ON_CREATE_START);
                    } else {
                        String strLJIILIIL4 = c1252820ib7LIZJ.LJIILIIL();
                        Intrinsics.checkExpressionValueIsNotNull(activityClassName, "activityClassName");
                        c1253070ibW = new C1253070ibW(strLJIILIIL4, activityClassName, PresetStageEnum.DEEPLINK_ACTIVITY_ON_CREATE_END);
                    }
                } else if (c1252820ib7LIZJ.LJIIIIZZ(activity)) {
                    if (z2) {
                        String strLJIILIIL5 = c1252820ib7LIZJ.LJIILIIL();
                        Intrinsics.checkExpressionValueIsNotNull(activityClassName, "activityClassName");
                        c1253070ibW = new C1253070ibW(strLJIILIIL5, activityClassName, PresetStageEnum.TRANSITION_PAGE_ON_CREATE_START);
                    } else {
                        String strLJIILIIL6 = c1252820ib7LIZJ.LJIILIIL();
                        Intrinsics.checkExpressionValueIsNotNull(activityClassName, "activityClassName");
                        c1253070ibW = new C1253070ibW(strLJIILIIL6, activityClassName, PresetStageEnum.TRANSITION_PAGE_ON_CREATE_END);
                    }
                } else {
                    zLJII = false;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("addActivityCreateStage() called with: activity = ");
                    sb2.append(activity);
                    sb2.append(", isOnNewIntent = ");
                    sb2.append(z);
                    sb2.append(", isStart = ");
                    sb2.append(z2);
                    sb2.append(", addStageResult = ");
                    sb2.append(zLJII);
                    logger.i("SingleRouteStack", StringBuilderCache.release(sb2));
                }
                if (!c1252820ib7LIZJ.LJIILJJIL) {
                    C1251840iZX c1251840iZX = new C1251840iZX(activity, "onCreate");
                    if (!c1252820ib7LIZJ.LJIILIIL.contains(c1251840iZX)) {
                        c1252820ib7LIZJ.LJIILIIL.add(c1251840iZX);
                    }
                }
                ((ConcurrentHashMap) c1253070ibW.LJII).put("is_on_new_intent", Boolean.valueOf(z));
                zLJII = c1252820ib7LIZJ.LJII(c1253070ibW);
                StringBuilder sb22 = StringBuilderCache.get();
                sb22.append("addActivityCreateStage() called with: activity = ");
                sb22.append(activity);
                sb22.append(", isOnNewIntent = ");
                sb22.append(z);
                sb22.append(", isStart = ");
                sb22.append(z2);
                sb22.append(", addStageResult = ");
                sb22.append(zLJII);
                logger.i("SingleRouteStack", StringBuilderCache.release(sb22));
            }
            if (c1252820ib7LIZJ.LJIILLIIL()) {
                String name2 = activity.getClass().getName();
                Intrinsics.checkExpressionValueIsNotNull(name2, "activity.javaClass.name");
                synchronized (this.LIZJ) {
                    InterfaceC1253160ibf interfaceC1253160ibf = this.LIZJ.get(activity.getClass().getName());
                    if (interfaceC1253160ibf != null) {
                        zLIZ = interfaceC1253160ibf.LIZ();
                    }
                }
                ((ConcurrentHashMap) c1252820ib7LIZJ.LJIIZILJ).put(name2, Boolean.valueOf(zLIZ));
            }
        }
    }
}
