package X;

import android.app.Activity;
import android.os.Build;
import android.os.MessageQueue;
import android.view.Surface;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* renamed from: X.02fh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C688602fh {
    public static C688802fj LIZJ;
    public static final WeakHashMap<View, WeakReference<RunnableC688702fi>> LIZ = new WeakHashMap<>();
    public static volatile int LIZIZ = -1;
    public static Class<?> LIZLLL = null;
    public static Method LJ = null;
    public static long LJFF = 0;
    public static long LJI = 0;
    public static long LJII = 0;
    public static long LJIIIIZZ = 0;
    public static Method LJIIIZ = null;
    public static MessageQueue LJIIJ = null;
    public static Method LJIIJJI = null;
    public static Method LJIIL = null;
    public static Method LJIILIIL = null;
    public static boolean LJIILJJIL = false;
    public static boolean LJIILL = false;

    public static boolean LIZ() {
        if (LIZIZ == -1) {
            synchronized (C688602fh.class) {
                if (LIZIZ == -1) {
                    if (LJIILJJIL) {
                        if (JatoXL.checkPauseDrawInit()) {
                            LIZIZ = 1;
                        } else {
                            LIZIZ = 0;
                        }
                    } else {
                        LJFF();
                    }
                }
            }
        }
        if (LIZIZ != 1) {
            return false;
        }
        return true;
    }

    public static void LJFF() throws NoSuchMethodException, SecurityException {
        try {
            LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewRootImpl");
            C688802fj c688802fjLIZIZ = C688802fj.LIZIZ();
            LIZJ = c688802fjLIZIZ;
            if (c688802fjLIZIZ == null) {
                LIZIZ = 0;
                return;
            }
            Method declaredMethod = LIZLLL.getDeclaredMethod("scheduleTraversals", new Class[0]);
            LJ = declaredMethod;
            declaredMethod.setAccessible(true);
            LJI = LIZJ.LJ(LIZLLL.getDeclaredField("mTraversalRunnable"));
            LJFF = LIZJ.LJ(LIZLLL.getDeclaredField("mTraversalScheduled"));
            LJII = LIZJ.LJ(View.class.getDeclaredField("mPrivateFlags"));
            LJIIIIZZ = LIZJ.LJ(LIZLLL.getDeclaredField("mTraversalBarrier"));
            Method declaredMethod2 = MessageQueue.class.getDeclaredMethod("removeSyncBarrier", Integer.TYPE);
            LJIIIZ = declaredMethod2;
            declaredMethod2.setAccessible(true);
            int i = Build.VERSION.SDK_INT;
            LJIIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().getQueue();
            if (i < 29) {
                Method declaredMethod3 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ThreadedRenderer").getDeclaredMethod("pauseSurface", Surface.class);
                LJIILIIL = declaredMethod3;
                declaredMethod3.setAccessible(true);
            } else {
                Method declaredMethod4 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.graphics.HardwareRenderer").getDeclaredMethod("pause", new Class[0]);
                LJIIL = declaredMethod4;
                declaredMethod4.setAccessible(true);
            }
            LJIIJJI = View.class.getDeclaredMethod("getThreadedRenderer", new Class[0]);
            LIZIZ = 1;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dra3.pau", "in", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            LIZIZ = 0;
        }
    }

    public static View LIZJ(Activity activity) {
        Window window;
        if (activity != null && (window = activity.getWindow()) != null) {
            return window.peekDecorView();
        }
        return null;
    }

    public static ViewParent LJ(View view) {
        if (view == null || !LIZ() || LIZLLL == null) {
            return null;
        }
        ViewParent parent = view.getParent();
        if (!LIZLLL.isInstance(parent)) {
            return null;
        }
        return parent;
    }

    public static void LIZIZ(Activity activity) {
        if (activity == null || activity.isFinishing() || activity.isDestroyed() || !LIZ()) {
            return;
        }
        View viewLIZJ = LIZJ(activity);
        if (LJIILJJIL) {
            JatoXL.drawOnceWhenPaused(viewLIZJ);
            if (LJIILL) {
                return;
            }
        }
        RunnableC688702fi runnableC688702fiLIZLLL = LIZLLL(viewLIZJ);
        if (runnableC688702fiLIZLLL == null) {
            return;
        }
        runnableC688702fiLIZLLL.c++;
    }

    public static RunnableC688702fi LIZLLL(View view) {
        ViewParent viewParentLJ = LJ(view);
        if (viewParentLJ != null && view.isAttachedToWindow()) {
            WeakHashMap<View, WeakReference<RunnableC688702fi>> weakHashMap = LIZ;
            WeakReference<RunnableC688702fi> weakReference = weakHashMap.get(view);
            if (weakReference == null) {
                RunnableC688702fi runnableC688702fi = new RunnableC688702fi((Runnable) LIZJ.LIZLLL(viewParentLJ, LJI), viewParentLJ);
                LIZJ.LJI(viewParentLJ, LJI, runnableC688702fi);
                weakHashMap.put(view, new WeakReference<>(runnableC688702fi));
                return runnableC688702fi;
            }
            return weakReference.get();
        }
        return null;
    }

    public static void LJII(Activity activity) {
        if (activity == null || activity.isFinishing() || activity.isDestroyed() || !LIZ()) {
            return;
        }
        View viewLIZJ = LIZJ(activity);
        if (LJIILJJIL) {
            JatoXL.pauseDraw(viewLIZJ, true);
            if (LJIILL) {
                return;
            }
        }
        RunnableC688702fi runnableC688702fiLIZLLL = LIZLLL(viewLIZJ);
        if (runnableC688702fiLIZLLL == null) {
            return;
        }
        runnableC688702fiLIZLLL.d++;
    }

    public static void LJI(Activity activity) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        View viewLIZJ;
        if (LIZ() && (viewLIZJ = LIZJ(activity)) != null && viewLIZJ.isAttachedToWindow()) {
            try {
                Object objInvoke = LJIIJJI.invoke(viewLIZJ, new Object[0]);
                if (objInvoke == null) {
                    return;
                }
                Method method = LJIILIIL;
                if (method != null) {
                    method.invoke(objInvoke, null);
                    return;
                }
                Method method2 = LJIIL;
                if (method2 != null) {
                    method2.invoke(objInvoke, new Object[0]);
                }
            } catch (IllegalAccessException | InvocationTargetException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dra3.pau", "pausur", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            }
        }
    }

    public static void LJIIIIZZ(Activity activity) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        RunnableC688702fi runnableC688702fiLIZLLL;
        if (activity == null) {
            return;
        }
        View viewLIZJ = LIZJ(activity);
        if (LJIILJJIL) {
            JatoXL.pauseDraw(viewLIZJ, false);
            if (LJIILL) {
                return;
            }
        }
        if (LIZ() && (runnableC688702fiLIZLLL = LIZLLL(viewLIZJ)) != null) {
            int i = runnableC688702fiLIZLLL.d - 1;
            runnableC688702fiLIZLLL.d = i;
            if (i <= 0) {
                runnableC688702fiLIZLLL.d = 0;
                try {
                    ViewParent viewParentLJ = LJ(viewLIZJ);
                    if (viewLIZJ != null && (LIZJ.LIZJ(viewLIZJ, LJII) & (-2145386496)) != 0) {
                        LJ.invoke(viewParentLJ, new Object[0]);
                    }
                } catch (IllegalAccessException | InvocationTargetException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dra3.pau", "res3tra26", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                }
            }
        }
    }
}
