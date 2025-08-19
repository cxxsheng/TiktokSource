package X;

import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import dalvik.system.PathClassLoader;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* renamed from: X.13oQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20164713oQ {
    public static final Method LIZ;
    public static final Method LIZIZ;
    public static final Method LIZJ;
    public static final Method LIZLLL;
    public static final Method LJ;
    public static final Method LJFF;
    public static final Class LJI;
    public static final Class LJII;
    public static final PathClassLoader LJIIIIZZ;
    public static final Constructor<Class> LJIIIZ;
    public static final Object LJIIJ;

    static {
        String str = Build.VERSION.SDK_INT <= 33 ? "/system/framework/MiuiBooster.jar" : "/system_ext/framework/MiuiBooster.jar";
        LIZ = null;
        LIZIZ = null;
        LIZJ = null;
        LIZLLL = null;
        LJ = null;
        LJFF = null;
        LJII = null;
        LJIIIZ = null;
        LJIIJ = null;
        try {
            PathClassLoader pathClassLoader = new PathClassLoader(str, ClassLoader.getSystemClassLoader());
            LJIIIIZZ = pathClassLoader;
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(pathClassLoader, "com.miui.performance.MiuiBooster");
            LJI = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass;
            LJIIIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass.getConstructor(new Class[0]);
            try {
                LIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass.getDeclaredMethod("checkPermission", String.class, Integer.TYPE);
            } catch (Exception unused) {
            }
            try {
                LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(LJIIIIZZ, "com.miui.performance.IThermalEventCallBack");
            } catch (Exception unused2) {
            }
            try {
                LIZIZ = LJI.getDeclaredMethod("checkPermission", Context.class, String.class, Integer.TYPE, String.class);
            } catch (Exception unused3) {
            }
            try {
                Class<?> cls = Integer.TYPE;
                LIZJ = LJI.getDeclaredMethod("requestCpuHighFreq", cls, cls, cls);
            } catch (Exception unused4) {
            }
            try {
                LJI.getDeclaredMethod("cancelCpuHighFreq", Integer.TYPE);
            } catch (Exception unused5) {
            }
            try {
                Class<?> cls2 = Integer.TYPE;
                LJI.getDeclaredMethod("requestThreadPriority", cls2, cls2, cls2);
            } catch (Exception unused6) {
            }
            try {
                Class<?> cls3 = Integer.TYPE;
                LJI.getDeclaredMethod("cancelThreadPriority", cls3, cls3);
            } catch (Exception unused7) {
            }
            try {
                Class<?> cls4 = Integer.TYPE;
                LIZLLL = LJI.getDeclaredMethod("requestGpuHighFreq", cls4, cls4, cls4);
            } catch (Exception unused8) {
            }
            try {
                LJI.getDeclaredMethod("cancelGpuHighFreq", Integer.TYPE);
            } catch (Exception unused9) {
            }
            try {
                Class<?> cls5 = Integer.TYPE;
                LJ = LJI.getDeclaredMethod("requestDdrHighFreq", cls5, cls5, cls5);
            } catch (Exception unused10) {
            }
            try {
                LJI.getDeclaredMethod("cancelDdrHighFreq", Integer.TYPE);
            } catch (Exception unused11) {
            }
            try {
                Class<?> cls6 = Integer.TYPE;
                LJI.getDeclaredMethod("requestBindCore", cls6, int[].class, cls6, cls6);
            } catch (Exception unused12) {
            }
            try {
                Class<?> cls7 = Integer.TYPE;
                LJI.getDeclaredMethod("cancelBindCore", cls7, cls7);
            } catch (Exception unused13) {
            }
            try {
                LJI.getDeclaredMethod("requestIOPrefetch", Integer.TYPE, String.class);
            } catch (Exception unused14) {
            }
            try {
                Class<?> cls8 = Integer.TYPE;
                LJI.getDeclaredMethod("getSystemState", cls8, Context.class, cls8);
            } catch (Exception unused15) {
            }
            try {
                Class<?> cls9 = Integer.TYPE;
                LJFF = LJI.getDeclaredMethod("setDynamicRefreshRateScene", cls9, String.class, cls9);
            } catch (Exception unused16) {
            }
            try {
                LJI.getDeclaredMethod("registerThermalEventCallback", Integer.TYPE, LJII);
            } catch (Exception e) {
                e.toString();
            }
            try {
                LJI.getDeclaredMethod("unRegisterThermalEventCallback", Integer.TYPE, LJII);
            } catch (Exception unused17) {
            }
            try {
                Class<?> cls10 = Integer.TYPE;
                LJI.getDeclaredMethod("requestThreadLevelPro", cls10, int[].class, cls10, cls10);
            } catch (Exception unused18) {
            }
            Class<?> cls11 = Integer.TYPE;
            LJI.getDeclaredMethod("cancelThreadLevelPro", cls11, cls11);
        } catch (Exception unused19) {
        }
        try {
            Constructor<Class> constructor = LJIIIZ;
            if (constructor != null) {
                LJIIJ = constructor.newInstance(new Object[0]);
            }
        } catch (Exception unused20) {
        }
    }

    public static int LIZ(int i, int i2, String str) {
        try {
            return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LJFF, LJIIJ, new Object[]{Integer.valueOf(i), str, Integer.valueOf(i2)})).intValue();
        } catch (Exception unused) {
            return -1;
        }
    }
}
