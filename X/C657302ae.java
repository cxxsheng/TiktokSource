package X;

import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.02ae, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C657302ae implements InvocationHandler {
    public static boolean b;
    public static Object c;
    public static Choreographer.FrameCallback d;
    public static final C657602ah e;
    public static InterfaceC657702ai f;
    public static Runnable g;
    public static Method h;
    public static final RunnableC657402af i;
    public final ChoreographerFrameCallbackC657502ag a = new Choreographer.FrameCallback() { // from class: X.02ag
        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            if (C662402bT.LIZ.booleanValue()) {
                if (C662102bQ.LIZJ) {
                    Choreographer.FrameCallback frameCallback = C657302ae.d;
                    if (frameCallback != null) {
                        frameCallback.doFrame(j);
                        return;
                    }
                    return;
                }
                C657302ae.f.LIZ(this.a.a);
                return;
            }
            Choreographer.FrameCallback frameCallback2 = C657302ae.d;
            if (frameCallback2 == null) {
                return;
            }
            frameCallback2.doFrame(j);
        }
    };

    /* JADX WARN: Type inference failed for: r0v0, types: [X.02ah, X.02ai] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.02af] */
    static {
        ?? r0 = new InterfaceC657702ai() { // from class: X.02ah
            @Override // X.InterfaceC657702ai
            public final boolean intercept() {
                return false;
            }

            @Override // X.InterfaceC657702ai
            public final /* synthetic */ void onError() {
            }

            @Override // X.InterfaceC657702ai
            public final void LIZ(Choreographer.FrameCallback frameCallback) {
                Choreographer.getInstance().postFrameCallback(frameCallback);
            }

            @Override // X.InterfaceC657702ai
            public final void LIZIZ(Object obj, Method method, Choreographer.FrameCallback frameCallback) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                method.invoke(obj, frameCallback);
            }
        };
        e = r0;
        f = r0;
        i = new Runnable() { // from class: X.02af
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                if (C662402bT.LIZ.booleanValue()) {
                    if (C662102bQ.LIZJ) {
                        Runnable runnable = C657302ae.g;
                        if (runnable != null) {
                            runnable.run();
                            return;
                        }
                        return;
                    }
                    try {
                        C657302ae.h.invoke(Choreographer.getInstance(), 1, this, null, 0);
                        return;
                    } catch (IllegalAccessException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ie.u.kit.ani.KitaAnimator$3", "ru", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        return;
                    } catch (InvocationTargetException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.ie.u.kit.ani.KitaAnimator$3", "ru", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        return;
                    }
                }
                Runnable runnable2 = C657302ae.g;
                if (runnable2 == null) {
                    return;
                }
                runnable2.run();
            }
        };
    }

    public static void LIZIZ() {
        try {
            C657802aj.LIZ = SystemClock.elapsedRealtime();
            b = true;
            if (Build.VERSION.SDK_INT >= 24) {
                LIZJ(f);
            } else {
                LIZLLL();
            }
            if (C657802aj.LIZ != 0) {
                SystemClock.elapsedRealtime();
                C657802aj.LIZ = 0L;
                return;
            }
            throw new RuntimeException("must call setStartMs first!!!");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.kit.ani.KitaAnimator", "ena", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZLLL() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (g == null && h == null) {
            Object[] objArr = new Object[0];
            Field declaredField = null;
            Object objInvoke = C02PS.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.animation.ValueAnimator"), "getOrCreateAnimationHandler", C02PS.LJ(objArr)).invoke(null, C02PS.LJFF(objArr));
            g = (Runnable) C02PS.LIZJ(objInvoke, "mAnimate");
            RunnableC657402af runnableC657402af = i;
            Class<?> superclass = objInvoke.getClass();
            do {
                try {
                    declaredField = superclass.getDeclaredField("mAnimate");
                } catch (NoSuchFieldException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ie.u.kit.ani.KitaReflect", "setFinalFieldOrThrow", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    superclass = superclass.getSuperclass();
                    if (superclass == null) {
                        throw new NoSuchFieldException();
                    }
                }
            } while (declaredField == null);
            declaredField.setAccessible(true);
            Field declaredField2 = Field.class.getDeclaredField("accessFlags");
            declaredField2.setAccessible(true);
            declaredField2.setInt(declaredField, declaredField.getModifiers() & (-17));
            declaredField.set(objInvoke, runnableC657402af);
            Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.Choreographer").getDeclaredMethod("postCallbackDelayedInternal", Integer.TYPE, Object.class, Object.class, Long.TYPE);
            h = declaredMethod;
            declaredMethod.setAccessible(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(X.InterfaceC657702ai r15) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.InstantiationException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C657302ae.LIZJ(X.02ai):void");
    }

    public static Object LIZ(Object obj, C657302ae c657302ae) {
        Class<?> cls = obj.getClass();
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(cls.getClassLoader(), cls.getInterfaces(), c657302ae);
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (method.getName().contains("postFrameCallback")) {
            if (b) {
                f.LIZIZ(c, method, this.a);
                return null;
            }
            if (objArr != null && objArr.length > 0) {
                f.LIZIZ(c, method, (Choreographer.FrameCallback) objArr[0]);
                return null;
            }
            f.onError();
            method.invoke(c, objArr);
            return null;
        }
        return method.invoke(c, objArr);
    }
}
