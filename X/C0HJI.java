package X;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.0HJI, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HJI {
    public static Field LIZ;
    public static Method LIZIZ;
    public static Field LIZJ;
    public static Field LIZLLL;

    public static void LIZ(Window window) {
        int i;
        int i2;
        if (window == null || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window) == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
            int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
            if ((iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & 8192) != 8192) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 8192);
            }
        }
        int i3 = 0;
        try {
            if (C440390H8o.LIZLLL()) {
                Class<?> cls = window.getClass();
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.MiuiWindowManager$LayoutParams");
                if (LIZ == null || LIZIZ == null) {
                    Field field = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE");
                    LIZ = field;
                    if (field != null) {
                        field.setAccessible(true);
                    }
                    Class<?> cls2 = Integer.TYPE;
                    Method method = cls.getMethod("setExtraFlags", cls2, cls2);
                    LIZIZ = method;
                    if (method != null) {
                        method.setAccessible(true);
                    }
                }
                Field field2 = LIZ;
                if (field2 != null) {
                    i2 = field2.getInt(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
                } else {
                    i2 = 0;
                }
                Method method2 = LIZIZ;
                if (method2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, window, new Object[]{Integer.valueOf(i2), Integer.valueOf(i2)});
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tra16.goo.ut.sta71", "semiustabarligmod1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (Build.DISPLAY.contains("Flyme") || "flyme".equals(Build.USER)) {
            try {
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (LIZLLL == null) {
                    Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
                    LIZLLL = declaredField;
                    if (declaredField != null) {
                        declaredField.setAccessible(true);
                    }
                }
                if (LIZJ == null) {
                    Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
                    LIZJ = declaredField2;
                    if (declaredField2 != null) {
                        declaredField2.setAccessible(true);
                    }
                }
                Field field3 = LIZLLL;
                if (field3 != null) {
                    i = field3.getInt(null);
                } else {
                    i = 0;
                }
                Field field4 = LIZJ;
                if (field4 != null) {
                    i3 = field4.getInt(attributes);
                }
                int i4 = i3 | i;
                Field field5 = LIZJ;
                if (field5 != null) {
                    field5.setInt(attributes, i4);
                }
                window.setAttributes(attributes);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.tra16.goo.ut.sta71", "seflystabarligmod1", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
        }
    }
}
