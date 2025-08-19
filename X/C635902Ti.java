package X;

import android.graphics.Canvas;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.skity.adapter.DrawFunctorException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Ti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C635902Ti {
    public static Class<?> LIZIZ;
    public static Constructor<?> LIZJ;
    public static Method LIZLLL;
    public final Object LIZ;

    public C635902Ti() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Object objNewInstance;
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                Constructor<?> constructor = LIZJ;
                Intrinsics.checkNotNull(constructor);
                objNewInstance = constructor.newInstance(new Object[0]);
            } else {
                objNewInstance = null;
            }
            this.LIZ = objNewInstance;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.skity.ada.FunctorAccess", "<i", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            throw new DrawFunctorException(message == null ? "Failed to create FunctorAccess!!" : message);
        }
    }

    static {
        String str = "Failed init FunctorAccess!!";
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.webkit.WebViewDelegate");
                LIZIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
                Intrinsics.checkNotNull(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
                LIZJ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredConstructors()[0];
                Class<?> cls = LIZIZ;
                Intrinsics.checkNotNull(cls);
                LIZLLL = cls.getDeclaredMethod("drawWebViewFunctor", Canvas.class, Integer.TYPE);
                Constructor<?> constructor = LIZJ;
                Intrinsics.checkNotNull(constructor);
                constructor.setAccessible(true);
                Method method = LIZLLL;
                Intrinsics.checkNotNull(method);
                method.setAccessible(true);
                if (LIZIZ != null && LIZJ != null && LIZLLL != null) {
                    return;
                } else {
                    throw new DrawFunctorException("Failed to get accessor !!");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.skity.ada.FunctorAccess$Companion", "initReflect", "java/lang/Exception", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message != null) {
                    str = message;
                }
                throw new DrawFunctorException(str);
            }
        }
        try {
            Method method2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.DisplayListCanvas").getMethod("callDrawGLFunction2", Long.TYPE);
            LIZLLL = method2;
            Intrinsics.checkNotNull(method2);
            method2.setAccessible(true);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.skity.ada.FunctorAccess$Companion", "initReflect", "java/lang/Exception", ProfileManager.VERSION);
            String message2 = e2.getMessage();
            if (message2 != null) {
                str = message2;
            }
            throw new DrawFunctorException(str);
        }
    }
}
