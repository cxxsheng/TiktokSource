package X;

import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timonbase.scene.ScenesDetector;
import java.lang.reflect.Field;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wf1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C832840Wf1 {
    public static final Class<?> LIZ;
    public static final Class<?> LIZIZ;
    public static final Class<?> LIZJ;
    public static final C832840Wf1 LJ = new C832840Wf1();
    public static final String LIZLLL = C832840Wf1.class.getSimpleName();

    static {
        try {
            if (Build.VERSION.SDK_INT == 23) {
                LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.android.internal.policy.PhoneWindow$DecorView");
            } else {
                LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.android.internal.policy.DecorView");
            }
            LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.widget.PopupWindow$PopupDecorView");
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.timonbase.sce.silenceimpl.DecorViewInfiltrator", "<clinit>", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            String TAG = LIZLLL;
            Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
            C1243720iMR.LIZLLL(TAG, e.getMessage(), e.getCause());
            boolean z = ScenesDetector.LIZ;
            ScenesDetector.LJ(-5, "DecorViewInfiltrator");
        }
    }

    public static void LIZIZ(Object obj) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Class<?> cls = LIZJ;
        if (cls == null) {
            Intrinsics.throwNpe();
        }
        Field declaredField = cls.getDeclaredField("this$0");
        Intrinsics.checkExpressionValueIsNotNull(declaredField, "`this$0Field`");
        declaredField.setAccessible(true);
        Object obj2 = declaredField.get(obj);
        Field mTouchInterceptorField = PopupWindow.class.getDeclaredField("mTouchInterceptor");
        Intrinsics.checkExpressionValueIsNotNull(mTouchInterceptorField, "mTouchInterceptorField");
        mTouchInterceptorField.setAccessible(true);
        final View.OnTouchListener onTouchListener = (View.OnTouchListener) mTouchInterceptorField.get(obj2);
        mTouchInterceptorField.set(obj2, new View.OnTouchListener(onTouchListener) { // from class: X.0Wf2
            public final View.OnTouchListener a;

            {
                this.a = onTouchListener;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent != null && motionEvent.getAction() == 0) {
                    C832860Wf3.LIZ();
                }
                View.OnTouchListener onTouchListener2 = this.a;
                if (onTouchListener2 != null) {
                    return onTouchListener2.onTouch(view, motionEvent);
                }
                return false;
            }
        });
    }

    public static void LIZ(Object obj) throws SecurityException, IllegalArgumentException {
        try {
            Class<?> cls = LIZ;
            if (cls != null && cls.isInstance(obj)) {
                LIZJ(obj);
                return;
            }
            Class<?> cls2 = LIZIZ;
            if (cls2 != null && cls2.isInstance(obj)) {
                LIZLLL(obj);
                return;
            }
            Class<?> cls3 = LIZJ;
            if (cls3 != null && cls3.isInstance(obj)) {
                LIZIZ(obj);
            }
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.timonbase.sce.silenceimpl.DecorViewInfiltrator", "infiltrateFor", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            String TAG = LIZLLL;
            Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
            C1243720iMR.LIZLLL(TAG, e.getMessage(), e.getCause());
            boolean z = ScenesDetector.LIZ;
            ScenesDetector.LJ(-3, "infiltrateFor: illegalAccess");
        } catch (NoSuchFieldException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.timonbase.sce.silenceimpl.DecorViewInfiltrator", "infiltrateFor", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            String TAG2 = LIZLLL;
            Intrinsics.checkExpressionValueIsNotNull(TAG2, "TAG");
            C1243720iMR.LIZLLL(TAG2, e2.getMessage(), e2.getCause());
            boolean z2 = ScenesDetector.LIZ;
            ScenesDetector.LJ(-4, "infiltrateFor: noSuchField");
        }
    }

    public static void LIZJ(Object obj) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Class<?> cls = LIZ;
        if (cls == null) {
            Intrinsics.throwNpe();
        }
        Field mWindowField = cls.getDeclaredField("mWindow");
        Intrinsics.checkExpressionValueIsNotNull(mWindowField, "mWindowField");
        mWindowField.setAccessible(true);
        Object obj2 = mWindowField.get(obj);
        if (obj2 != null) {
            Window window = (Window) obj2;
            Window.Callback callback = window.getCallback();
            if (window.getCallback() == null) {
                boolean z = ScenesDetector.LIZ;
                ScenesDetector.LJ(-6, "Window.Callback is null, forbidSilence invoke");
                return;
            } else {
                Intrinsics.checkExpressionValueIsNotNull(callback, "callback");
                window.setCallback(new WindowCallbackC1907280zch(callback));
                return;
            }
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.Window");
    }

    public static void LIZLLL(Object obj) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Field declaredField;
        Class<?> cls = LIZIZ;
        if (cls != null && (declaredField = cls.getDeclaredField("this$0")) != null) {
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(obj);
            if (obj2 != null) {
                Window window = (Window) obj2;
                Window.Callback callback = window.getCallback();
                if (window.getCallback() == null) {
                    boolean z = ScenesDetector.LIZ;
                    ScenesDetector.LJ(-6, "Window.Callback is null, forbidSilence invoke");
                    return;
                } else {
                    Intrinsics.checkExpressionValueIsNotNull(callback, "callback");
                    window.setCallback(new WindowCallbackC1907280zch(callback));
                    return;
                }
            }
            throw new TypeCastException("null cannot be cast to non-null type android.view.Window");
        }
        throw new NoSuchFieldException("can't find PhoneWindow");
    }
}
