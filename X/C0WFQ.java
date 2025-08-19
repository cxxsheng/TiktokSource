package X;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Build;
import android.os.IBinder;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* renamed from: X.0WFQ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WFQ {
    public static final Class<?> LIZ;
    public static final Field LIZIZ;
    public static final Field LIZJ;
    public static final Method LIZLLL;
    public static final Method LJ;
    public static final Method LJFF;
    public static final TransmitHandler LJI;

    static {
        Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        Field declaredField;
        Field declaredField2;
        Method declaredMethod;
        Method declaredMethod2;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ActivityRecreator_<clinit>_mainHandler");
        LJI = transmitHandler;
        Method method = null;
        try {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = null;
        }
        LIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        try {
            declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
        } catch (Throwable unused2) {
            declaredField = null;
        }
        LIZIZ = declaredField;
        try {
            declaredField2 = Activity.class.getDeclaredField("mToken");
            declaredField2.setAccessible(true);
        } catch (Throwable unused3) {
            declaredField2 = null;
        }
        LIZJ = declaredField2;
        Class<?> cls = LIZ;
        if (cls != null) {
            try {
                declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
                declaredMethod.setAccessible(true);
            } catch (Throwable unused4) {
            }
        } else {
            declaredMethod = null;
        }
        LIZLLL = declaredMethod;
        Class<?> cls2 = LIZ;
        if (cls2 != null) {
            try {
                declaredMethod2 = cls2.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
                declaredMethod2.setAccessible(true);
            } catch (Throwable unused5) {
            }
        } else {
            declaredMethod2 = null;
        }
        LJ = declaredMethod2;
        Class<?> cls3 = LIZ;
        int i = Build.VERSION.SDK_INT;
        if ((i == 26 || i == 27) && cls3 != null) {
            try {
                Class<?> cls4 = Boolean.TYPE;
                Method declaredMethod3 = cls3.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls4, Configuration.class, Configuration.class, cls4, cls4);
                declaredMethod3.setAccessible(true);
                method = declaredMethod3;
            } catch (Throwable unused6) {
            }
        }
        LJFF = method;
    }
}
