package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qmi.handler.monitor.IMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.qmi.QmiHandlerOptV1;
import com.ss.android.ugc.aweme.qmi.QmiRuntimeHookV1;
import com.ss.android.ugc.aweme.qmi.QmiStaticHook;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Lazy;

/* renamed from: X.02b5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C660002b5 {
    /* JADX WARN: Type inference failed for: r0v48, types: [X.02aw] */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.02ay] */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.02az] */
    public static void LIZ(Application application, boolean z) {
        Lazy lazy = QmiHandlerOptV1.LIZ;
        boolean z2 = false;
        if ((((Number) lazy.getValue()).intValue() & 3) == 0) {
            return;
        }
        C660302b8 c660302b8 = new C660302b8();
        c660302b8.LIZ = z ? 1 : 0;
        if (((Number) QmiStaticHook.LIZ.getValue()).intValue() == 1) {
            c660302b8.LIZIZ = true;
        }
        Lazy lazy2 = QmiRuntimeHookV1.LIZ;
        ((Number) lazy2.getValue()).intValue();
        if (0 != 0) {
            ((Number) lazy2.getValue()).intValue();
            c660302b8.LIZJ = 0;
        }
        if ((((Number) lazy.getValue()).intValue() & 1) == 1) {
            c660302b8.LIZLLL = 1;
        }
        if ((((Number) lazy.getValue()).intValue() & 2) == 2) {
            c660302b8.LJ = new IMonitor() { // from class: X.02gz
                public int LIZ;
                public final ThreadLocal<Long> LIZIZ = new ThreadLocal<>();

                @Override // com.bytedance.qmi.handler.monitor.IMonitor
                public final IMonitor.WorkType LJ() {
                    return IMonitor.WorkType.MAIN_THREAD;
                }

                @Override // com.bytedance.qmi.handler.monitor.IMonitor
                public final void LIZ(int i) {
                    this.LIZ = i;
                }

                @Override // com.bytedance.qmi.handler.monitor.IMonitor
                public final void LIZLLL(Handler handler, Message message) {
                    int level;
                    Long l = this.LIZIZ.get();
                    if (l != null) {
                        long jUptimeMillis = SystemClock.uptimeMillis() - l.longValue();
                        if (jUptimeMillis > 16) {
                            if (handler instanceof QmiHandler) {
                                level = ((QmiHandler) handler).getLevel();
                            } else {
                                level = 0;
                            }
                            int i = this.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("hEnd[span:");
                            sb.append(jUptimeMillis);
                            sb.append("][level: ");
                            sb.append(level);
                            sb.append("]: ");
                            sb.append(C696702h0.LIZ(message));
                            C666702cA.LIZ(i, StringBuilderCache.release(sb));
                        }
                    }
                }

                @Override // com.bytedance.qmi.handler.monitor.IMonitor
                public final void LJFF(Handler handler, Message message) {
                    int level;
                    long when = message.getWhen() - SystemClock.uptimeMillis();
                    if (handler instanceof QmiHandler) {
                        level = ((QmiHandler) handler).getLevel();
                    } else {
                        level = 0;
                    }
                    if (message.getWhen() == 0) {
                        int i = this.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("hStart[head][level: ");
                        sb.append(level);
                        sb.append("]: ");
                        sb.append(C696702h0.LIZ(message));
                        C666702cA.LIZ(i, StringBuilderCache.release(sb));
                    } else if (when < -1) {
                        int i2 = this.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("hStart[block:");
                        sb2.append(C1252330iaK.LIZ(when));
                        sb2.append("][level: ");
                        sb2.append(level);
                        sb2.append("]: ");
                        sb2.append(C696702h0.LIZ(message));
                        C666702cA.LIZ(i2, StringBuilderCache.release(sb2));
                    }
                    this.LIZIZ.set(Long.valueOf(SystemClock.uptimeMillis()));
                }

                @Override // com.bytedance.qmi.handler.monitor.IMonitor
                public final void LIZIZ(Handler handler, Message message, long j) {
                    long jUptimeMillis = j - SystemClock.uptimeMillis();
                    boolean z3 = true;
                    if (j == 0) {
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != Looper.myLooper()) {
                            z3 = false;
                        }
                        int i = this.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("add[");
                        sb.append(z3);
                        sb.append("][time: ");
                        sb.append(j);
                        sb.append("][when: ");
                        sb.append(C1252330iaK.LIZ(jUptimeMillis));
                        sb.append("]: ");
                        sb.append(handler);
                        sb.append(", ");
                        sb.append(C696702h0.LIZ(message));
                        C666702cA.LIZ(i, StringBuilderCache.release(sb));
                        return;
                    }
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != Looper.myLooper()) {
                        z3 = false;
                    }
                    int i2 = this.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("add[");
                    sb2.append(z3);
                    sb2.append("][time: ");
                    sb2.append(j);
                    sb2.append("][when: ");
                    sb2.append(C1252330iaK.LIZ(jUptimeMillis));
                    sb2.append("]: ");
                    sb2.append(handler);
                    sb2.append(", ");
                    sb2.append(C696702h0.LIZ(message));
                    C666702cA.LIZ(i2, StringBuilderCache.release(sb2));
                }

                @Override // com.bytedance.qmi.handler.monitor.IMonitor
                public final void LIZJ(int i, Handler handler, int i2, Runnable runnable, Object obj) {
                    int i3 = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("remove[");
                    sb.append(i);
                    sb.append("][");
                    sb.append(i2);
                    sb.append("][");
                    sb.append(runnable);
                    sb.append("][");
                    sb.append(obj);
                    sb.append("]: ");
                    sb.append(handler);
                    C666702cA.LIZ(i3, StringBuilderCache.release(sb));
                }
            };
        }
        if (C660402b9.LIZIZ == null) {
            synchronized (C660402b9.class) {
                if (C660402b9.LIZIZ == null) {
                    C660402b9.LIZIZ = new C660402b9();
                }
            }
        }
        final C660402b9 c660402b9 = C660402b9.LIZIZ;
        C660202b7 c660202b7 = new C660202b7(c660302b8);
        c660402b9.getClass();
        if (!C660402b9.LIZJ) {
            c660402b9.LIZ = c660202b7;
            C660402b9.LIZJ = true;
            SystemClock.uptimeMillis();
            if (c660402b9.LIZ.LIZIZ) {
                C660502bA.LIZIZ = true;
            }
            if (c660402b9.LIZ.LIZ(1)) {
                new AbstractC658502aq<Context>() { // from class: X.02aw
                    public final boolean LIZIZ(Object obj) {
                        Context context = (Context) obj;
                        SystemClock.uptimeMillis();
                        try {
                            Class<?> clsLIZ = C625802Pl.LIZ("android.app.ActivityThread");
                            Object obj2 = null;
                            try {
                                obj2 = C625802Pl.LIZIZ(clsLIZ, "sCurrentActivityThread").get(null);
                            } catch (IllegalAccessException e) {
                                CatcherTrace.reportThrowable(e, "c.b.qmi.ref24.DoubleReflectHelper", "getStaticObject", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            Field fieldLIZIZ = C625802Pl.LIZIZ(clsLIZ, "mH");
                            Handler handler = (Handler) C625802Pl.LJI(fieldLIZIZ, obj2);
                            C659902b4 c659902b4 = new C659902b4(handler, "ACT_MH", true);
                            AbstractC658502aq.LIZ(obj2, fieldLIZIZ, c659902b4.LIZ);
                            C653202Zz.LIZIZ(context, obj2, c659902b4.LIZ);
                            C653202Zz.LIZJ(handler, c659902b4.LIZ);
                            return true;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.qmi.ha.sin.ActivityThreadInject", "inj", "java/lang/Exception", ProfileManager.VERSION);
                            return false;
                        }
                    }
                }.LIZIZ(application);
            }
            if (c660402b9.LIZ.LIZ(2)) {
                new AbstractC658502aq<Choreographer>() { // from class: X.02az
                    public final boolean LIZIZ(Object obj) {
                        SystemClock.uptimeMillis();
                        boolean z3 = false;
                        try {
                            Field fieldLIZIZ = C625802Pl.LIZIZ(obj.getClass(), "mHandler");
                            Handler handler = (Handler) C625802Pl.LJI(fieldLIZIZ, obj);
                            C659902b4 c659902b4 = new C659902b4(handler, "Choreographer_H", false);
                            AbstractC658502aq.LIZ(obj, fieldLIZIZ, c659902b4.LIZ);
                            C653202Zz.LIZJ(handler, c659902b4.LIZ);
                            z3 = true;
                            return true;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.qmi.ha.sin.ChoreographerInject", "inj", "java/lang/Exception", ProfileManager.VERSION);
                            return z3;
                        }
                    }
                }.LIZIZ(Choreographer.getInstance());
            }
            if (c660402b9.LIZ.LIZ(4)) {
                new AbstractC658502aq<Object>() { // from class: X.02ay
                    public final boolean LIZIZ(Object obj) {
                        Object obj2;
                        SystemClock.uptimeMillis();
                        try {
                            Field fieldLIZIZ = C625802Pl.LIZIZ(Handler.class, "MAIN_THREAD_HANDLER");
                            try {
                                obj2 = C625802Pl.LIZIZ(Handler.class, "MAIN_THREAD_HANDLER").get(null);
                            } catch (IllegalAccessException e) {
                                CatcherTrace.reportThrowable(e, "c.b.qmi.ref24.DoubleReflectHelper", "getStaticObject", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                obj2 = null;
                            }
                            if (!(obj2 instanceof Handler)) {
                                return false;
                            }
                            C659902b4 c659902b4 = new C659902b4((Handler) obj2, "MAIN_H", false);
                            HandlerC660102b6 handlerC660102b6 = c659902b4.LIZ;
                            if (!fieldLIZIZ.isAccessible()) {
                                fieldLIZIZ.setAccessible(true);
                            }
                            fieldLIZIZ.set(null, handlerC660102b6);
                            C653202Zz.LIZJ((Handler) obj2, c659902b4.LIZ);
                            return true;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.qmi.ha.sin.MainHandlerInject", "inj", "java/lang/Exception", ProfileManager.VERSION);
                            return false;
                        }
                    }
                }.LIZIZ(null);
            }
            if ((c660402b9.LIZ.LIZ(8) || c660402b9.LIZ.LIZ(16)) && application != null) {
                application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.02b3
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityDestroyed(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityPaused(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStarted(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityStopped(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityResumed(final Activity activity) {
                        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
                        if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null && c660402b9.LIZ.LIZ(16)) {
                            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.02b2
                                @Override // android.view.View.OnAttachStateChangeListener
                                public final void onViewDetachedFromWindow(View view) {
                                }

                                /* JADX WARN: Type inference failed for: r0v2, types: [X.02ax] */
                                @Override // android.view.View.OnAttachStateChangeListener
                                public final void onViewAttachedToWindow(View view) {
                                    new AbstractC658502aq<View>() { // from class: X.02ax
                                        public static Method LIZ;

                                        public final boolean LIZIZ(Object obj) {
                                            View view2 = (View) obj;
                                            SystemClock.uptimeMillis();
                                            boolean z3 = false;
                                            if (LIZ == null) {
                                                try {
                                                    LIZ = C625802Pl.LJ(View.class, "getViewRootImpl", new Class[0]);
                                                } catch (NoSuchMethodException e) {
                                                    CatcherTrace.reportThrowable(e, "c.b.qmi.ha.dy.ViewRootImplInject", "initMethod", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                                }
                                            }
                                            try {
                                                Class<?> clsLIZ = C625802Pl.LIZ("android.view.ViewRootImpl");
                                                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZ, view2, new Object[0]);
                                                Field fieldLIZIZ = C625802Pl.LIZIZ(clsLIZ, "mHandler");
                                                Handler handler = (Handler) C625802Pl.LJI(fieldLIZIZ, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append(view2.getContext().getClass().getSimpleName());
                                                sb.append("_VRI");
                                                AbstractC658502aq.LIZ(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, fieldLIZIZ, new C659902b4(handler, StringBuilderCache.release(sb), true).LIZ);
                                                z3 = true;
                                                return true;
                                            } catch (Exception e2) {
                                                CatcherTrace.reportThrowable(e2, "c.b.qmi.ha.dy.ViewRootImplInject", "inj", "java/lang/Exception", ProfileManager.VERSION);
                                                return z3;
                                            }
                                        }
                                    }.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()));
                                }
                            });
                        }
                    }

                    /* JADX WARN: Type inference failed for: r0v3, types: [X.02b0] */
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public final void onActivityCreated(Activity activity, Bundle bundle) {
                        if (c660402b9.LIZ.LIZ(8)) {
                            new AbstractC658502aq<Activity>() { // from class: X.02b0
                                public C659902b4 LIZ;

                                public final boolean LIZIZ(Object obj) {
                                    Activity activity2 = (Activity) obj;
                                    SystemClock.uptimeMillis();
                                    try {
                                        Field fieldLIZIZ = C625802Pl.LIZIZ(C625802Pl.LIZ("android.app.Activity"), "mHandler");
                                        Handler handler = (Handler) C625802Pl.LJI(fieldLIZIZ, activity2);
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(activity2.getClass().getSimpleName());
                                        sb.append("_H");
                                        C659902b4 c659902b4 = new C659902b4(handler, StringBuilderCache.release(sb), false);
                                        this.LIZ = c659902b4;
                                        AbstractC658502aq.LIZ(activity2, fieldLIZIZ, c659902b4.LIZ);
                                        boolean zLIZJ = LIZJ(activity2, "android.app.Activity", "android.app.FragmentHostCallback");
                                        if (zLIZJ) {
                                            try {
                                                Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("androidx.fragment.app.FragmentActivity");
                                                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                                                    if (activity2.getClass().isAssignableFrom(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName)) {
                                                        return LIZJ(activity2, "androidx.fragment.app.FragmentActivity", "androidx.fragment.app.FragmentHostCallback");
                                                    }
                                                }
                                            } catch (ClassNotFoundException e) {
                                                CatcherTrace.reportThrowable(e, "c.b.qmi.ha.dy.ActivityInject", "isInheritFrom", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                            }
                                            return zLIZJ;
                                        }
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.qmi.ha.dy.ActivityInject", "updateActivity", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return false;
                                }

                                public final boolean LIZJ(Activity activity2, String str, String str2) {
                                    SystemClock.uptimeMillis();
                                    try {
                                        Object objLJI = C625802Pl.LJI(C625802Pl.LIZIZ(C625802Pl.LIZ(str), "mFragments"), activity2);
                                        Object objLJI2 = C625802Pl.LJI(C625802Pl.LIZIZ(objLJI.getClass(), "mHost"), objLJI);
                                        Field fieldLIZIZ = C625802Pl.LIZIZ(C625802Pl.LIZ(str2), "mHandler");
                                        Handler handler = (Handler) C625802Pl.LJI(fieldLIZIZ, objLJI2);
                                        HandlerC660102b6 handlerC660102b6 = this.LIZ.LIZ;
                                        if (handler == handlerC660102b6.r) {
                                            AbstractC658502aq.LIZ(objLJI2, fieldLIZIZ, handlerC660102b6);
                                            return true;
                                        }
                                        return true;
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.qmi.ha.dy.ActivityInject", "updateFragmentsHandler", "java/lang/Exception", ProfileManager.VERSION);
                                        return false;
                                    }
                                }
                            }.LIZIZ(activity);
                        }
                    }
                });
            }
            if ((c660402b9.LIZ.LIZLLL & 1) == 1) {
                C660502bA.LIZ = true;
            }
            if ((c660402b9.LIZ.LIZLLL & 2) == 2) {
                z2 = true;
            }
            C1252250iaC c1252250iaC = C660402b9.LIZLLL;
            if (z2) {
                c1252250iaC.LJFF = new C1252290iaG(c660402b9.LIZ.LIZ);
            }
            IMonitor iMonitor = c660402b9.LIZ.LJ;
            if (iMonitor != null) {
                c1252250iaC.LJFF(iMonitor);
                C660202b7 c660202b72 = c660402b9.LIZ;
                c660202b72.LJ.LIZ(c660202b72.LIZ);
            }
            c1252250iaC.LIZ = true;
        }
    }
}
