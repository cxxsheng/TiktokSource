package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback;
import com.ss.android.ugc.aweme.legoImp.task.LandingPathCutHookIntentTask;
import com.ss.android.ugc.aweme.legoImp.task.LandingPathCutOnNewIntentListenerTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0iF5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class RunnableC1239160iF5 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Intent a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ Pair c;

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        try {
            RouteMonitorManager routeMonitorManager = RouteMonitorManager.LJIIJJI;
            C1252790ib4 c1252790ib4LJI = routeMonitorManager.LJI();
            if (c1252790ib4LJI != null) {
                str = c1252790ib4LJI.LIZ;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                C1250890iY0.LJIIIIZZ(LandingPathCutHookIntentTask.d, str);
            }
            C1251120iYN c1251120iYN = C1251150iYQ.LIZLLL;
            Uri data = LandingPathCutHookIntentTask.d.getData();
            if (data != null && c1251120iYN != null) {
                c1251120iYN.LJFF = data.toString();
            }
            Intent intent = this.a;
            if (intent != null) {
                intent.addFlags(268435456);
                Context context = this.b;
                Intent intent2 = this.a;
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent2);
                C1252820ib7 c1252820ib7LJIIIIZZ = routeMonitorManager.LJIIIIZZ(intent2);
                if (c1252820ib7LJIIIIZZ != null) {
                    c1252820ib7LJIIIIZZ.LJJII(C1253110iba.LIZIZ);
                    HashMap map = new HashMap();
                    map.put("deeplink_totally_cut", Boolean.TRUE);
                    c1252820ib7LJIIIIZZ.LJI(map);
                    c1252820ib7LJIIIIZZ.LJIIJ();
                }
                LandingPathCutHookIntentTask.b.set(true);
            } else if (((Boolean) this.c.second).booleanValue()) {
                LandingPathCutHookIntentTask.c.handleUriV2();
                ApplicationHolder.getApplication().registerActivityLifecycleCallbacks(new LifecycleAutoRegisterCallback() { // from class: X.0iF6
                    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
                    public final /* synthetic */ int getPriority() {
                        return LifecycleAutoRegisterCallback.CC.$default$getPriority(this);
                    }

                    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
                    public final /* synthetic */ boolean isEnable() {
                        return LifecycleAutoRegisterCallback.CC.$default$isEnable(this);
                    }

                    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
                    public final /* synthetic */ void onActivityDestroyed(Activity activity) {
                        LifecycleAutoRegisterCallback.CC.$default$onActivityDestroyed(this, activity);
                    }

                    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
                    public final /* synthetic */ void onActivityPaused(Activity activity) {
                        LifecycleAutoRegisterCallback.CC.$default$onActivityPaused(this, activity);
                    }

                    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
                    public final /* synthetic */ void onActivityResumed(Activity activity) {
                        LifecycleAutoRegisterCallback.CC.$default$onActivityResumed(this, activity);
                    }

                    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
                    public final /* synthetic */ void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                        LifecycleAutoRegisterCallback.CC.$default$onActivitySaveInstanceState(this, activity, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
                    public final /* synthetic */ void onActivityStarted(Activity activity) {
                        LifecycleAutoRegisterCallback.CC.$default$onActivityStarted(this, activity);
                    }

                    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
                    public final /* synthetic */ void onActivityStopped(Activity activity) {
                        LifecycleAutoRegisterCallback.CC.$default$onActivityStopped(this, activity);
                    }

                    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
                    public final /* synthetic */ void onAppEnterBackGround(Activity activity) {
                        LifecycleAutoRegisterCallback.CC.$default$onAppEnterBackGround(this, activity);
                    }

                    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback
                    public final /* synthetic */ void onAppEnterForeground(Activity activity) {
                        LifecycleAutoRegisterCallback.CC.$default$onAppEnterForeground(this, activity);
                    }

                    @Override // com.ss.android.ugc.aweme.autoregister.runtime.LifecycleAutoRegisterCallback, android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityCreated(Activity activity, Bundle bundle) {
                        AtomicInteger atomicInteger = LandingPathCutHookIntentTask.a;
                        if (atomicInteger.get() == 4) {
                            LandingPathCutHookIntentTask.b.set(true);
                            LandingPathCutOnNewIntentListenerTask.LIZ(LandingPathCutOnNewIntentListenerTask.a);
                            C1252820ib7 c1252820ib7LJII = RouteMonitorManager.LJIIJJI.LJII(activity);
                            if (c1252820ib7LJII != null) {
                                c1252820ib7LJII.LJJII(C1253110iba.LIZIZ);
                                HashMap map2 = new HashMap();
                                map2.put("deeplink_totally_cut", Boolean.TRUE);
                                c1252820ib7LJII.LJI(map2);
                                c1252820ib7LJII.LJIIJ();
                            }
                            atomicInteger.compareAndSet(4, 5);
                        }
                    }
                });
            }
            LandingPathCutHookIntentTask.LIZJ(this.b);
            LandingPathCutHookIntentTask.a.compareAndSet(2, 3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.LandingPathCutHookIntentTask$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
            LandingPathCutHookIntentTask.a.compareAndSet(2, 1);
        }
    }

    public RunnableC1239160iF5(Intent intent, Context context, Pair pair) {
        this.a = intent;
        this.b = context;
        this.c = pair;
    }
}
