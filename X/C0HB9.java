package X;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.route_monitor.impl.route_out.AppLifeMonitor$cleanResumeActivityList$1;
import com.ss.android.ugc.route_monitor.utils.Logger;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HB9, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HB9 {
    public static final IntentFilter LIZIZ;
    public static String LIZJ;
    public static boolean LIZLLL;
    public static final ScheduledExecutorService LJ;
    public static long LJFF;
    public static final C0HB9 LJI = new C0HB9();
    public static final C440860HAj LIZ = new BroadcastReceiver() { // from class: X.0HAj
        public AsyncContext _async_context;

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                LIZ(intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public static void LIZ(Intent intent) {
            String stringExtra;
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            if (!AppMonitor.INSTANCE.isAppBackground()) {
                if (intent != null) {
                    if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                        PlayerJatoHelper.onReceiverReceive();
                    }
                } else {
                    return;
                }
            } else if (intent == null) {
                return;
            }
            String action = intent.getAction();
            if (action != null) {
                int iHashCode = action.hashCode();
                if (iHashCode != -2128145023) {
                    if (iHashCode != -1454123155) {
                        if (iHashCode == -403228793 && action.equals("android.intent.action.CLOSE_SYSTEM_DIALOGS") && (stringExtra = intent.getStringExtra(MiPushCommandMessage.KEY_REASON)) != null && (!Intrinsics.areEqual(stringExtra, ""))) {
                            if (Intrinsics.areEqual("homekey", stringExtra)) {
                                C0HB9.LIZJ = "home";
                                return;
                            } else if (Intrinsics.areEqual("recentapps", stringExtra)) {
                                C0HB9.LIZJ = "recentapps";
                                return;
                            } else {
                                if (!Intrinsics.areEqual("fs_gesture", stringExtra)) {
                                    return;
                                }
                                C0HB9.LIZJ = "home_gesture";
                                return;
                            }
                        }
                        return;
                    }
                    action.equals("android.intent.action.SCREEN_ON");
                    return;
                }
                if (!action.equals("android.intent.action.SCREEN_OFF")) {
                    return;
                }
                C0HB9.LIZJ = "screen_off";
            }
        }
    };

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0HAj] */
    static {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        LIZIZ = intentFilter;
        LIZJ = "common";
        LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor();
    }

    public final void LIZ(final Application application, final boolean z, long j) {
        synchronized (this) {
            if (LIZLLL) {
                Logger logger = Logger.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("double call init() with: app = ");
                sb.append(application);
                logger.i("UgUserBackMonitor", StringBuilderCache.release(sb));
                return;
            }
            LIZLLL = true;
            LJ.schedule(new Runnable() { // from class: X.0HJd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C440860HAj c440860HAj = C0HB9.LIZ;
                    final Application application2 = application;
                    boolean z2 = z;
                    PublishSubject<C443200HJj> publishSubject = C2362431HTa.LIZ;
                    application2.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.1HTZ
                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityDestroyed(Activity activity) {
                            PublishSubject<C443200HJj> publishSubject2 = C2362431HTa.LIZ;
                            C2362431HTa.LJFF.onNext(activity);
                            if (C2362431HTa.LJIIJJI == 0) {
                                C2362431HTa.LJIIIIZZ.onNext(application2);
                            }
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityPaused(Activity activity) {
                            C2362441HTb c2362441HTb = C2362431HTa.LJIIL;
                            CollectionsKt__MutableCollectionsKt.removeAll((List) C2362431HTa.LJIILJJIL, (Function1) new AppLifeMonitor$cleanResumeActivityList$1(activity));
                            C2362431HTa.LIZLLL.onNext(activity);
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityResumed(Activity activity) {
                            if (C2362431HTa.LJIIL != null && activity != null) {
                                new WeakReference(activity);
                                C2362431HTa.LJIILIIL = new WeakReference<>(activity);
                            }
                            List<WeakReference<Activity>> list = C2362431HTa.LJIILJJIL;
                            CollectionsKt__MutableCollectionsKt.removeAll((List) list, (Function1) new AppLifeMonitor$cleanResumeActivityList$1(activity));
                            ((ArrayList) list).add(new WeakReference(activity));
                            C2362431HTa.LIZJ.onNext(activity);
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityStarted(Activity activity) {
                            PublishSubject<C443200HJj> publishSubject2 = C2362431HTa.LIZ;
                            int i = C2362431HTa.LJIIJJI + 1;
                            C2362431HTa.LJIIJJI = i;
                            if (i == 1) {
                                C2362431HTa.LJIIJ = false;
                                System.currentTimeMillis();
                                C2362431HTa.LJII.onNext(Boolean.valueOf(C2362431HTa.LJIIJ));
                            }
                            C2362431HTa.LIZIZ.onNext(activity);
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityStopped(Activity activity) {
                            PublishSubject<C443200HJj> publishSubject2 = C2362431HTa.LIZ;
                            int i = C2362431HTa.LJIIJJI - 1;
                            C2362431HTa.LJIIJJI = i;
                            if (i == 0) {
                                C2362431HTa.LJIIJ = true;
                                System.currentTimeMillis();
                                C2362431HTa.LJII.onNext(Boolean.valueOf(C2362431HTa.LJIIJ));
                            }
                            C2362431HTa.LJ.onNext(activity);
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                            PublishSubject<C443200HJj> publishSubject2 = C2362431HTa.LIZ;
                            C2362431HTa.LJI.onNext(new C443200HJj(activity, bundle));
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityCreated(Activity activity, Bundle bundle) {
                            Window window = activity.getWindow();
                            Intrinsics.checkExpressionValueIsNotNull(window, "activity.window");
                            Window window2 = activity.getWindow();
                            Intrinsics.checkExpressionValueIsNotNull(window2, "activity.window");
                            Window.Callback callback = window2.getCallback();
                            Intrinsics.checkExpressionValueIsNotNull(callback, "activity.window.callback");
                            window.setCallback(new Window.Callback(callback) { // from class: X.0zcm
                                public final Window.Callback a;

                                @Override // android.view.Window.Callback
                                public final void onAttachedToWindow() {
                                    this.a.onAttachedToWindow();
                                }

                                @Override // android.view.Window.Callback
                                public final void onContentChanged() {
                                    this.a.onContentChanged();
                                }

                                @Override // android.view.Window.Callback
                                public final void onDetachedFromWindow() {
                                    this.a.onDetachedFromWindow();
                                }

                                @Override // android.view.Window.Callback
                                public final boolean onSearchRequested() {
                                    return this.a.onSearchRequested();
                                }

                                {
                                    this.a = callback;
                                }

                                @Override // android.view.Window.Callback
                                public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
                                    return this.a.dispatchGenericMotionEvent(motionEvent);
                                }

                                @Override // android.view.Window.Callback
                                public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
                                    return this.a.dispatchKeyShortcutEvent(keyEvent);
                                }

                                @Override // android.view.Window.Callback
                                public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
                                    return this.a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
                                }

                                @Override // android.view.Window.Callback
                                public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
                                    return this.a.dispatchTouchEvent(motionEvent);
                                }

                                @Override // android.view.Window.Callback
                                public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
                                    return this.a.dispatchTrackballEvent(motionEvent);
                                }

                                @Override // android.view.Window.Callback
                                public final void onActionModeFinished(ActionMode actionMode) {
                                    this.a.onActionModeFinished(actionMode);
                                }

                                @Override // android.view.Window.Callback
                                public final void onActionModeStarted(ActionMode actionMode) {
                                    this.a.onActionModeStarted(actionMode);
                                }

                                @Override // android.view.Window.Callback
                                public final View onCreatePanelView(int i) {
                                    return this.a.onCreatePanelView(i);
                                }

                                @Override // android.view.Window.Callback
                                public final boolean onSearchRequested(SearchEvent searchEvent) {
                                    return this.a.onSearchRequested(searchEvent);
                                }

                                @Override // android.view.Window.Callback
                                public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
                                    this.a.onWindowAttributesChanged(layoutParams);
                                }

                                @Override // android.view.Window.Callback
                                public final void onWindowFocusChanged(boolean z3) {
                                    this.a.onWindowFocusChanged(z3);
                                }

                                @Override // android.view.Window.Callback
                                public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback2) {
                                    return this.a.onWindowStartingActionMode(callback2);
                                }

                                @Override // android.view.Window.Callback
                                public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
                                    if (keyEvent != null && keyEvent.getKeyCode() == 4) {
                                        PublishSubject<C443200HJj> publishSubject2 = C2362431HTa.LIZ;
                                        C2362431HTa.LJIIIZ.onNext(Boolean.TRUE);
                                    }
                                    return this.a.dispatchKeyEvent(keyEvent);
                                }

                                @Override // android.view.Window.Callback
                                public final boolean onCreatePanelMenu(int i, Menu menu) {
                                    return this.a.onCreatePanelMenu(i, menu);
                                }

                                @Override // android.view.Window.Callback
                                public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
                                    return this.a.onMenuItemSelected(i, menuItem);
                                }

                                @Override // android.view.Window.Callback
                                public final boolean onMenuOpened(int i, Menu menu) {
                                    return this.a.onMenuOpened(i, menu);
                                }

                                @Override // android.view.Window.Callback
                                public final void onPanelClosed(int i, Menu menu) {
                                    this.a.onPanelClosed(i, menu);
                                }

                                @Override // android.view.Window.Callback
                                public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback2, int i) {
                                    return this.a.onWindowStartingActionMode(callback2, i);
                                }

                                @Override // android.view.Window.Callback
                                public final boolean onPreparePanel(int i, View view, Menu menu) {
                                    return this.a.onPreparePanel(i, view, menu);
                                }
                            });
                            PublishSubject<C443200HJj> publishSubject2 = C2362431HTa.LIZ;
                            C2362431HTa.LIZ.onNext(new C443200HJj(activity, bundle));
                        }
                    });
                    C443150HJe c443150HJe = C443160HJf.d;
                    if (C443160HJf.c == null) {
                        synchronized (c443150HJe) {
                            if (C443160HJf.c == null) {
                                try {
                                    C443160HJf c443160HJf = new C443160HJf();
                                    LifecycleOwner lifecycleOwner = ProcessLifecycleOwner.get();
                                    Intrinsics.checkExpressionValueIsNotNull(lifecycleOwner, "ProcessLifecycleOwner.get()");
                                    lifecycleOwner.getLifecycle().addObserver(c443160HJf);
                                    C443160HJf.c = c443160HJf;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.route_monitor.im.route_out.AppLifecycleListener$Companion", "in", "java/lang/Exception", ProfileManager.VERSION);
                                    throw e;
                                }
                            }
                        }
                    }
                    C443160HJf c443160HJf2 = C443160HJf.c;
                    if (c443160HJf2 != null) {
                        c443160HJf2.b.subscribe(new C443170HJg(c443160HJf2, z2));
                        Observable<Boolean> observableShare = C2362431HTa.LJIIIZ.share();
                        Intrinsics.checkExpressionValueIsNotNull(observableShare, "appBackSubject.share()");
                        observableShare.subscribe(new Consumer<Boolean>() { // from class: X.0HFd
                            @Override // io.reactivex.functions.Consumer
                            public final void accept(Boolean bool) {
                                C0HB9.LIZJ = "back";
                            }
                        });
                        if (Build.VERSION.SDK_INT >= 34) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(application2, C0HB9.LIZ, C0HB9.LIZIZ, null, null, 4);
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(application2, C0HB9.LIZ, C0HB9.LIZIZ, null, null);
                        }
                        C0HB9.LJ.shutdown();
                        return;
                    }
                    throw new IllegalStateException("AppLifecycleListener 未初始化，请先调用 init 方法。");
                }
            }, j, TimeUnit.MILLISECONDS);
        }
    }
}
