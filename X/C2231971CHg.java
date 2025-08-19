package X;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.animator.typeannotation.RenderProperty;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.1CHg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2231971CHg {
    public static final C2231981CHh LIZIZ;
    public final Animator LIZ;

    public final void LIZLLL() {
        Animator animator = this.LIZ;
        if (animator != null && !animator.isStarted()) {
            this.LIZ.start();
        }
    }

    static {
        C2231981CHh c2231981CHh;
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass;
        try {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(C2231981CHh.class.getClassLoader(), "android.view.RenderNodeAnimator");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ani.RenderThreadMethods", "c", "java/lang/Exception", ProfileManager.VERSION);
            c2231981CHh = null;
        }
        if (Animator.class.isAssignableFrom(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass)) {
            Constructor constructor = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass.getConstructor(Integer.TYPE, Float.TYPE);
            constructor.setAccessible(true);
            Method method = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass.getMethod("setTarget", View.class);
            method.setAccessible(true);
            c2231981CHh = new C2231981CHh(constructor, method);
            LIZIZ = c2231981CHh;
            return;
        }
        throw new ClassCastException(String.format("Cannot cast class %s to %s.", clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass, Animator.class));
    }

    public C2231971CHg(Animator animator) {
        this.LIZ = animator;
    }

    public final void LIZIZ(long j) {
        Animator animator = this.LIZ;
        if (animator != null && !animator.isStarted()) {
            this.LIZ.setDuration(j);
        }
    }

    public final void LIZJ(TimeInterpolator timeInterpolator) {
        Animator animator = this.LIZ;
        if (animator != null && !animator.isStarted()) {
            this.LIZ.setInterpolator(timeInterpolator);
        }
    }

    public static C2231971CHg LIZ(float f, int i, View view) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Animator animatorOfFloat;
        C2231981CHh c2231981CHh;
        if (view.isHardwareAccelerated() && (c2231981CHh = LIZIZ) != null) {
            try {
                animatorOfFloat = c2231981CHh.LIZ.newInstance(Integer.valueOf(i), Float.valueOf(f));
            } catch (IllegalAccessException e) {
                e = e;
            } catch (InstantiationException e2) {
                e = e2;
            } catch (InvocationTargetException e3) {
                e = e3;
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(c2231981CHh.LIZIZ, animatorOfFloat, new Object[]{view});
            } catch (IllegalAccessException e4) {
                e = e4;
                CatcherTrace.reportThrowable(e, "c.b.ani.RenderNodeAnimator", "createAnimator", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                animatorOfFloat = ObjectAnimator.ofFloat(view, RenderProperty.VIEW_PROPERTY[i], f);
                C2231971CHg c2231971CHg = new C2231971CHg(animatorOfFloat);
                new WeakReference(view);
                return c2231971CHg;
            } catch (InstantiationException e5) {
                e = e5;
                CatcherTrace.reportThrowable(e, "c.b.ani.RenderNodeAnimator", "createAnimator", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                animatorOfFloat = ObjectAnimator.ofFloat(view, RenderProperty.VIEW_PROPERTY[i], f);
                C2231971CHg c2231971CHg2 = new C2231971CHg(animatorOfFloat);
                new WeakReference(view);
                return c2231971CHg2;
            } catch (InvocationTargetException e6) {
                e = e6;
                CatcherTrace.reportThrowable(e, "c.b.ani.RenderNodeAnimator", "createAnimator", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                animatorOfFloat = ObjectAnimator.ofFloat(view, RenderProperty.VIEW_PROPERTY[i], f);
                C2231971CHg c2231971CHg22 = new C2231971CHg(animatorOfFloat);
                new WeakReference(view);
                return c2231971CHg22;
            }
        } else {
            animatorOfFloat = ObjectAnimator.ofFloat(view, RenderProperty.VIEW_PROPERTY[i], f);
        }
        C2231971CHg c2231971CHg222 = new C2231971CHg(animatorOfFloat);
        new WeakReference(view);
        return c2231971CHg222;
    }
}
